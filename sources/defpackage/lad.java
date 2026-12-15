package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class lad implements za4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final u2c b;
    public final ktf d;
    public final boolean e;
    public bb4 f;
    public int h;
    public final p68 c = new p68();
    public byte[] g = new byte[1024];

    public lad(String str, u2c u2cVar, ktf ktfVar, boolean z) {
        this.a = str;
        this.b = u2cVar;
        this.d = ktfVar;
        this.e = z;
    }

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((yd3) ab4Var).c;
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
        int read = ((yd3) ab4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        p68 p68Var = new p68(this.g);
        mad.d(p68Var);
        String n2 = p68Var.n(StandardCharsets.UTF_8);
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
                            j3 = mad.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = gmc.a;
                            j2 = gmc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw s68.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw s68.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = p68Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = p68Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (mad.a.matcher(n3).matches()) {
                        do {
                            n = p68Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = kad.a.matcher(n3);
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
                long c = mad.c(group3);
                String str2 = gmc.a;
                long b = this.b.b(gmc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                wbc g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                p68 p68Var2 = this.c;
                p68Var2.L(i6, bArr2);
                g.e(this.h, p68Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        yd3 yd3Var = (yd3) ab4Var;
        yd3Var.f(this.g, 0, 6, false);
        byte[] bArr = this.g;
        p68 p68Var = this.c;
        p68Var.L(6, bArr);
        if (mad.a(p68Var)) {
            return true;
        }
        yd3Var.f(this.g, 6, 3, false);
        p68Var.L(9, this.g);
        return mad.a(p68Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        if (this.e) {
            bb4Var = new tl4(bb4Var, this.d);
        }
        this.f = bb4Var;
        bb4Var.w0(new zd0(-9223372036854775807L));
    }

    public final wbc g(long j2) {
        wbc m0 = this.f.m0(0, 3);
        es4 es4Var = new es4();
        es4Var.s = qm7.n("text/vtt");
        es4Var.d = this.a;
        es4Var.x = j2;
        c4c.v(es4Var, m0);
        this.f.C();
        return m0;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
