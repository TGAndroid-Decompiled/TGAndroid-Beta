package defpackage;

import android.util.SparseIntArray;
public final class r83 extends s83 {
    public final byte g;

    public r83() {
        this.g = (byte) 0;
        this.b.put(eyb.X5, -14537933);
        this.b.put(eyb.b5, -14537933);
        this.b.put(eyb.U6, -13616313);
        this.b.put(eyb.Y6, -14142917);
        this.b.put(eyb.Z6, -8090220);
        this.b.put(eyb.Li, -14142917);
        this.b.put(eyb.A8, -13616313);
        this.b.put(eyb.B8, -14733761);
        this.b.put(eyb.z8, -1);
        this.b.put(eyb.y8, -1);
        this.b.put(eyb.oj, -231982259);
        this.b.put(eyb.p6, -11683585);
        this.b.put(eyb.o6, -10637330);
        this.b.put(eyb.Q6, -12692893);
        this.b.put(eyb.c7, -15033089);
    }

    @Override
    public final void l() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(eyb.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(eyb.b5, -14671840);
                return;
            case 3:
                int i = eyb.U6;
                int i2 = eyb.b5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(eyb.X6, -15264235);
                sparseIntArray.put(eyb.Ie, eyb.p1(0.45f, -1));
                sparseIntArray.put(eyb.c5, 352321535);
                sparseIntArray.put(eyb.tf, i(i2));
                return;
            default:
                return;
        }
    }

    public r83(byte b) {
        this.g = b;
    }
}
