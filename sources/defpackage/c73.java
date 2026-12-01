package defpackage;

import android.util.SparseIntArray;
public final class c73 extends d73 {
    public final byte g;

    public c73() {
        this.g = (byte) 0;
        this.b.put(zsb.d6, -14537933);
        this.b.put(zsb.h5, -14537933);
        this.b.put(zsb.a7, -13616313);
        this.b.put(zsb.e7, -14142917);
        this.b.put(zsb.f7, -8090220);
        this.b.put(zsb.Ti, -14142917);
        this.b.put(zsb.G8, -13616313);
        this.b.put(zsb.H8, -14733761);
        this.b.put(zsb.F8, -1);
        this.b.put(zsb.E8, -1);
        this.b.put(zsb.wj, -231982259);
        this.b.put(zsb.v6, -11683585);
        this.b.put(zsb.u6, -10637330);
        this.b.put(zsb.W6, -12692893);
        this.b.put(zsb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(zsb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(zsb.h5, -14671840);
                return;
            case 3:
                int i = zsb.a7;
                int i2 = zsb.h5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(zsb.d7, -15264235);
                sparseIntArray.put(zsb.Oe, zsb.p1(0.45f, -1));
                sparseIntArray.put(zsb.i5, 352321535);
                sparseIntArray.put(zsb.zf, i(i2));
                return;
            default:
                return;
        }
    }

    public c73(byte b) {
        this.g = b;
    }
}
