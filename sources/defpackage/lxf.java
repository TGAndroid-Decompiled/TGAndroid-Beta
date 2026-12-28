package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class lxf implements wb4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final aoe b;
    public final egi d;
    public final boolean e;
    public yb4 f;
    public int h;
    public final z68 c = new z68();
    public byte[] g = new byte[1024];

    public lxf(String str, aoe aoeVar, egi egiVar, boolean z) {
        this.a = str;
        this.b = aoeVar;
        this.d = egiVar;
        this.e = z;
    }

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((sd3) xb4Var).c;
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
        int read = ((sd3) xb4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        z68 z68Var = new z68(this.g);
        mxf.d(z68Var);
        String n2 = z68Var.n(StandardCharsets.UTF_8);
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
                            j3 = mxf.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = t7f.a;
                            j2 = t7f.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw c78.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw c78.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = z68Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = z68Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (mxf.a.matcher(n3).matches()) {
                        do {
                            n = z68Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = kxf.a.matcher(n3);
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
                long c = mxf.c(group3);
                String str2 = t7f.a;
                long b = this.b.b(t7f.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                axe g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                z68 z68Var2 = this.c;
                z68Var2.L(i6, bArr2);
                g.e(this.h, z68Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        sd3 sd3Var = (sd3) xb4Var;
        sd3Var.i(this.g, 0, 6, false);
        byte[] bArr = this.g;
        z68 z68Var = this.c;
        z68Var.L(6, bArr);
        if (mxf.a(z68Var)) {
            return true;
        }
        sd3Var.i(this.g, 6, 3, false);
        z68Var.L(9, this.g);
        return mxf.a(z68Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        if (this.e) {
            yb4Var = new sm4(yb4Var, this.d);
        }
        this.f = yb4Var;
        yb4Var.Z0(new pe0(-9223372036854775807L));
    }

    public final axe g(long j2) {
        axe X0 = this.f.X0(0, 3);
        ct4 ct4Var = new ct4();
        ct4Var.s = sm7.n("text/vtt");
        ct4Var.d = this.a;
        ct4Var.x = j2;
        emb.u(ct4Var, X0);
        this.f.n0();
        return X0;
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
