package defpackage;

import android.util.SparseIntArray;
public final class i63 extends j63 {
    public final byte g;

    public i63() {
        this.g = (byte) 0;
        this.b.put(xrb.d6, -14537933);
        this.b.put(xrb.h5, -14537933);
        this.b.put(xrb.a7, -13616313);
        this.b.put(xrb.e7, -14142917);
        this.b.put(xrb.f7, -8090220);
        this.b.put(xrb.Ti, -14142917);
        this.b.put(xrb.G8, -13616313);
        this.b.put(xrb.H8, -14733761);
        this.b.put(xrb.F8, -1);
        this.b.put(xrb.E8, -1);
        this.b.put(xrb.wj, -231982259);
        this.b.put(xrb.v6, -11683585);
        this.b.put(xrb.u6, -10637330);
        this.b.put(xrb.W6, -12692893);
        this.b.put(xrb.i7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(xrb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(xrb.h5, -14671840);
                return;
            case 3:
                int i = xrb.a7;
                int i2 = xrb.h5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(xrb.d7, -15264235);
                sparseIntArray.put(xrb.Oe, xrb.p1(0.45f, -1));
                sparseIntArray.put(xrb.i5, 352321535);
                sparseIntArray.put(xrb.zf, h(i2));
                return;
            default:
                return;
        }
    }

    public i63(byte b) {
        this.g = b;
    }
}
