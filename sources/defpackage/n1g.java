package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class n1g implements Parcelable.Creator {
    public final byte a;

    public n1g(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1g.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new g1g[i];
            case 1:
                return new z1g[i];
            case 2:
                return new k2g[i];
            case 3:
                return new v2g[i];
            case 4:
                return new vsa[i];
            case 5:
                return new h3g[i];
            case 6:
                return new iqd[i];
            case 7:
                return new eie[i];
            case 8:
                return new t3g[i];
            case 9:
                return new uke[i];
            case 10:
                return new g4g[i];
            case 11:
                return new r4g[i];
            case 12:
                return new p5g[i];
            case 13:
                return new r70[i];
            case 14:
                return new zyf[i];
            case 15:
                return new dzf[i];
            case 16:
                return new ih0[i];
            case 17:
                return new oag[i];
            case 18:
                return new ag1[i];
            case 19:
                return new Status[i];
            case 20:
                return new v5g[i];
            case 21:
                return new h6g[i];
            case 22:
                return new q6g[i];
            case 23:
                return new b7g[i];
            case 24:
                return new k7g[i];
            case 25:
                return new t7g[i];
            case 26:
                return new d8g[i];
            case 27:
                return new m8g[i];
            case 28:
                return new w8g[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
