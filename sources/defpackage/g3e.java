package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class g3e implements Parcelable.Creator {
    public final byte a;

    public g3e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g3e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z2e[i];
            case 1:
                return new s3e[i];
            case 2:
                return new d4e[i];
            case 3:
                return new o4e[i];
            case 4:
                return new zha[i];
            case 5:
                return new a5e[i];
            case 6:
                return new dvb[i];
            case 7:
                return new llc[i];
            case 8:
                return new m5e[i];
            case 9:
                return new knc[i];
            case 10:
                return new y5e[i];
            case 11:
                return new j6e[i];
            case 12:
                return new h7e[i];
            case 13:
                return new h60[i];
            case 14:
                return new q0e[i];
            case 15:
                return new v0e[i];
            case 16:
                return new yf0[i];
            case 17:
                return new hce[i];
            case 18:
                return new le1[i];
            case 19:
                return new Status[i];
            case 20:
                return new n7e[i];
            case 21:
                return new a8e[i];
            case 22:
                return new j8e[i];
            case 23:
                return new u8e[i];
            case 24:
                return new d9e[i];
            case 25:
                return new m9e[i];
            case 26:
                return new w9e[i];
            case 27:
                return new fae[i];
            case 28:
                return new pae[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
