package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class jee implements Parcelable.Creator {
    public final byte a;

    public jee(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jee.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zv5[i];
            case 1:
                return new yf0[i];
            case 2:
                return new f9e[i];
            case 3:
                return new n56[i];
            case 4:
                return new r1f[i];
            case 5:
                return new ale[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new aw5[i];
            case 8:
                return new kee[i];
            case 9:
                return new bg0[i];
            case 10:
                return new qe1[i];
            case 11:
                return new mee[i];
            case 12:
                return new pee[i];
            case 13:
                return new soe[i];
            case 14:
                return new epe[i];
            case 15:
                return new ope[i];
            case 16:
                return new cqe[i];
            case 17:
                return new oqe[i];
            case 18:
                return new mre[i];
            case 19:
                return new ole[i];
            case 20:
                return new ple[i];
            case 21:
                return new rs5[i];
            case 22:
                return new er6[i];
            case 23:
                return new fa4[i];
            case 24:
                return new ag0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new kse[i];
            case 27:
                return new wse[i];
            case 28:
                return new ote[i];
            default:
                return new vre[i];
        }
    }
}
