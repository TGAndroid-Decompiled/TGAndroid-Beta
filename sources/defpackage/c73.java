package defpackage;

import android.util.SparseIntArray;
public final class c73 extends d73 {
    public final byte g;

    public c73() {
        this.g = (byte) 0;
        this.b.put(ctb.d6, -14537933);
        this.b.put(ctb.h5, -14537933);
        this.b.put(ctb.a7, -13616313);
        this.b.put(ctb.e7, -14142917);
        this.b.put(ctb.f7, -8090220);
        this.b.put(ctb.Ti, -14142917);
        this.b.put(ctb.G8, -13616313);
        this.b.put(ctb.H8, -14733761);
        this.b.put(ctb.F8, -1);
        this.b.put(ctb.E8, -1);
        this.b.put(ctb.wj, -231982259);
        this.b.put(ctb.v6, -11683585);
        this.b.put(ctb.u6, -10637330);
        this.b.put(ctb.W6, -12692893);
        this.b.put(ctb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(ctb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(ctb.h5, -14671840);
                return;
            case 3:
                int i = ctb.a7;
                int i2 = ctb.h5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(ctb.d7, -15264235);
                sparseIntArray.put(ctb.Oe, ctb.p1(0.45f, -1));
                sparseIntArray.put(ctb.i5, 352321535);
                sparseIntArray.put(ctb.zf, i(i2));
                return;
            default:
                return;
        }
    }

    public c73(byte b) {
        this.g = b;
    }
}
