package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class k5e implements Parcelable.Creator {
    public final byte a;

    public k5e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k5e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new d5e[i];
            case 1:
                return new w5e[i];
            case 2:
                return new h6e[i];
            case 3:
                return new s6e[i];
            case 4:
                return new oja[i];
            case 5:
                return new e7e[i];
            case 6:
                return new zwb[i];
            case 7:
                return new nnc[i];
            case 8:
                return new q7e[i];
            case 9:
                return new mpc[i];
            case 10:
                return new c8e[i];
            case 11:
                return new n8e[i];
            case 12:
                return new l9e[i];
            case 13:
                return new i60[i];
            case 14:
                return new v2e[i];
            case 15:
                return new z2e[i];
            case 16:
                return new zf0[i];
            case 17:
                return new lee[i];
            case 18:
                return new pe1[i];
            case 19:
                return new Status[i];
            case 20:
                return new r9e[i];
            case 21:
                return new eae[i];
            case 22:
                return new nae[i];
            case 23:
                return new yae[i];
            case 24:
                return new hbe[i];
            case 25:
                return new qbe[i];
            case 26:
                return new ace[i];
            case 27:
                return new jce[i];
            case 28:
                return new tce[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
