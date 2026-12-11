package defpackage;

import android.util.SparseIntArray;
public final class d83 extends e83 {
    public final byte g;

    public d83() {
        this.g = (byte) 0;
        this.b.put(jwb.d6, -14537933);
        this.b.put(jwb.h5, -14537933);
        this.b.put(jwb.a7, -13616313);
        this.b.put(jwb.e7, -14142917);
        this.b.put(jwb.f7, -8090220);
        this.b.put(jwb.Ri, -14142917);
        this.b.put(jwb.G8, -13616313);
        this.b.put(jwb.H8, -14733761);
        this.b.put(jwb.F8, -1);
        this.b.put(jwb.E8, -1);
        this.b.put(jwb.uj, -231982259);
        this.b.put(jwb.v6, -11683585);
        this.b.put(jwb.u6, -10637330);
        this.b.put(jwb.W6, -12692893);
        this.b.put(jwb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(jwb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(jwb.h5, -14671840);
                return;
            case 3:
                int i = jwb.a7;
                int i2 = jwb.h5;
                sparseIntArray.put(i, j(i2));
                sparseIntArray.put(jwb.d7, -15264235);
                sparseIntArray.put(jwb.Oe, jwb.r1(0.45f, -1));
                sparseIntArray.put(jwb.i5, 352321535);
                sparseIntArray.put(jwb.zf, j(i2));
                return;
            default:
                return;
        }
    }

    public d83(byte b) {
        this.g = b;
    }
}
