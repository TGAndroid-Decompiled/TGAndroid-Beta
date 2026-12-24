package defpackage;

import android.os.Parcelable;
public final class sxd implements Parcelable.Creator {
    public final byte a;

    public sxd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ih0[i];
            case 1:
                return new mo2[i];
            case 2:
                return new vx2[i];
            case 3:
                return new zq6[i];
            case 4:
                return new qi8[i];
            case 5:
                return new p48[i];
            case 6:
                return new nag[i];
            case 7:
                return new iag[i];
            case 8:
                return new ar6[i];
            case 9:
                return new ri8[i];
            case 10:
                return new kyd[i];
            case 11:
                return new lyd[i];
            case 12:
                return new tyd[i];
            case 13:
                return new zj8[i];
            case 14:
                return new wyd[i];
            case 15:
                return new ak8[i];
            case 16:
                return new cd5[i];
            case 17:
                return new o4a[i];
            case 18:
                return new nzd[i];
            case 19:
                return new yzd[i];
            case 20:
                return new g0e[i];
            case 21:
                return new r0e[i];
            case 22:
                return new y2b[i];
            case 23:
                return new nf9[i];
            case 24:
                return new lf9[i];
            case 25:
                return new jnc[i];
            case 26:
                return new k1e[i];
            case 27:
                return new of9[i];
            case 28:
                return new pf9[i];
            default:
                return new qf9[i];
        }
    }
}
