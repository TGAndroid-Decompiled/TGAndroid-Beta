package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class ac4 implements kt7 {
    public static final cx4 g;
    public static final cx4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("application/id3");
        g = new cx4(bx4Var);
        bx4 bx4Var2 = new bx4();
        bx4Var2.s = vt7.n("application/x-scte35");
        h = new cx4(bx4Var2);
    }

    public ac4(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override
    public final cx4 a() {
        String str = this.a;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1468477611:
                if (str.equals("urn:scte:scte35:2014:bin")) {
                    c = 0;
                    break;
                }
                break;
            case -795945609:
                if (str.equals("https://aomedia.org/emsg/ID3")) {
                    c = 1;
                    break;
                }
                break;
            case 1303648457:
                if (str.equals("https://developer.apple.com/streaming/emsg-id3")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return h;
            case 1:
            case 2:
                return g;
            default:
                return null;
        }
    }

    @Override
    public final byte[] c() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ac4.class == obj.getClass()) {
                ac4 ac4Var = (ac4) obj;
                if (this.c == ac4Var.c && this.d == ac4Var.d && Objects.equals(this.a, ac4Var.a) && this.b.equals(ac4Var.b) && Arrays.equals(this.e, ac4Var.e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2 = this.f;
        if (i2 == 0) {
            String str = this.a;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int k = sw2.k((527 + i) * 31, 31, this.b);
            long j = this.c;
            long j2 = this.d;
            int hashCode = Arrays.hashCode(this.e) + ((((k + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31);
            this.f = hashCode;
            return hashCode;
        }
        return i2;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override
    public final void b(r67 r67Var) {
    }
}
