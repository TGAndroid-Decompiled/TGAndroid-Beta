package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class d3h implements Parcelable.Creator {
    public final byte a;

    public d3h(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3h.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w2h[i];
            case 1:
                return new p3h[i];
            case 2:
                return new a4h[i];
            case 3:
                return new l4h[i];
            case 4:
                return new zda[i];
            case 5:
                return new x4h[i];
            case 6:
                return new ste[i];
            case 7:
                return new mkf[i];
            case 8:
                return new j5h[i];
            case 9:
                return new enf[i];
            case 10:
                return new w5h[i];
            case 11:
                return new h6h[i];
            case 12:
                return new e7h[i];
            case 13:
                return new w60[i];
            case 14:
                return new o0h[i];
            case 15:
                return new s0h[i];
            case 16:
                return new jg0[i];
            case 17:
                return new ech[i];
            case 18:
                return new de1[i];
            case 19:
                return new Status[i];
            case 20:
                return new k7h[i];
            case 21:
                return new x7h[i];
            case 22:
                return new g8h[i];
            case 23:
                return new r8h[i];
            case 24:
                return new a9h[i];
            case 25:
                return new j9h[i];
            case 26:
                return new t9h[i];
            case 27:
                return new cah[i];
            case 28:
                return new mah[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
