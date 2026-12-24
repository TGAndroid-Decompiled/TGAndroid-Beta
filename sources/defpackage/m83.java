package defpackage;

import android.util.SparseIntArray;
public final class m83 extends n83 {
    public final byte g;

    public m83() {
        this.g = (byte) 0;
        this.b.put(p0c.X5, -14537933);
        this.b.put(p0c.b5, -14537933);
        this.b.put(p0c.U6, -13616313);
        this.b.put(p0c.Y6, -14142917);
        this.b.put(p0c.Z6, -8090220);
        this.b.put(p0c.Li, -14142917);
        this.b.put(p0c.A8, -13616313);
        this.b.put(p0c.B8, -14733761);
        this.b.put(p0c.z8, -1);
        this.b.put(p0c.y8, -1);
        this.b.put(p0c.oj, -231982259);
        this.b.put(p0c.p6, -11683585);
        this.b.put(p0c.o6, -10637330);
        this.b.put(p0c.Q6, -12692893);
        this.b.put(p0c.c7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(p0c.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(p0c.b5, -14671840);
                return;
            case 3:
                int i = p0c.U6;
                int i2 = p0c.b5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(p0c.X6, -15264235);
                sparseIntArray.put(p0c.Ie, p0c.p1(0.45f, -1));
                sparseIntArray.put(p0c.c5, 352321535);
                sparseIntArray.put(p0c.tf, h(i2));
                return;
            default:
                return;
        }
    }

    public m83(byte b) {
        this.g = b;
    }
}
