package defpackage;

import android.util.SparseIntArray;
public final class bb3 extends cb3 {
    public final byte g;

    public bb3() {
        this.g = (byte) 0;
        this.b.put(l8c.X5, -14537933);
        this.b.put(l8c.b5, -14537933);
        this.b.put(l8c.U6, -13616313);
        this.b.put(l8c.Y6, -14142917);
        this.b.put(l8c.Z6, -8090220);
        this.b.put(l8c.Li, -14142917);
        this.b.put(l8c.A8, -13616313);
        this.b.put(l8c.B8, -14733761);
        this.b.put(l8c.z8, -1);
        this.b.put(l8c.y8, -1);
        this.b.put(l8c.oj, -231982259);
        this.b.put(l8c.p6, -11683585);
        this.b.put(l8c.o6, -10637330);
        this.b.put(l8c.Q6, -12692893);
        this.b.put(l8c.c7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(l8c.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(l8c.b5, -14671840);
                return;
            case 3:
                int i = l8c.U6;
                int i2 = l8c.b5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(l8c.X6, -15264235);
                sparseIntArray.put(l8c.Ie, l8c.q1(0.45f, -1));
                sparseIntArray.put(l8c.c5, 352321535);
                sparseIntArray.put(l8c.tf, h(i2));
                return;
            default:
                return;
        }
    }

    public bb3(byte b) {
        this.g = b;
    }
}
