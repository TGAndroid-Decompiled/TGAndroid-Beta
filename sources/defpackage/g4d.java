package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class g4d implements p84 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final rwb b;
    public final jnf d;
    public final boolean e;
    public r84 f;
    public int h;
    public final i18 c = new i18();
    public byte[] g = new byte[1024];

    public g4d(String str, rwb rwbVar, jnf jnfVar, boolean z) {
        this.a = str;
        this.b = rwbVar;
        this.d = jnfVar;
        this.e = z;
    }

    @Override
    public final int b(q84 q84Var, w11 w11Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((ob3) q84Var).c;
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
        int read = ((ob3) q84Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        i18 i18Var = new i18(this.g);
        h4d.d(i18Var);
        String n2 = i18Var.n(StandardCharsets.UTF_8);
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
                            j3 = h4d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = egc.a;
                            j2 = egc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw l18.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw l18.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = i18Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = i18Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (h4d.a.matcher(n3).matches()) {
                        do {
                            n = i18Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = f4d.a.matcher(n3);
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
                long c = h4d.c(group3);
                String str2 = egc.a;
                long b = this.b.b(egc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                v5c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                i18 i18Var2 = this.c;
                i18Var2.L(i6, bArr2);
                g.e(this.h, i18Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(q84 q84Var) {
        ob3 ob3Var = (ob3) q84Var;
        ob3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        i18 i18Var = this.c;
        i18Var.L(6, bArr);
        if (h4d.a(i18Var)) {
            return true;
        }
        ob3Var.d(this.g, 6, 3, false);
        i18Var.L(9, this.g);
        return h4d.a(i18Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        if (this.e) {
            r84Var = new zi4(r84Var, this.d);
        }
        this.f = r84Var;
        r84Var.m0(new qc0(-9223372036854775807L));
    }

    public final v5c g(long j2) {
        v5c e0 = this.f.e0(0, 3);
        mp4 mp4Var = new mp4();
        mp4Var.s = oi7.n("text/vtt");
        mp4Var.d = this.a;
        mp4Var.x = j2;
        irb.w(mp4Var, e0);
        this.f.C();
        return e0;
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
