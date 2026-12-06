package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class u2e implements Parcelable.Creator {
    public final byte a;

    public u2e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u2e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new n2e[i];
            case 1:
                return new g3e[i];
            case 2:
                return new r3e[i];
            case 3:
                return new c4e[i];
            case 4:
                return new mha[i];
            case 5:
                return new o4e[i];
            case 6:
                return new lub[i];
            case 7:
                return new alc[i];
            case 8:
                return new a5e[i];
            case 9:
                return new ymc[i];
            case 10:
                return new m5e[i];
            case 11:
                return new x5e[i];
            case 12:
                return new v6e[i];
            case 13:
                return new c60[i];
            case 14:
                return new e0e[i];
            case 15:
                return new j0e[i];
            case 16:
                return new tf0[i];
            case 17:
                return new vbe[i];
            case 18:
                return new he1[i];
            case 19:
                return new Status[i];
            case 20:
                return new b7e[i];
            case 21:
                return new o7e[i];
            case 22:
                return new x7e[i];
            case 23:
                return new i8e[i];
            case 24:
                return new r8e[i];
            case 25:
                return new a9e[i];
            case 26:
                return new k9e[i];
            case 27:
                return new t9e[i];
            case 28:
                return new dae[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
