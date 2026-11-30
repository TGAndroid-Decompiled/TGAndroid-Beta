package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class p2d implements n84 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final kvb b;
    public final rlf d;
    public final boolean e;
    public p84 f;
    public int h;
    public final b08 c = new b08();
    public byte[] g = new byte[1024];

    public p2d(String str, kvb kvbVar, rlf rlfVar, boolean z) {
        this.a = str;
        this.b = kvbVar;
        this.d = rlfVar;
        this.e = z;
    }

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((lb3) o84Var).c;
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
        int read = ((lb3) o84Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        b08 b08Var = new b08(this.g);
        q2d.d(b08Var);
        String n2 = b08Var.n(StandardCharsets.UTF_8);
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
                            j3 = q2d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = xec.a;
                            j2 = xec.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw e08.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw e08.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = b08Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = b08Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (q2d.a.matcher(n3).matches()) {
                        do {
                            n = b08Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = o2d.a.matcher(n3);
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
                long c = q2d.c(group3);
                String str2 = xec.a;
                long b = this.b.b(xec.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                o4c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                b08 b08Var2 = this.c;
                b08Var2.L(i6, bArr2);
                g.e(this.h, b08Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(o84 o84Var) {
        lb3 lb3Var = (lb3) o84Var;
        lb3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        b08 b08Var = this.c;
        b08Var.L(6, bArr);
        if (q2d.a(b08Var)) {
            return true;
        }
        lb3Var.d(this.g, 6, 3, false);
        b08Var.L(9, this.g);
        return q2d.a(b08Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        if (this.e) {
            p84Var = new si4(p84Var, this.d);
        }
        this.f = p84Var;
        p84Var.m0(new qc0(-9223372036854775807L));
    }

    public final o4c g(long j2) {
        o4c e0 = this.f.e0(0, 3);
        hp4 hp4Var = new hp4();
        hp4Var.s = lh7.n("text/vtt");
        hp4Var.d = this.a;
        hp4Var.x = j2;
        mqb.v(hp4Var, e0);
        this.f.D();
        return e0;
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
