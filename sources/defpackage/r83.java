package defpackage;

import android.util.SparseIntArray;
public final class r83 extends s83 {
    public final byte g;

    public r83() {
        this.g = (byte) 0;
        this.b.put(vxb.X5, -14537933);
        this.b.put(vxb.b5, -14537933);
        this.b.put(vxb.U6, -13616313);
        this.b.put(vxb.Y6, -14142917);
        this.b.put(vxb.Z6, -8090220);
        this.b.put(vxb.Li, -14142917);
        this.b.put(vxb.A8, -13616313);
        this.b.put(vxb.B8, -14733761);
        this.b.put(vxb.z8, -1);
        this.b.put(vxb.y8, -1);
        this.b.put(vxb.oj, -231982259);
        this.b.put(vxb.p6, -11683585);
        this.b.put(vxb.o6, -10637330);
        this.b.put(vxb.Q6, -12692893);
        this.b.put(vxb.c7, -15033089);
    }

    @Override
    public final void l() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(vxb.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(vxb.b5, -14671840);
                return;
            case 3:
                int i = vxb.U6;
                int i2 = vxb.b5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(vxb.X6, -15264235);
                sparseIntArray.put(vxb.Ie, vxb.p1(0.45f, -1));
                sparseIntArray.put(vxb.c5, 352321535);
                sparseIntArray.put(vxb.tf, i(i2));
                return;
            default:
                return;
        }
    }

    public r83(byte b) {
        this.g = b;
    }
}
