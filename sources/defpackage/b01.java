package defpackage;

import android.util.SparseArray;
import java.lang.reflect.Array;
public final class b01 implements zz0 {
    public final byte a = 1;
    public final int b;
    public final int c;
    public final Object d;

    public b01(np7 np7Var, is4 is4Var) {
        m88 m88Var = np7Var.e;
        this.d = m88Var;
        m88Var.N(12);
        int E = m88Var.E();
        if ("audio/raw".equals(is4Var.t)) {
            int u = spc.u(is4Var.Q) * is4Var.N;
            if (E % u != 0) {
                rtd.f("BoxParsers", "Audio sample size mismatch. stsd sample size: " + u + ", stsz sample size: " + E);
                E = u;
            }
        }
        this.b = E == 0 ? -1 : E;
        this.c = m88Var.E();
    }

    @Override
    public final int a() {
        return this.b;
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final int c() {
        int i = this.b;
        if (i == -1) {
            return ((m88) this.d).E();
        }
        return i;
    }

    public final byte d(int i, int i2) {
        return ((byte[][]) this.d)[i2][i];
    }

    public final void e(int i, int i2, int i3) {
        ((byte[][]) this.d)[i2][i] = (byte) i3;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                int i = this.b;
                int i2 = this.c;
                StringBuilder sb = new StringBuilder(((i << 1) * i2) + 2);
                for (int i3 = 0; i3 < i2; i3++) {
                    byte[] bArr = ((byte[][]) this.d)[i3];
                    for (int i4 = 0; i4 < i; i4++) {
                        byte b = bArr[i4];
                        if (b != 0) {
                            if (b != 1) {
                                sb.append("  ");
                            } else {
                                sb.append(" 1");
                            }
                        } else {
                            sb.append(" 0");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public b01(int i, int i2, SparseArray sparseArray) {
        this.b = i;
        this.c = i2;
        this.d = sparseArray;
    }

    public b01(int i, int i2) {
        this.d = (byte[][]) Array.newInstance(Byte.TYPE, i2, i);
        this.b = i;
        this.c = i2;
    }
}
