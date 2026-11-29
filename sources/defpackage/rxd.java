package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class rxd implements Parcelable.Creator {
    public final byte a;

    public rxd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rxd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kxd[i];
            case 1:
                return new dyd[i];
            case 2:
                return new oyd[i];
            case 3:
                return new zyd[i];
            case 4:
                return new ada[i];
            case 5:
                return new lzd[i];
            case 6:
                return new upb[i];
            case 7:
                return new fgc[i];
            case 8:
                return new wzd[i];
            case 9:
                return new dic[i];
            case 10:
                return new j0e[i];
            case 11:
                return new u0e[i];
            case 12:
                return new s1e[i];
            case 13:
                return new z50[i];
            case 14:
                return new bvd[i];
            case 15:
                return new gvd[i];
            case 16:
                return new qf0[i];
            case 17:
                return new s6e[i];
            case 18:
                return new ce1[i];
            case 19:
                return new Status[i];
            case 20:
                return new y1e[i];
            case 21:
                return new l2e[i];
            case 22:
                return new u2e[i];
            case 23:
                return new f3e[i];
            case 24:
                return new o3e[i];
            case 25:
                return new x3e[i];
            case 26:
                return new h4e[i];
            case 27:
                return new q4e[i];
            case 28:
                return new a5e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
