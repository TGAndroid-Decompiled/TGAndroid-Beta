package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class mce implements Parcelable.Creator {
    public final byte a;

    public mce(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mce.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new cv5[i];
            case 1:
                return new xf0[i];
            case 2:
                return new i7e[i];
            case 3:
                return new r46[i];
            case 4:
                return new vze[i];
            case 5:
                return new dje[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new dv5[i];
            case 8:
                return new nce[i];
            case 9:
                return new ag0[i];
            case 10:
                return new ne1[i];
            case 11:
                return new pce[i];
            case 12:
                return new sce[i];
            case 13:
                return new vme[i];
            case 14:
                return new hne[i];
            case 15:
                return new rne[i];
            case 16:
                return new foe[i];
            case 17:
                return new roe[i];
            case 18:
                return new ppe[i];
            case 19:
                return new rje[i];
            case 20:
                return new sje[i];
            case 21:
                return new ur5[i];
            case 22:
                return new iq6[i];
            case 23:
                return new p94[i];
            case 24:
                return new zf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new nqe[i];
            case 27:
                return new zqe[i];
            case 28:
                return new rre[i];
            default:
                return new ype[i];
        }
    }
}
