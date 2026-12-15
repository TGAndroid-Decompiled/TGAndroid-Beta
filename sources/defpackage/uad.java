package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class uad implements bb4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final c3c b;
    public final utf d;
    public final boolean e;
    public db4 f;
    public int h;
    public final s68 c = new s68();
    public byte[] g = new byte[1024];

    public uad(String str, c3c c3cVar, utf utfVar, boolean z) {
        this.a = str;
        this.b = c3cVar;
        this.d = utfVar;
        this.e = z;
    }

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((yd3) cb4Var).c;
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
        int read = ((yd3) cb4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        s68 s68Var = new s68(this.g);
        vad.d(s68Var);
        String n2 = s68Var.n(StandardCharsets.UTF_8);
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
                            j3 = vad.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = nmc.a;
                            j2 = nmc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw v68.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw v68.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = s68Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = s68Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (vad.a.matcher(n3).matches()) {
                        do {
                            n = s68Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = tad.a.matcher(n3);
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
                long c = vad.c(group3);
                String str2 = nmc.a;
                long b = this.b.b(nmc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                dcc g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                s68 s68Var2 = this.c;
                s68Var2.L(i6, bArr2);
                g.e(this.h, s68Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        yd3 yd3Var = (yd3) cb4Var;
        yd3Var.f(this.g, 0, 6, false);
        byte[] bArr = this.g;
        s68 s68Var = this.c;
        s68Var.L(6, bArr);
        if (vad.a(s68Var)) {
            return true;
        }
        yd3Var.f(this.g, 6, 3, false);
        s68Var.L(9, this.g);
        return vad.a(s68Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        if (this.e) {
            db4Var = new vl4(db4Var, this.d);
        }
        this.f = db4Var;
        db4Var.w0(new zd0(-9223372036854775807L));
    }

    public final dcc g(long j2) {
        dcc m0 = this.f.m0(0, 3);
        gs4 gs4Var = new gs4();
        gs4Var.s = tm7.n("text/vtt");
        gs4Var.d = this.a;
        gs4Var.x = j2;
        j4c.v(gs4Var, m0);
        this.f.C();
        return m0;
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
