package defpackage;

import android.util.SparseIntArray;
public final class v73 extends w73 {
    public final byte g;

    public v73() {
        this.g = (byte) 0;
        this.b.put(lvb.d6, -14537933);
        this.b.put(lvb.h5, -14537933);
        this.b.put(lvb.a7, -13616313);
        this.b.put(lvb.e7, -14142917);
        this.b.put(lvb.f7, -8090220);
        this.b.put(lvb.Ti, -14142917);
        this.b.put(lvb.G8, -13616313);
        this.b.put(lvb.H8, -14733761);
        this.b.put(lvb.F8, -1);
        this.b.put(lvb.E8, -1);
        this.b.put(lvb.wj, -231982259);
        this.b.put(lvb.v6, -11683585);
        this.b.put(lvb.u6, -10637330);
        this.b.put(lvb.W6, -12692893);
        this.b.put(lvb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(lvb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(lvb.h5, -14671840);
                return;
            case 3:
                int i = lvb.a7;
                int i2 = lvb.h5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(lvb.d7, -15264235);
                sparseIntArray.put(lvb.Oe, lvb.p1(0.45f, -1));
                sparseIntArray.put(lvb.i5, 352321535);
                sparseIntArray.put(lvb.zf, i(i2));
                return;
            default:
                return;
        }
    }

    public v73(byte b) {
        this.g = b;
    }
}
