package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class j6d implements fa4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final syb b;
    public final mpf d;
    public final boolean e;
    public ha4 f;
    public int h;
    public final d38 c = new d38();
    public byte[] g = new byte[1024];

    public j6d(String str, syb sybVar, mpf mpfVar, boolean z) {
        this.a = str;
        this.b = sybVar;
        this.d = mpfVar;
        this.e = z;
    }

    @Override
    public final int b(ga4 ga4Var, t21 t21Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((bd3) ga4Var).c;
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
        int read = ((bd3) ga4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        d38 d38Var = new d38(this.g);
        k6d.d(d38Var);
        String n2 = d38Var.n(StandardCharsets.UTF_8);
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
                            j3 = k6d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = hic.a;
                            j2 = hic.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw g38.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw g38.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = d38Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = d38Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (k6d.a.matcher(n3).matches()) {
                        do {
                            n = d38Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = i6d.a.matcher(n3);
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
                long c = k6d.c(group3);
                String str2 = hic.a;
                long b = this.b.b(hic.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                v7c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                d38 d38Var2 = this.c;
                d38Var2.L(i6, bArr2);
                g.e(this.h, d38Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        bd3 bd3Var = (bd3) ga4Var;
        bd3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        d38 d38Var = this.c;
        d38Var.L(6, bArr);
        if (k6d.a(d38Var)) {
            return true;
        }
        bd3Var.d(this.g, 6, 3, false);
        d38Var.L(9, this.g);
        return k6d.a(d38Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        if (this.e) {
            ha4Var = new qk4(ha4Var, this.d);
        }
        this.f = ha4Var;
        ha4Var.m0(new nd0(-9223372036854775807L));
    }

    public final v7c g(long j2) {
        v7c e0 = this.f.e0(0, 3);
        cr4 cr4Var = new cr4();
        cr4Var.s = jk7.n("text/vtt");
        cr4Var.d = this.a;
        cr4Var.x = j2;
        utb.v(cr4Var, e0);
        this.f.B();
        return e0;
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
