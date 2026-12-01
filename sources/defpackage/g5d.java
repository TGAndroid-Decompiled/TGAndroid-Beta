package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class g5d implements k94 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final uxb b;
    public final iof d;
    public final boolean e;
    public m94 f;
    public int h;
    public final j28 c = new j28();
    public byte[] g = new byte[1024];

    public g5d(String str, uxb uxbVar, iof iofVar, boolean z) {
        this.a = str;
        this.b = uxbVar;
        this.d = iofVar;
        this.e = z;
    }

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((ic3) l94Var).c;
        int i3 = this.h;
        byte[] bArr = this.g;
        if (i3 == bArr.length) {
            if (i2 != -1) {
                length = i2;
            } else {
                length = bArr.length;
            }
            bArr = Arrays.copyOf(bArr, (length * 3) / 2);
            this.g = bArr;
        }
        int i4 = this.h;
        int read = ((ic3) l94Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        j28 j28Var = new j28(this.g);
        h5d.d(j28Var);
        String n2 = j28Var.n(StandardCharsets.UTF_8);
        long j2 = 0;
        long j3 = 0;
        while (true) {
            Matcher matcher = null;
            if (!TextUtils.isEmpty(n2)) {
                if (n2.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher2 = i.matcher(n2);
                    if (matcher2.find()) {
                        Matcher matcher3 = j.matcher(n2);
                        if (matcher3.find()) {
                            String group = matcher2.group(1);
                            group.getClass();
                            j3 = h5d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = ghc.a;
                            j2 = ghc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw m28.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw m28.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = j28Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = j28Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (h5d.a.matcher(n3).matches()) {
                        do {
                            n = j28Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = f5d.a.matcher(n3);
                        if (matcher4.matches()) {
                            matcher = matcher4;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    g(0L);
                    return -1;
                }
                String group3 = matcher.group(1);
                group3.getClass();
                long c = h5d.c(group3);
                String str2 = ghc.a;
                long b = this.b.b(ghc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                x6c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                j28 j28Var2 = this.c;
                j28Var2.L(i6, bArr2);
                g.e(this.h, j28Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(l94 l94Var) {
        ic3 ic3Var = (ic3) l94Var;
        ic3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        j28 j28Var = this.c;
        j28Var.L(6, bArr);
        if (h5d.a(j28Var)) {
            return true;
        }
        ic3Var.d(this.g, 6, 3, false);
        j28Var.L(9, this.g);
        return h5d.a(j28Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return zd9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        if (this.e) {
            m94Var = new wj4(m94Var, this.d);
        }
        this.f = m94Var;
        m94Var.f0(new ad0(-9223372036854775807L));
    }

    public final x6c g(long j2) {
        x6c c0 = this.f.c0(0, 3);
        iq4 iq4Var = new iq4();
        iq4Var.s = oj7.n("text/vtt");
        iq4Var.d = this.a;
        iq4Var.x = j2;
        ksb.w(iq4Var, c0);
        this.f.B();
        return c0;
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
