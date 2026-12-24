package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class uhe implements Parcelable.Creator {
    public final byte a;

    public uhe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lw5[i];
            case 1:
                return new yf0[i];
            case 2:
                return new pce[i];
            case 3:
                return new b66[i];
            case 4:
                return new b5f[i];
            case 5:
                return new loe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new mw5[i];
            case 8:
                return new vhe[i];
            case 9:
                return new bg0[i];
            case 10:
                return new me1[i];
            case 11:
                return new xhe[i];
            case 12:
                return new aie[i];
            case 13:
                return new cse[i];
            case 14:
                return new ose[i];
            case 15:
                return new yse[i];
            case 16:
                return new mte[i];
            case 17:
                return new yte[i];
            case 18:
                return new wue[i];
            case 19:
                return new zoe[i];
            case 20:
                return new ape[i];
            case 21:
                return new et5[i];
            case 22:
                return new is6[i];
            case 23:
                return new ca4[i];
            case 24:
                return new ag0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new uve[i];
            case 27:
                return new gwe[i];
            case 28:
                return new ywe[i];
            default:
                return new fve[i];
        }
    }
}
