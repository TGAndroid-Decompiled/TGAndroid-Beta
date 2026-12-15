package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class i5e implements Parcelable.Creator {
    public final byte a;

    public i5e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new b5e[i];
            case 1:
                return new u5e[i];
            case 2:
                return new f6e[i];
            case 3:
                return new q6e[i];
            case 4:
                return new nja[i];
            case 5:
                return new c7e[i];
            case 6:
                return new xwb[i];
            case 7:
                return new lnc[i];
            case 8:
                return new o7e[i];
            case 9:
                return new kpc[i];
            case 10:
                return new a8e[i];
            case 11:
                return new l8e[i];
            case 12:
                return new j9e[i];
            case 13:
                return new i60[i];
            case 14:
                return new t2e[i];
            case 15:
                return new x2e[i];
            case 16:
                return new zf0[i];
            case 17:
                return new jee[i];
            case 18:
                return new pe1[i];
            case 19:
                return new Status[i];
            case 20:
                return new p9e[i];
            case 21:
                return new cae[i];
            case 22:
                return new lae[i];
            case 23:
                return new wae[i];
            case 24:
                return new fbe[i];
            case 25:
                return new obe[i];
            case 26:
                return new ybe[i];
            case 27:
                return new hce[i];
            case 28:
                return new rce[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
