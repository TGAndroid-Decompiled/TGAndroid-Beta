package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class und implements tf4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final udc b;
    public final wuf d;
    public final boolean e;
    public vf4 f;
    public int h;
    public final ye8 c = new ye8();
    public byte[] g = new byte[1024];

    public und(String str, udc udcVar, wuf wufVar, boolean z) {
        this.a = str;
        this.b = udcVar;
        this.d = wufVar;
        this.e = z;
    }

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((xg3) uf4Var).c;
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
        int read = ((xg3) uf4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        ye8 ye8Var = new ye8(this.g);
        vnd.d(ye8Var);
        String n2 = ye8Var.n(StandardCharsets.UTF_8);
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
                            j3 = vnd.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = ayc.a;
                            j2 = ayc.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw bf8.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw bf8.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = ye8Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = ye8Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (vnd.a.matcher(n3).matches()) {
                        do {
                            n = ye8Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = tnd.a.matcher(n3);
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
                long c = vnd.c(group3);
                String str2 = ayc.a;
                long b = this.b.b(ayc.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                vmc g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                ye8 ye8Var2 = this.c;
                ye8Var2.L(i6, bArr2);
                g.e(this.h, ye8Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        xg3 xg3Var = (xg3) uf4Var;
        xg3Var.h(this.g, 0, 6, false);
        byte[] bArr = this.g;
        ye8 ye8Var = this.c;
        ye8Var.L(6, bArr);
        if (vnd.a(ye8Var)) {
            return true;
        }
        xg3Var.h(this.g, 6, 3, false);
        ye8Var.L(9, this.g);
        return vnd.a(ye8Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        if (this.e) {
            vf4Var = new vq4(vf4Var, this.d);
        }
        this.f = vf4Var;
        vf4Var.A1(new kf0(-9223372036854775807L));
    }

    public final vmc g(long j2) {
        vmc n1 = this.f.n1(0, 3);
        hx4 hx4Var = new hx4();
        hx4Var.s = zt7.n("text/vtt");
        hx4Var.d = this.a;
        hx4Var.x = j2;
        xyb.t(hx4Var, n1);
        this.f.a0();
        return n1;
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
