package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class fce implements Parcelable.Creator {
    public final byte a;

    public fce(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fce.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new bv5[i];
            case 1:
                return new xf0[i];
            case 2:
                return new b7e[i];
            case 3:
                return new o46[i];
            case 4:
                return new mze[i];
            case 5:
                return new wie[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new cv5[i];
            case 8:
                return new gce[i];
            case 9:
                return new ag0[i];
            case 10:
                return new me1[i];
            case 11:
                return new ice[i];
            case 12:
                return new lce[i];
            case 13:
                return new nme[i];
            case 14:
                return new zme[i];
            case 15:
                return new jne[i];
            case 16:
                return new xne[i];
            case 17:
                return new joe[i];
            case 18:
                return new hpe[i];
            case 19:
                return new kje[i];
            case 20:
                return new lje[i];
            case 21:
                return new tr5[i];
            case 22:
                return new hq6[i];
            case 23:
                return new o94[i];
            case 24:
                return new zf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new fqe[i];
            case 27:
                return new rqe[i];
            case 28:
                return new jre[i];
            default:
                return new qpe[i];
        }
    }
}
