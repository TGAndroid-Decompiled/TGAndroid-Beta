package defpackage;

import android.util.SparseIntArray;
public final class e73 extends f73 {
    public final byte g;

    public e73() {
        this.g = (byte) 0;
        this.b.put(brb.d6, -14537933);
        this.b.put(brb.h5, -14537933);
        this.b.put(brb.a7, -13616313);
        this.b.put(brb.e7, -14142917);
        this.b.put(brb.f7, -8090220);
        this.b.put(brb.Ti, -14142917);
        this.b.put(brb.G8, -13616313);
        this.b.put(brb.H8, -14733761);
        this.b.put(brb.F8, -1);
        this.b.put(brb.E8, -1);
        this.b.put(brb.wj, -231982259);
        this.b.put(brb.v6, -11683585);
        this.b.put(brb.u6, -10637330);
        this.b.put(brb.W6, -12692893);
        this.b.put(brb.i7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(brb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(brb.h5, -14671840);
                return;
            case 3:
                int i = brb.a7;
                int i2 = brb.h5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(brb.d7, -15264235);
                sparseIntArray.put(brb.Oe, brb.p1(0.45f, -1));
                sparseIntArray.put(brb.i5, 352321535);
                sparseIntArray.put(brb.zf, h(i2));
                return;
            default:
                return;
        }
    }

    public e73(byte b) {
        this.g = b;
    }
}
