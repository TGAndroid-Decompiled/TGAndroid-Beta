package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class obe implements Parcelable.Creator {
    public final byte a;

    public obe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new rt5[i];
            case 1:
                return new nf0[i];
            case 2:
                return new k6e[i];
            case 3:
                return new g36[i];
            case 4:
                return new xye[i];
            case 5:
                return new fie[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new st5[i];
            case 8:
                return new pbe[i];
            case 9:
                return new qf0[i];
            case 10:
                return new de1[i];
            case 11:
                return new rbe[i];
            case 12:
                return new ube[i];
            case 13:
                return new wle[i];
            case 14:
                return new ime[i];
            case 15:
                return new sme[i];
            case 16:
                return new gne[i];
            case 17:
                return new sne[i];
            case 18:
                return new qoe[i];
            case 19:
                return new tie[i];
            case 20:
                return new uie[i];
            case 21:
                return new jq5[i];
            case 22:
                return new vo6[i];
            case 23:
                return new h94[i];
            case 24:
                return new pf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new ppe[i];
            case 27:
                return new bqe[i];
            case 28:
                return new tqe[i];
            default:
                return new zoe[i];
        }
    }
}
