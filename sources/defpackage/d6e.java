package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class d6e implements Parcelable.Creator {
    public final byte a;

    public d6e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d6e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new oq5[i];
            case 1:
                return new pe0[i];
            case 2:
                return new z0e[i];
            case 3:
                return new b06[i];
            case 4:
                return new nte[i];
            case 5:
                return new uce[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new pq5[i];
            case 8:
                return new e6e[i];
            case 9:
                return new se0[i];
            case 10:
                return new ed1[i];
            case 11:
                return new g6e[i];
            case 12:
                return new j6e[i];
            case 13:
                return new nge[i];
            case 14:
                return new zge[i];
            case 15:
                return new jhe[i];
            case 16:
                return new xhe[i];
            case 17:
                return new jie[i];
            case 18:
                return new hje[i];
            case 19:
                return new ide[i];
            case 20:
                return new jde[i];
            case 21:
                return new gn5[i];
            case 22:
                return new pl6[i];
            case 23:
                return new p74[i];
            case 24:
                return new re0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new gke[i];
            case 27:
                return new ske[i];
            case 28:
                return new kle[i];
            default:
                return new qje[i];
        }
    }
}
