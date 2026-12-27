package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class mag implements Parcelable.Creator {
    public final byte a;

    public mag(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mag.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v16[i];
            case 1:
                return new hh0[i];
            case 2:
                return new j5g[i];
            case 3:
                return new ub6[i];
            case 4:
                return new txg[i];
            case 5:
                return new dhg[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new w16[i];
            case 8:
                return new nag[i];
            case 9:
                return new kh0[i];
            case 10:
                return new bg1[i];
            case 11:
                return new pag[i];
            case 12:
                return new sag[i];
            case 13:
                return new ukg[i];
            case 14:
                return new glg[i];
            case 15:
                return new qlg[i];
            case 16:
                return new emg[i];
            case 17:
                return new qmg[i];
            case 18:
                return new ong[i];
            case 19:
                return new rhg[i];
            case 20:
                return new shg[i];
            case 21:
                return new my5[i];
            case 22:
                return new dy6[i];
            case 23:
                return new ie4[i];
            case 24:
                return new jh0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new mog[i];
            case 27:
                return new yog[i];
            case 28:
                return new qpg[i];
            default:
                return new xng[i];
        }
    }
}
