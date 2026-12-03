package defpackage;

import android.os.Parcelable;
public final class dgd implements Parcelable.Creator {
    public final byte a;

    public dgd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dgd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kf0[i];
            case 1:
                return new ll2[i];
            case 2:
                return new ru2[i];
            case 3:
                return new ph6[i];
            case 4:
                return new t68[i];
            case 5:
                return new jt7[i];
            case 6:
                return new itf[i];
            case 7:
                return new dtf[i];
            case 8:
                return new qh6[i];
            case 9:
                return new u68[i];
            case 10:
                return new wgd[i];
            case 11:
                return new xgd[i];
            case 12:
                return new fhd[i];
            case 13:
                return new b88[i];
            case 14:
                return new jhd[i];
            case 15:
                return new c88[i];
            case 16:
                return new q45[i];
            case 17:
                return new ls9[i];
            case 18:
                return new cid[i];
            case 19:
                return new nid[i];
            case 20:
                return new vid[i];
            case 21:
                return new gjd[i];
            case 22:
                return new tpa[i];
            case 23:
                return new f39[i];
            case 24:
                return new d39[i];
            case 25:
                return new j8c[i];
            case 26:
                return new zjd[i];
            case 27:
                return new g39[i];
            case 28:
                return new h39[i];
            default:
                return new i39[i];
        }
    }
}
