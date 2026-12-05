package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class p2e implements Parcelable.Creator {
    public final byte a;

    public p2e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p2e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new i2e[i];
            case 1:
                return new b3e[i];
            case 2:
                return new m3e[i];
            case 3:
                return new x3e[i];
            case 4:
                return new bha[i];
            case 5:
                return new j4e[i];
            case 6:
                return new eub[i];
            case 7:
                return new tkc[i];
            case 8:
                return new v4e[i];
            case 9:
                return new rmc[i];
            case 10:
                return new h5e[i];
            case 11:
                return new s5e[i];
            case 12:
                return new q6e[i];
            case 13:
                return new x50[i];
            case 14:
                return new a0e[i];
            case 15:
                return new f0e[i];
            case 16:
                return new of0[i];
            case 17:
                return new qbe[i];
            case 18:
                return new ce1[i];
            case 19:
                return new Status[i];
            case 20:
                return new w6e[i];
            case 21:
                return new j7e[i];
            case 22:
                return new s7e[i];
            case 23:
                return new d8e[i];
            case 24:
                return new m8e[i];
            case 25:
                return new v8e[i];
            case 26:
                return new f9e[i];
            case 27:
                return new o9e[i];
            case 28:
                return new y9e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
