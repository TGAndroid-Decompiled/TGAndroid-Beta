package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class exd implements Parcelable.Creator {
    public final byte a;

    public exd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.exd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xwd[i];
            case 1:
                return new qxd[i];
            case 2:
                return new byd[i];
            case 3:
                return new myd[i];
            case 4:
                return new uca[i];
            case 5:
                return new yyd[i];
            case 6:
                return new jpb[i];
            case 7:
                return new ufc[i];
            case 8:
                return new jzd[i];
            case 9:
                return new shc[i];
            case 10:
                return new wzd[i];
            case 11:
                return new h0e[i];
            case 12:
                return new f1e[i];
            case 13:
                return new z40[i];
            case 14:
                return new pud[i];
            case 15:
                return new tud[i];
            case 16:
                return new qe0[i];
            case 17:
                return new f6e[i];
            case 18:
                return new dd1[i];
            case 19:
                return new Status[i];
            case 20:
                return new l1e[i];
            case 21:
                return new y1e[i];
            case 22:
                return new h2e[i];
            case 23:
                return new s2e[i];
            case 24:
                return new b3e[i];
            case 25:
                return new k3e[i];
            case 26:
                return new u3e[i];
            case 27:
                return new d4e[i];
            case 28:
                return new n4e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
