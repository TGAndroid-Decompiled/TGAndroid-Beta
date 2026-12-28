package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class urg implements Parcelable.Creator {
    public final byte a;

    public urg(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.urg.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new nrg[i];
            case 1:
                return new gsg[i];
            case 2:
                return new rsg[i];
            case 3:
                return new ctg[i];
            case 4:
                return new nia[i];
            case 5:
                return new otg[i];
            case 6:
                return new uhe[i];
            case 7:
                return new r8f[i];
            case 8:
                return new aug[i];
            case 9:
                return new fbf[i];
            case 10:
                return new nug[i];
            case 11:
                return new yug[i];
            case 12:
                return new wvg[i];
            case 13:
                return new b70[i];
            case 14:
                return new gpg[i];
            case 15:
                return new kpg[i];
            case 16:
                return new pg0[i];
            case 17:
                return new w0h[i];
            case 18:
                return new re1[i];
            case 19:
                return new Status[i];
            case 20:
                return new cwg[i];
            case 21:
                return new pwg[i];
            case 22:
                return new ywg[i];
            case 23:
                return new jxg[i];
            case 24:
                return new sxg[i];
            case 25:
                return new byg[i];
            case 26:
                return new lyg[i];
            case 27:
                return new uyg[i];
            case 28:
                return new ezg[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
