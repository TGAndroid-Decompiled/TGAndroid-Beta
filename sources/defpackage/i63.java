package defpackage;

import android.util.SparseIntArray;
public final class i63 extends j63 {
    public final byte g;

    public i63() {
        this.g = (byte) 0;
        this.b.put(ave.X5, -14537933);
        this.b.put(ave.b5, -14537933);
        this.b.put(ave.U6, -13616313);
        this.b.put(ave.Y6, -14142917);
        this.b.put(ave.Z6, -8090220);
        this.b.put(ave.Li, -14142917);
        this.b.put(ave.A8, -13616313);
        this.b.put(ave.B8, -14733761);
        this.b.put(ave.z8, -1);
        this.b.put(ave.y8, -1);
        this.b.put(ave.oj, -231982259);
        this.b.put(ave.p6, -11683585);
        this.b.put(ave.o6, -10637330);
        this.b.put(ave.Q6, -12692893);
        this.b.put(ave.c7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(ave.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(ave.b5, -14671840);
                return;
            case 3:
                int i = ave.U6;
                int i2 = ave.b5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(ave.X6, -15264235);
                sparseIntArray.put(ave.Ie, ave.q1(0.45f, -1));
                sparseIntArray.put(ave.c5, 352321535);
                sparseIntArray.put(ave.tf, h(i2));
                return;
            default:
                return;
        }
    }

    public i63(byte b) {
        this.g = b;
    }
}
