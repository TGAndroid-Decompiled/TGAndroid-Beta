package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class j5d implements l94 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final xxb b;
    public final lof d;
    public final boolean e;
    public n94 f;
    public int h;
    public final m28 c = new m28();
    public byte[] g = new byte[1024];

    public j5d(String str, xxb xxbVar, lof lofVar, boolean z) {
        this.a = str;
        this.b = xxbVar;
        this.d = lofVar;
        this.e = z;
    }

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((ic3) m94Var).c;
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
        int read = ((ic3) m94Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        m28 m28Var = new m28(this.g);
        k5d.d(m28Var);
        String n2 = m28Var.n(StandardCharsets.UTF_8);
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
                            j3 = k5d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = jhc.a;
                            j2 = jhc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw p28.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw p28.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = m28Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = m28Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (k5d.a.matcher(n3).matches()) {
                        do {
                            n = m28Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = i5d.a.matcher(n3);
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
                long c = k5d.c(group3);
                String str2 = jhc.a;
                long b = this.b.b(jhc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                a7c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                m28 m28Var2 = this.c;
                m28Var2.L(i6, bArr2);
                g.e(this.h, m28Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(m94 m94Var) {
        ic3 ic3Var = (ic3) m94Var;
        ic3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        m28 m28Var = this.c;
        m28Var.L(6, bArr);
        if (k5d.a(m28Var)) {
            return true;
        }
        ic3Var.d(this.g, 6, 3, false);
        m28Var.L(9, this.g);
        return k5d.a(m28Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        if (this.e) {
            n94Var = new wj4(n94Var, this.d);
        }
        this.f = n94Var;
        n94Var.f0(new ad0(-9223372036854775807L));
    }

    public final a7c g(long j2) {
        a7c c0 = this.f.c0(0, 3);
        jq4 jq4Var = new jq4();
        jq4Var.s = pj7.n("text/vtt");
        jq4Var.d = this.a;
        jq4Var.x = j2;
        nsb.w(jq4Var, c0);
        this.f.B();
        return c0;
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
