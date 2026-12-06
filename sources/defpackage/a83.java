package defpackage;

import android.util.SparseIntArray;
public final class a83 extends b83 {
    public final byte g;

    public a83() {
        this.g = (byte) 0;
        this.b.put(svb.d6, -14537933);
        this.b.put(svb.h5, -14537933);
        this.b.put(svb.a7, -13616313);
        this.b.put(svb.e7, -14142917);
        this.b.put(svb.f7, -8090220);
        this.b.put(svb.Ri, -14142917);
        this.b.put(svb.G8, -13616313);
        this.b.put(svb.H8, -14733761);
        this.b.put(svb.F8, -1);
        this.b.put(svb.E8, -1);
        this.b.put(svb.uj, -231982259);
        this.b.put(svb.v6, -11683585);
        this.b.put(svb.u6, -10637330);
        this.b.put(svb.W6, -12692893);
        this.b.put(svb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(svb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(svb.h5, -14671840);
                return;
            case 3:
                int i = svb.a7;
                int i2 = svb.h5;
                sparseIntArray.put(i, j(i2));
                sparseIntArray.put(svb.d7, -15264235);
                sparseIntArray.put(svb.Oe, svb.r1(0.45f, -1));
                sparseIntArray.put(svb.i5, 352321535);
                sparseIntArray.put(svb.zf, j(i2));
                return;
            default:
                return;
        }
    }

    public a83(byte b) {
        this.g = b;
    }
}
