package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class tbe implements Parcelable.Creator {
    public final byte a;

    public tbe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tbe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new yt5[i];
            case 1:
                return new sf0[i];
            case 2:
                return new p6e[i];
            case 3:
                return new l36[i];
            case 4:
                return new bze[i];
            case 5:
                return new kie[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new zt5[i];
            case 8:
                return new ube[i];
            case 9:
                return new vf0[i];
            case 10:
                return new ie1[i];
            case 11:
                return new wbe[i];
            case 12:
                return new zbe[i];
            case 13:
                return new cme[i];
            case 14:
                return new ome[i];
            case 15:
                return new yme[i];
            case 16:
                return new mne[i];
            case 17:
                return new yne[i];
            case 18:
                return new woe[i];
            case 19:
                return new yie[i];
            case 20:
                return new zie[i];
            case 21:
                return new qq5[i];
            case 22:
                return new bp6[i];
            case 23:
                return new l94[i];
            case 24:
                return new uf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new upe[i];
            case 27:
                return new gqe[i];
            case 28:
                return new yqe[i];
            default:
                return new fpe[i];
        }
    }
}
