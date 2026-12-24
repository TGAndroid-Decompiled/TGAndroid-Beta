package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class eed implements za4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final w5c b;
    public final gxf d;
    public final boolean e;
    public bb4 f;
    public int h;
    public final m88 c = new m88();
    public byte[] g = new byte[1024];

    public eed(String str, w5c w5cVar, gxf gxfVar, boolean z) {
        this.a = str;
        this.b = w5cVar;
        this.d = gxfVar;
        this.e = z;
    }

    @Override
    public final int b(ab4 ab4Var, b31 b31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((sd3) ab4Var).c;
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
        int read = ((sd3) ab4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        m88 m88Var = new m88(this.g);
        fed.d(m88Var);
        String n2 = m88Var.n(StandardCharsets.UTF_8);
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
                            j3 = fed.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = spc.a;
                            j2 = spc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw p88.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw p88.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = m88Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = m88Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (fed.a.matcher(n3).matches()) {
                        do {
                            n = m88Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = ded.a.matcher(n3);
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
                long c = fed.c(group3);
                String str2 = spc.a;
                long b = this.b.b(spc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                wec g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                m88 m88Var2 = this.c;
                m88Var2.L(i6, bArr2);
                g.e(this.h, m88Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        sd3 sd3Var = (sd3) ab4Var;
        sd3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        m88 m88Var = this.c;
        m88Var.L(6, bArr);
        if (fed.a(m88Var)) {
            return true;
        }
        sd3Var.d(this.g, 6, 3, false);
        m88Var.L(9, this.g);
        return fed.a(m88Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        if (this.e) {
            bb4Var = new sl4(bb4Var, this.d);
        }
        this.f = bb4Var;
        bb4Var.u0(new zd0(-9223372036854775807L));
    }

    public final wec g(long j2) {
        wec r0 = this.f.r0(0, 3);
        hs4 hs4Var = new hs4();
        hs4Var.s = yn7.n("text/vtt");
        hs4Var.d = this.a;
        hs4Var.x = j2;
        m0c.v(hs4Var, r0);
        this.f.j0();
        return r0;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
