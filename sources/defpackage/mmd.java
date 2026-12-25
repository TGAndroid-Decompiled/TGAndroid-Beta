package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class mmd implements rf4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final kcc b;
    public final ntf d;
    public final boolean e;
    public tf4 f;
    public int h;
    public final yd8 c = new yd8();
    public byte[] g = new byte[1024];

    public mmd(String str, kcc kccVar, ntf ntfVar, boolean z) {
        this.a = str;
        this.b = kccVar;
        this.d = ntfVar;
        this.e = z;
    }

    @Override
    public final int b(sf4 sf4Var, u41 u41Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((vg3) sf4Var).c;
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
        int read = ((vg3) sf4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        yd8 yd8Var = new yd8(this.g);
        nmd.d(yd8Var);
        String n2 = yd8Var.n(StandardCharsets.UTF_8);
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
                            j3 = nmd.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = swc.a;
                            j2 = swc.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw be8.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw be8.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = yd8Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = yd8Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (nmd.a.matcher(n3).matches()) {
                        do {
                            n = yd8Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = lmd.a.matcher(n3);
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
                long c = nmd.c(group3);
                String str2 = swc.a;
                long b = this.b.b(swc.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                llc g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                yd8 yd8Var2 = this.c;
                yd8Var2.L(i6, bArr2);
                g.e(this.h, yd8Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        vg3 vg3Var = (vg3) sf4Var;
        vg3Var.h(this.g, 0, 6, false);
        byte[] bArr = this.g;
        yd8 yd8Var = this.c;
        yd8Var.L(6, bArr);
        if (nmd.a(yd8Var)) {
            return true;
        }
        vg3Var.h(this.g, 6, 3, false);
        yd8Var.L(9, this.g);
        return nmd.a(yd8Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        if (this.e) {
            tf4Var = new tq4(tf4Var, this.d);
        }
        this.f = tf4Var;
        tf4Var.z1(new kf0(-9223372036854775807L));
    }

    public final llc g(long j2) {
        llc m1 = this.f.m1(0, 3);
        fx4 fx4Var = new fx4();
        fx4Var.s = lt7.n("text/vtt");
        fx4Var.d = this.a;
        fx4Var.x = j2;
        bxb.t(fx4Var, m1);
        this.f.Z();
        return m1;
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
