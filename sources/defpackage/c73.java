package defpackage;

import android.util.SparseIntArray;
public final class c73 extends d73 {
    public final byte g;

    public c73() {
        this.g = (byte) 0;
        this.b.put(etb.d6, -14537933);
        this.b.put(etb.h5, -14537933);
        this.b.put(etb.a7, -13616313);
        this.b.put(etb.e7, -14142917);
        this.b.put(etb.f7, -8090220);
        this.b.put(etb.Ti, -14142917);
        this.b.put(etb.G8, -13616313);
        this.b.put(etb.H8, -14733761);
        this.b.put(etb.F8, -1);
        this.b.put(etb.E8, -1);
        this.b.put(etb.wj, -231982259);
        this.b.put(etb.v6, -11683585);
        this.b.put(etb.u6, -10637330);
        this.b.put(etb.W6, -12692893);
        this.b.put(etb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(etb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(etb.h5, -14671840);
                return;
            case 3:
                int i = etb.a7;
                int i2 = etb.h5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(etb.d7, -15264235);
                sparseIntArray.put(etb.Oe, etb.p1(0.45f, -1));
                sparseIntArray.put(etb.i5, 352321535);
                sparseIntArray.put(etb.zf, i(i2));
                return;
            default:
                return;
        }
    }

    public c73(byte b) {
        this.g = b;
    }
}
