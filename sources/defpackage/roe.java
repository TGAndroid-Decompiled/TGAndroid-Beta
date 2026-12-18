package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class roe implements Parcelable.Creator {
    public final byte a;

    public roe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w06[i];
            case 1:
                return new jg0[i];
            case 2:
                return new nje[i];
            case 3:
                return new ua6[i];
            case 4:
                return new acf[i];
            case 5:
                return new jve[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new x06[i];
            case 8:
                return new soe[i];
            case 9:
                return new mg0[i];
            case 10:
                return new hf1[i];
            case 11:
                return new uoe[i];
            case 12:
                return new xoe[i];
            case 13:
                return new aze[i];
            case 14:
                return new mze[i];
            case 15:
                return new wze[i];
            case 16:
                return new k0f[i];
            case 17:
                return new w0f[i];
            case 18:
                return new u1f[i];
            case 19:
                return new xve[i];
            case 20:
                return new yve[i];
            case 21:
                return new ox5[i];
            case 22:
                return new ax6[i];
            case 23:
                return new kd4[i];
            case 24:
                return new lg0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new t2f[i];
            case 27:
                return new f3f[i];
            case 28:
                return new x3f[i];
            default:
                return new d2f[i];
        }
    }
}
