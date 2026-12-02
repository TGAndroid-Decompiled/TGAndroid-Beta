package defpackage;

import android.util.SparseIntArray;
public final class v73 extends w73 {
    public final byte g;

    public v73() {
        this.g = (byte) 0;
        this.b.put(xtb.d6, -14537933);
        this.b.put(xtb.h5, -14537933);
        this.b.put(xtb.a7, -13616313);
        this.b.put(xtb.e7, -14142917);
        this.b.put(xtb.f7, -8090220);
        this.b.put(xtb.Ti, -14142917);
        this.b.put(xtb.G8, -13616313);
        this.b.put(xtb.H8, -14733761);
        this.b.put(xtb.F8, -1);
        this.b.put(xtb.E8, -1);
        this.b.put(xtb.wj, -231982259);
        this.b.put(xtb.v6, -11683585);
        this.b.put(xtb.u6, -10637330);
        this.b.put(xtb.W6, -12692893);
        this.b.put(xtb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(xtb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(xtb.h5, -14671840);
                return;
            case 3:
                int i = xtb.a7;
                int i2 = xtb.h5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(xtb.d7, -15264235);
                sparseIntArray.put(xtb.Oe, xtb.p1(0.45f, -1));
                sparseIntArray.put(xtb.i5, 352321535);
                sparseIntArray.put(xtb.zf, i(i2));
                return;
            default:
                return;
        }
    }

    public v73(byte b) {
        this.g = b;
    }
}
