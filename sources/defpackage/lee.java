package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class lee implements Parcelable.Creator {
    public final byte a;

    public lee(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lee.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new bw5[i];
            case 1:
                return new yf0[i];
            case 2:
                return new h9e[i];
            case 3:
                return new p56[i];
            case 4:
                return new t1f[i];
            case 5:
                return new cle[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new cw5[i];
            case 8:
                return new mee[i];
            case 9:
                return new bg0[i];
            case 10:
                return new qe1[i];
            case 11:
                return new oee[i];
            case 12:
                return new ree[i];
            case 13:
                return new uoe[i];
            case 14:
                return new gpe[i];
            case 15:
                return new qpe[i];
            case 16:
                return new eqe[i];
            case 17:
                return new qqe[i];
            case 18:
                return new ore[i];
            case 19:
                return new qle[i];
            case 20:
                return new rle[i];
            case 21:
                return new ts5[i];
            case 22:
                return new gr6[i];
            case 23:
                return new fa4[i];
            case 24:
                return new ag0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new mse[i];
            case 27:
                return new yse[i];
            case 28:
                return new qte[i];
            default:
                return new xre[i];
        }
    }
}
