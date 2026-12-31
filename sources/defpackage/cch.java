package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class cch implements Parcelable.Creator {
    public final byte a;

    public cch(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cch.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xs5[i];
            case 1:
                return new ig0[i];
            case 2:
                return new y6h[i];
            case 3:
                return new m26[i];
            case 4:
                return new izh[i];
            case 5:
                return new tih[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new ys5[i];
            case 8:
                return new dch[i];
            case 9:
                return new lg0[i];
            case 10:
                return new ee1[i];
            case 11:
                return new fch[i];
            case 12:
                return new ich[i];
            case 13:
                return new kmh[i];
            case 14:
                return new wmh[i];
            case 15:
                return new gnh[i];
            case 16:
                return new unh[i];
            case 17:
                return new foh[i];
            case 18:
                return new dph[i];
            case 19:
                return new hjh[i];
            case 20:
                return new ijh[i];
            case 21:
                return new sp5[i];
            case 22:
                return new to6[i];
            case 23:
                return new t84[i];
            case 24:
                return new kg0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new bqh[i];
            case 27:
                return new nqh[i];
            case 28:
                return new frh[i];
            default:
                return new mph[i];
        }
    }
}
