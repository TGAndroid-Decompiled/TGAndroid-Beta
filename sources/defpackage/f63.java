package defpackage;

import android.util.SparseIntArray;
public final class f63 extends g63 {
    public final byte g;

    public f63() {
        this.g = (byte) 0;
        this.b.put(pqb.d6, -14537933);
        this.b.put(pqb.h5, -14537933);
        this.b.put(pqb.a7, -13616313);
        this.b.put(pqb.e7, -14142917);
        this.b.put(pqb.f7, -8090220);
        this.b.put(pqb.Ti, -14142917);
        this.b.put(pqb.G8, -13616313);
        this.b.put(pqb.H8, -14733761);
        this.b.put(pqb.F8, -1);
        this.b.put(pqb.E8, -1);
        this.b.put(pqb.wj, -231982259);
        this.b.put(pqb.v6, -11683585);
        this.b.put(pqb.u6, -10637330);
        this.b.put(pqb.W6, -12692893);
        this.b.put(pqb.i7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(pqb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(pqb.h5, -14671840);
                return;
            case 3:
                int i = pqb.a7;
                int i2 = pqb.h5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(pqb.d7, -15264235);
                sparseIntArray.put(pqb.Oe, pqb.p1(0.45f, -1));
                sparseIntArray.put(pqb.i5, 352321535);
                sparseIntArray.put(pqb.zf, h(i2));
                return;
            default:
                return;
        }
    }

    public f63(byte b) {
        this.g = b;
    }
}
