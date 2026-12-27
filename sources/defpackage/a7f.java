package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class a7f implements mf4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final ywd b;
    public final ceh d;
    public final boolean e;
    public of4 f;
    public int h;
    public final te8 c = new te8();
    public byte[] g = new byte[1024];

    public a7f(String str, ywd ywdVar, ceh cehVar, boolean z) {
        this.a = str;
        this.b = ywdVar;
        this.d = cehVar;
        this.e = z;
    }

    @Override
    public final int b(nf4 nf4Var, q41 q41Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((pg3) nf4Var).c;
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
        int read = ((pg3) nf4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        te8 te8Var = new te8(this.g);
        b7f.d(te8Var);
        String n2 = te8Var.n(StandardCharsets.UTF_8);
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
                            j3 = b7f.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = ghe.a;
                            j2 = ghe.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw we8.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw we8.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = te8Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = te8Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (b7f.a.matcher(n3).matches()) {
                        do {
                            n = te8Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = z6f.a.matcher(n3);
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
                long c = b7f.c(group3);
                String str2 = ghe.a;
                long b = this.b.b(ghe.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                z5e g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                te8 te8Var2 = this.c;
                te8Var2.L(i6, bArr2);
                g.e(this.h, te8Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        pg3 pg3Var = (pg3) nf4Var;
        pg3Var.e(this.g, 0, 6, false);
        byte[] bArr = this.g;
        te8 te8Var = this.c;
        te8Var.L(6, bArr);
        if (b7f.a(te8Var)) {
            return true;
        }
        pg3Var.e(this.g, 6, 3, false);
        te8Var.L(9, this.g);
        return b7f.a(te8Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        if (this.e) {
            of4Var = new mq4(of4Var, this.d);
        }
        this.f = of4Var;
        of4Var.F0(new if0(-9223372036854775807L));
    }

    public final z5e g(long j2) {
        z5e E0 = this.f.E0(0, 3);
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("text/vtt");
        bx4Var.d = this.a;
        bx4Var.x = j2;
        ayb.t(bx4Var, E0);
        this.f.S();
        return E0;
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
