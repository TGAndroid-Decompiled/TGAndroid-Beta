package defpackage;

import android.util.SparseIntArray;
public final class r83 extends s83 {
    public final byte g;

    public r83() {
        this.g = (byte) 0;
        this.b.put(cyb.X5, -14537933);
        this.b.put(cyb.b5, -14537933);
        this.b.put(cyb.U6, -13616313);
        this.b.put(cyb.Y6, -14142917);
        this.b.put(cyb.Z6, -8090220);
        this.b.put(cyb.Li, -14142917);
        this.b.put(cyb.A8, -13616313);
        this.b.put(cyb.B8, -14733761);
        this.b.put(cyb.z8, -1);
        this.b.put(cyb.y8, -1);
        this.b.put(cyb.oj, -231982259);
        this.b.put(cyb.p6, -11683585);
        this.b.put(cyb.o6, -10637330);
        this.b.put(cyb.Q6, -12692893);
        this.b.put(cyb.c7, -15033089);
    }

    @Override
    public final void l() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(cyb.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(cyb.b5, -14671840);
                return;
            case 3:
                int i = cyb.U6;
                int i2 = cyb.b5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(cyb.X6, -15264235);
                sparseIntArray.put(cyb.Ie, cyb.p1(0.45f, -1));
                sparseIntArray.put(cyb.c5, 352321535);
                sparseIntArray.put(cyb.tf, i(i2));
                return;
            default:
                return;
        }
    }

    public r83(byte b) {
        this.g = b;
    }
}
