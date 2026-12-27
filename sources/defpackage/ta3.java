package defpackage;

import android.util.SparseIntArray;
public final class ta3 extends ua3 {
    public final byte g;

    public ta3() {
        this.g = (byte) 0;
        this.b.put(ord.X5, -14537933);
        this.b.put(ord.b5, -14537933);
        this.b.put(ord.U6, -13616313);
        this.b.put(ord.Y6, -14142917);
        this.b.put(ord.Z6, -8090220);
        this.b.put(ord.Li, -14142917);
        this.b.put(ord.A8, -13616313);
        this.b.put(ord.B8, -14733761);
        this.b.put(ord.z8, -1);
        this.b.put(ord.y8, -1);
        this.b.put(ord.oj, -231982259);
        this.b.put(ord.p6, -11683585);
        this.b.put(ord.o6, -10637330);
        this.b.put(ord.Q6, -12692893);
        this.b.put(ord.c7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(ord.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(ord.b5, -14671840);
                return;
            case 3:
                int i = ord.U6;
                int i2 = ord.b5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(ord.X6, -15264235);
                sparseIntArray.put(ord.Ie, ord.q1(0.45f, -1));
                sparseIntArray.put(ord.c5, 352321535);
                sparseIntArray.put(ord.tf, h(i2));
                return;
            default:
                return;
        }
    }

    public ta3(byte b) {
        this.g = b;
    }
}
