package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class hee implements Parcelable.Creator {
    public final byte a;

    public hee(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hee.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new yv5[i];
            case 1:
                return new yf0[i];
            case 2:
                return new d9e[i];
            case 3:
                return new m56[i];
            case 4:
                return new p1f[i];
            case 5:
                return new yke[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new zv5[i];
            case 8:
                return new iee[i];
            case 9:
                return new bg0[i];
            case 10:
                return new qe1[i];
            case 11:
                return new kee[i];
            case 12:
                return new nee[i];
            case 13:
                return new qoe[i];
            case 14:
                return new cpe[i];
            case 15:
                return new mpe[i];
            case 16:
                return new aqe[i];
            case 17:
                return new mqe[i];
            case 18:
                return new kre[i];
            case 19:
                return new mle[i];
            case 20:
                return new nle[i];
            case 21:
                return new qs5[i];
            case 22:
                return new dr6[i];
            case 23:
                return new ea4[i];
            case 24:
                return new ag0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new ise[i];
            case 27:
                return new use[i];
            case 28:
                return new mte[i];
            default:
                return new tre[i];
        }
    }
}
