package defpackage;

import android.util.SparseIntArray;
public final class v73 extends w73 {
    public final byte g;

    public v73() {
        this.g = (byte) 0;
        this.b.put(wtb.d6, -14537933);
        this.b.put(wtb.h5, -14537933);
        this.b.put(wtb.a7, -13616313);
        this.b.put(wtb.e7, -14142917);
        this.b.put(wtb.f7, -8090220);
        this.b.put(wtb.Ti, -14142917);
        this.b.put(wtb.G8, -13616313);
        this.b.put(wtb.H8, -14733761);
        this.b.put(wtb.F8, -1);
        this.b.put(wtb.E8, -1);
        this.b.put(wtb.wj, -231982259);
        this.b.put(wtb.v6, -11683585);
        this.b.put(wtb.u6, -10637330);
        this.b.put(wtb.W6, -12692893);
        this.b.put(wtb.i7, -15033089);
    }

    @Override
    public final void a() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(wtb.d7, 352321535);
                return;
            case 2:
                sparseIntArray.append(wtb.h5, -14671840);
                return;
            case 3:
                int i = wtb.a7;
                int i2 = wtb.h5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(wtb.d7, -15264235);
                sparseIntArray.put(wtb.Oe, wtb.p1(0.45f, -1));
                sparseIntArray.put(wtb.i5, 352321535);
                sparseIntArray.put(wtb.zf, i(i2));
                return;
            default:
                return;
        }
    }

    public v73(byte b) {
        this.g = b;
    }
}
