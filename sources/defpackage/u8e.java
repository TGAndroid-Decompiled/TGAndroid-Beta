package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class u8e implements Parcelable.Creator {
    public final byte a;

    public u8e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new n8e[i];
            case 1:
                return new g9e[i];
            case 2:
                return new r9e[i];
            case 3:
                return new cae[i];
            case 4:
                return new nla[i];
            case 5:
                return new oae[i];
            case 6:
                return new izb[i];
            case 7:
                return new qqc[i];
            case 8:
                return new abe[i];
            case 9:
                return new tsc[i];
            case 10:
                return new mbe[i];
            case 11:
                return new xbe[i];
            case 12:
                return new vce[i];
            case 13:
                return new i60[i];
            case 14:
                return new g6e[i];
            case 15:
                return new k6e[i];
            case 16:
                return new zf0[i];
            case 17:
                return new whe[i];
            case 18:
                return new le1[i];
            case 19:
                return new Status[i];
            case 20:
                return new bde[i];
            case 21:
                return new ode[i];
            case 22:
                return new xde[i];
            case 23:
                return new iee[i];
            case 24:
                return new ree[i];
            case 25:
                return new afe[i];
            case 26:
                return new kfe[i];
            case 27:
                return new tfe[i];
            case 28:
                return new ege[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
