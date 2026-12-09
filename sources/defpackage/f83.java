package defpackage;

import android.util.SparseIntArray;
public final class f83 extends g83 {
    public final byte g;

    public f83() {
        this.g = (byte) 0;
        this.b.put(nwb.d6, -14537933);
        this.b.put(nwb.h5, -14537933);
        this.b.put(nwb.a7, -13616313);
        this.b.put(nwb.e7, -14142917);
        this.b.put(nwb.f7, -8090220);
        this.b.put(nwb.Ri, -14142917);
        this.b.put(nwb.G8, -13616313);
        this.b.put(nwb.H8, -14733761);
        this.b.put(nwb.F8, -1);
        this.b.put(nwb.E8, -1);
        this.b.put(nwb.uj, -231982259);
        this.b.put(nwb.v6, -11683585);
        this.b.put(nwb.u6, -10637330);
        this.b.put(nwb.W6, -12692893);
        this.b.put(nwb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(nwb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(nwb.h5, -14671840);
                return;
            case 3:
                int i = nwb.a7;
                int i2 = nwb.h5;
                sparseIntArray.put(i, j(i2));
                sparseIntArray.put(nwb.d7, -15264235);
                sparseIntArray.put(nwb.Oe, nwb.r1(0.45f, -1));
                sparseIntArray.put(nwb.i5, 352321535);
                sparseIntArray.put(nwb.zf, j(i2));
                return;
            default:
                return;
        }
    }

    public f83(byte b) {
        this.g = b;
    }
}
