package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class i6d implements ea4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final ryb b;
    public final lpf d;
    public final boolean e;
    public ga4 f;
    public int h;
    public final c38 c = new c38();
    public byte[] g = new byte[1024];

    public i6d(String str, ryb rybVar, lpf lpfVar, boolean z) {
        this.a = str;
        this.b = rybVar;
        this.d = lpfVar;
        this.e = z;
    }

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((bd3) fa4Var).c;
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
        int read = ((bd3) fa4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        c38 c38Var = new c38(this.g);
        j6d.d(c38Var);
        String n2 = c38Var.n(StandardCharsets.UTF_8);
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
                            j3 = j6d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = gic.a;
                            j2 = gic.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw f38.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw f38.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = c38Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = c38Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (j6d.a.matcher(n3).matches()) {
                        do {
                            n = c38Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = h6d.a.matcher(n3);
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
                long c = j6d.c(group3);
                String str2 = gic.a;
                long b = this.b.b(gic.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                u7c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                c38 c38Var2 = this.c;
                c38Var2.L(i6, bArr2);
                g.e(this.h, c38Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        c38 c38Var = this.c;
        c38Var.L(6, bArr);
        if (j6d.a(c38Var)) {
            return true;
        }
        bd3Var.d(this.g, 6, 3, false);
        c38Var.L(9, this.g);
        return j6d.a(c38Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        if (this.e) {
            ga4Var = new pk4(ga4Var, this.d);
        }
        this.f = ga4Var;
        ga4Var.m0(new nd0(-9223372036854775807L));
    }

    public final u7c g(long j2) {
        u7c e0 = this.f.e0(0, 3);
        br4 br4Var = new br4();
        br4Var.s = ik7.n("text/vtt");
        br4Var.d = this.a;
        br4Var.x = j2;
        ttb.v(br4Var, e0);
        this.f.B();
        return e0;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
