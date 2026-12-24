package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class hie implements Parcelable.Creator {
    public final byte a;

    public hie(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hie.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new aie[i];
            case 1:
                return new tie[i];
            case 2:
                return new eje[i];
            case 3:
                return new pje[i];
            case 4:
                return new dta[i];
            case 5:
                return new bke[i];
            case 6:
                return new e7c[i];
            case 7:
                return new yyc[i];
            case 8:
                return new nke[i];
            case 9:
                return new p1d[i];
            case 10:
                return new ale[i];
            case 11:
                return new lle[i];
            case 12:
                return new jme[i];
            case 13:
                return new t70[i];
            case 14:
                return new tfe[i];
            case 15:
                return new xfe[i];
            case 16:
                return new lh0[i];
            case 17:
                return new ire[i];
            case 18:
                return new gg1[i];
            case 19:
                return new Status[i];
            case 20:
                return new pme[i];
            case 21:
                return new bne[i];
            case 22:
                return new kne[i];
            case 23:
                return new vne[i];
            case 24:
                return new eoe[i];
            case 25:
                return new noe[i];
            case 26:
                return new xoe[i];
            case 27:
                return new gpe[i];
            case 28:
                return new qpe[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
