package defpackage;

import android.util.SparseIntArray;
public final class r83 extends s83 {
    public final byte g;

    public r83() {
        this.g = (byte) 0;
        this.b.put(gyb.X5, -14537933);
        this.b.put(gyb.b5, -14537933);
        this.b.put(gyb.U6, -13616313);
        this.b.put(gyb.Y6, -14142917);
        this.b.put(gyb.Z6, -8090220);
        this.b.put(gyb.Li, -14142917);
        this.b.put(gyb.A8, -13616313);
        this.b.put(gyb.B8, -14733761);
        this.b.put(gyb.z8, -1);
        this.b.put(gyb.y8, -1);
        this.b.put(gyb.oj, -231982259);
        this.b.put(gyb.p6, -11683585);
        this.b.put(gyb.o6, -10637330);
        this.b.put(gyb.Q6, -12692893);
        this.b.put(gyb.c7, -15033089);
    }

    @Override
    public final void l() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(gyb.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(gyb.b5, -14671840);
                return;
            case 3:
                int i = gyb.U6;
                int i2 = gyb.b5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(gyb.X6, -15264235);
                sparseIntArray.put(gyb.Ie, gyb.p1(0.45f, -1));
                sparseIntArray.put(gyb.c5, 352321535);
                sparseIntArray.put(gyb.tf, i(i2));
                return;
            default:
                return;
        }
    }

    public r83(byte b) {
        this.g = b;
    }
}
