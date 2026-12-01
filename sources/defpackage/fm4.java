package defpackage;

import java.nio.ByteOrder;
import java.util.Collections;
public final class fm4 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final u07 k;
    public final gj7 l;

    public fm4(int i, byte[] bArr) {
        ne1 ne1Var = new ne1(bArr.length, bArr);
        ne1Var.l(i << 3);
        this.a = ne1Var.f(16);
        this.b = ne1Var.f(16);
        this.c = ne1Var.f(24);
        this.d = ne1Var.f(24);
        int f = ne1Var.f(20);
        this.e = f;
        this.f = d(f);
        this.g = ne1Var.f(3) + 1;
        int f2 = ne1Var.f(5) + 1;
        this.h = f2;
        this.i = a(f2);
        this.j = ne1Var.h(36);
        this.k = null;
        this.l = null;
    }

    public static int a(int i) {
        if (i != 8) {
            if (i != 12) {
                if (i != 16) {
                    if (i != 20) {
                        if (i != 24) {
                            if (i != 32) {
                                return -1;
                            }
                            return 7;
                        }
                        return 6;
                    }
                    return 5;
                }
                return 4;
            }
            return 2;
        }
        return 1;
    }

    public static int d(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.e;
    }

    public final kq4 c(byte[] bArr, gj7 gj7Var) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        gj7 gj7Var2 = this.l;
        if (gj7Var2 != null) {
            gj7Var = gj7Var2.b(gj7Var);
        }
        jq4 jq4Var = new jq4();
        jq4Var.s = pj7.n("audio/flac");
        jq4Var.t = i;
        jq4Var.M = this.g;
        jq4Var.O = this.e;
        String str = jhc.a;
        jq4Var.P = jhc.F(this.h, ByteOrder.LITTLE_ENDIAN);
        jq4Var.v = Collections.singletonList(bArr);
        jq4Var.l = gj7Var;
        return new kq4(jq4Var);
    }

    public fm4(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, u07 u07Var, gj7 gj7Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = d(i5);
        this.g = i6;
        this.h = i7;
        this.i = a(i7);
        this.j = j;
        this.k = u07Var;
        this.l = gj7Var;
    }
}
