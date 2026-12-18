package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class fld implements pe4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final pbc b;
    public final jsf d;
    public final boolean e;
    public re4 f;
    public int h;
    public final jd8 c = new jd8();
    public byte[] g = new byte[1024];

    public fld(String str, pbc pbcVar, jsf jsfVar, boolean z) {
        this.a = str;
        this.b = pbcVar;
        this.d = jsfVar;
        this.e = z;
    }

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((tf3) qe4Var).c;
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
        int read = ((tf3) qe4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        jd8 jd8Var = new jd8(this.g);
        gld.d(jd8Var);
        String n2 = jd8Var.n(StandardCharsets.UTF_8);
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
                            j3 = gld.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = ovc.a;
                            j2 = ovc.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw md8.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw md8.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = jd8Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = jd8Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (gld.a.matcher(n3).matches()) {
                        do {
                            n = jd8Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = eld.a.matcher(n3);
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
                long c = gld.c(group3);
                String str2 = ovc.a;
                long b = this.b.b(ovc.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                rkc g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                jd8 jd8Var2 = this.c;
                jd8Var2.L(i6, bArr2);
                g.e(this.h, jd8Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        tf3 tf3Var = (tf3) qe4Var;
        tf3Var.l(this.g, 0, 6, false);
        byte[] bArr = this.g;
        jd8 jd8Var = this.c;
        jd8Var.L(6, bArr);
        if (gld.a(jd8Var)) {
            return true;
        }
        tf3Var.l(this.g, 6, 3, false);
        jd8Var.L(9, this.g);
        return gld.a(jd8Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        if (this.e) {
            re4Var = new pp4(re4Var, this.d);
        }
        this.f = re4Var;
        re4Var.S1(new ke0(-9223372036854775807L));
    }

    public final rkc g(long j2) {
        rkc I1 = this.f.I1(0, 3);
        dw4 dw4Var = new dw4();
        dw4Var.s = ns7.n("text/vtt");
        dw4Var.d = this.a;
        dw4Var.x = j2;
        cyb.t(dw4Var, I1);
        this.f.E0();
        return I1;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
