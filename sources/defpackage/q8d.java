package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class q8d implements la4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final d1c b;
    public final rrf d;
    public final boolean e;
    public na4 f;
    public int h;
    public final o58 c = new o58();
    public byte[] g = new byte[1024];

    public q8d(String str, d1c d1cVar, rrf rrfVar, boolean z) {
        this.a = str;
        this.b = d1cVar;
        this.d = rrfVar;
        this.e = z;
    }

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((kd3) ma4Var).c;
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
        int read = ((kd3) ma4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        o58 o58Var = new o58(this.g);
        r8d.d(o58Var);
        String n2 = o58Var.n(StandardCharsets.UTF_8);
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
                            j3 = r8d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = nkc.a;
                            j2 = nkc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw r58.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw r58.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = o58Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = o58Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (r8d.a.matcher(n3).matches()) {
                        do {
                            n = o58Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = p8d.a.matcher(n3);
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
                long c = r8d.c(group3);
                String str2 = nkc.a;
                long b = this.b.b(nkc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                dac g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                o58 o58Var2 = this.c;
                o58Var2.L(i6, bArr2);
                g.e(this.h, o58Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        kd3 kd3Var = (kd3) ma4Var;
        kd3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        o58 o58Var = this.c;
        o58Var.L(6, bArr);
        if (r8d.a(o58Var)) {
            return true;
        }
        kd3Var.d(this.g, 6, 3, false);
        o58Var.L(9, this.g);
        return r8d.a(o58Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        if (this.e) {
            na4Var = new hl4(na4Var, this.d);
        }
        this.f = na4Var;
        na4Var.Q0(new yd0(-9223372036854775807L));
    }

    public final dac g(long j2) {
        dac o0 = this.f.o0(0, 3);
        rr4 rr4Var = new rr4();
        rr4Var.s = tl7.n("text/vtt");
        rr4Var.d = this.a;
        rr4Var.x = j2;
        gwb.v(rr4Var, o0);
        this.f.B();
        return o0;
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
