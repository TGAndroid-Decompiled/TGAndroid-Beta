package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class n3e implements Parcelable.Creator {
    public final byte a;

    public n3e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n3e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new g3e[i];
            case 1:
                return new z3e[i];
            case 2:
                return new k4e[i];
            case 3:
                return new v4e[i];
            case 4:
                return new hia[i];
            case 5:
                return new h5e[i];
            case 6:
                return new hvb[i];
            case 7:
                return new ulc[i];
            case 8:
                return new t5e[i];
            case 9:
                return new unc[i];
            case 10:
                return new f6e[i];
            case 11:
                return new q6e[i];
            case 12:
                return new o7e[i];
            case 13:
                return new h60[i];
            case 14:
                return new x0e[i];
            case 15:
                return new c1e[i];
            case 16:
                return new yf0[i];
            case 17:
                return new oce[i];
            case 18:
                return new me1[i];
            case 19:
                return new Status[i];
            case 20:
                return new u7e[i];
            case 21:
                return new h8e[i];
            case 22:
                return new q8e[i];
            case 23:
                return new b9e[i];
            case 24:
                return new k9e[i];
            case 25:
                return new t9e[i];
            case 26:
                return new dae[i];
            case 27:
                return new mae[i];
            case 28:
                return new wae[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
