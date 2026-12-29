package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class f1g implements xb4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final bre b;
    public final yji d;
    public final boolean e;
    public zb4 f;
    public int h;
    public final r88 c = new r88();
    public byte[] g = new byte[1024];

    public f1g(String str, bre breVar, yji yjiVar, boolean z) {
        this.a = str;
        this.b = breVar;
        this.d = yjiVar;
        this.e = z;
    }

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((td3) yb4Var).c;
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
        int read = ((td3) yb4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        r88 r88Var = new r88(this.g);
        g1g.d(r88Var);
        String n2 = r88Var.n(StandardCharsets.UTF_8);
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
                            j3 = g1g.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = lbf.a;
                            j2 = lbf.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw u88.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw u88.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = r88Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = r88Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (g1g.a.matcher(n3).matches()) {
                        do {
                            n = r88Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = e1g.a.matcher(n3);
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
                long c = g1g.c(group3);
                String str2 = lbf.a;
                long b = this.b.b(lbf.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                e0f g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                r88 r88Var2 = this.c;
                r88Var2.L(i6, bArr2);
                g.e(this.h, r88Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        td3 td3Var = (td3) yb4Var;
        td3Var.i(this.g, 0, 6, false);
        byte[] bArr = this.g;
        r88 r88Var = this.c;
        r88Var.L(6, bArr);
        if (g1g.a(r88Var)) {
            return true;
        }
        td3Var.i(this.g, 6, 3, false);
        r88Var.L(9, this.g);
        return g1g.a(r88Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        if (this.e) {
            zb4Var = new tm4(zb4Var, this.d);
        }
        this.f = zb4Var;
        zb4Var.h1(new pe0(-9223372036854775807L));
    }

    public final e0f g(long j2) {
        e0f Z0 = this.f.Z0(0, 3);
        dt4 dt4Var = new dt4();
        dt4Var.s = xn7.n("text/vtt");
        dt4Var.d = this.a;
        dt4Var.x = j2;
        mob.u(dt4Var, Z0);
        this.f.z0();
        return Z0;
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
