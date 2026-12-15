package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class m5e implements Parcelable.Creator {
    public final byte a;

    public m5e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new f5e[i];
            case 1:
                return new y5e[i];
            case 2:
                return new j6e[i];
            case 3:
                return new u6e[i];
            case 4:
                return new qja[i];
            case 5:
                return new g7e[i];
            case 6:
                return new bxb[i];
            case 7:
                return new qnc[i];
            case 8:
                return new s7e[i];
            case 9:
                return new opc[i];
            case 10:
                return new e8e[i];
            case 11:
                return new p8e[i];
            case 12:
                return new n9e[i];
            case 13:
                return new i60[i];
            case 14:
                return new x2e[i];
            case 15:
                return new b3e[i];
            case 16:
                return new zf0[i];
            case 17:
                return new nee[i];
            case 18:
                return new pe1[i];
            case 19:
                return new Status[i];
            case 20:
                return new t9e[i];
            case 21:
                return new gae[i];
            case 22:
                return new pae[i];
            case 23:
                return new abe[i];
            case 24:
                return new jbe[i];
            case 25:
                return new sbe[i];
            case 26:
                return new cce[i];
            case 27:
                return new lce[i];
            case 28:
                return new vce[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
