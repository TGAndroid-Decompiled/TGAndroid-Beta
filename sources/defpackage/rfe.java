package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class rfe implements Parcelable.Creator {
    public final byte a;

    public rfe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kfe[i];
            case 1:
                return new dge[i];
            case 2:
                return new oge[i];
            case 3:
                return new zge[i];
            case 4:
                return new mra[i];
            case 5:
                return new lhe[i];
            case 6:
                return new c5c[i];
            case 7:
                return new mwc[i];
            case 8:
                return new xhe[i];
            case 9:
                return new ezc[i];
            case 10:
                return new kie[i];
            case 11:
                return new vie[i];
            case 12:
                return new tje[i];
            case 13:
                return new t60[i];
            case 14:
                return new cde[i];
            case 15:
                return new gde[i];
            case 16:
                return new kg0[i];
            case 17:
                return new toe[i];
            case 18:
                return new gf1[i];
            case 19:
                return new Status[i];
            case 20:
                return new zje[i];
            case 21:
                return new lke[i];
            case 22:
                return new vke[i];
            case 23:
                return new gle[i];
            case 24:
                return new ple[i];
            case 25:
                return new yle[i];
            case 26:
                return new ime[i];
            case 27:
                return new rme[i];
            case 28:
                return new bne[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
