package defpackage;

import android.os.Parcelable;
public final class evd implements Parcelable.Creator {
    public final byte a;

    public evd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.evd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new hg0[i];
            case 1:
                return new jn2[i];
            case 2:
                return new sw2[i];
            case 3:
                return new qp6[i];
            case 4:
                return new eh8[i];
            case 5:
                return new b38[i];
            case 6:
                return new b8g[i];
            case 7:
                return new w7g[i];
            case 8:
                return new rp6[i];
            case 9:
                return new fh8[i];
            case 10:
                return new wvd[i];
            case 11:
                return new xvd[i];
            case 12:
                return new fwd[i];
            case 13:
                return new mi8[i];
            case 14:
                return new iwd[i];
            case 15:
                return new ni8[i];
            case 16:
                return new tb5[i];
            case 17:
                return new z2a[i];
            case 18:
                return new zwd[i];
            case 19:
                return new kxd[i];
            case 20:
                return new sxd[i];
            case 21:
                return new dyd[i];
            case 22:
                return new k1b[i];
            case 23:
                return new vd9[i];
            case 24:
                return new td9[i];
            case 25:
                return new flc[i];
            case 26:
                return new wyd[i];
            case 27:
                return new wd9[i];
            case 28:
                return new xd9[i];
            default:
                return new yd9[i];
        }
    }
}
