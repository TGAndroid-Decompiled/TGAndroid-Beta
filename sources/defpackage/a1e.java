package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class a1e implements Parcelable.Creator {
    public final byte a;

    public a1e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new t0e[i];
            case 1:
                return new m1e[i];
            case 2:
                return new x1e[i];
            case 3:
                return new i2e[i];
            case 4:
                return new ufa[i];
            case 5:
                return new u2e[i];
            case 6:
                return new rsb[i];
            case 7:
                return new ejc[i];
            case 8:
                return new g3e[i];
            case 9:
                return new dlc[i];
            case 10:
                return new s3e[i];
            case 11:
                return new d4e[i];
            case 12:
                return new b5e[i];
            case 13:
                return new w50[i];
            case 14:
                return new lyd[i];
            case 15:
                return new qyd[i];
            case 16:
                return new nf0[i];
            case 17:
                return new bae[i];
            case 18:
                return new be1[i];
            case 19:
                return new Status[i];
            case 20:
                return new h5e[i];
            case 21:
                return new u5e[i];
            case 22:
                return new d6e[i];
            case 23:
                return new o6e[i];
            case 24:
                return new x6e[i];
            case 25:
                return new g7e[i];
            case 26:
                return new q7e[i];
            case 27:
                return new z7e[i];
            case 28:
                return new j8e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
