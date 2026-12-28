package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class u0h implements Parcelable.Creator {
    public final byte a;

    public u0h(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0h.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new fw5[i];
            case 1:
                return new og0[i];
            case 2:
                return new qvg[i];
            case 3:
                return new w56[i];
            case 4:
                return new aoh[i];
            case 5:
                return new l7h[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new gw5[i];
            case 8:
                return new v0h[i];
            case 9:
                return new rg0[i];
            case 10:
                return new se1[i];
            case 11:
                return new x0h[i];
            case 12:
                return new a1h[i];
            case 13:
                return new cbh[i];
            case 14:
                return new obh[i];
            case 15:
                return new xbh[i];
            case 16:
                return new lch[i];
            case 17:
                return new xch[i];
            case 18:
                return new vdh[i];
            case 19:
                return new z7h[i];
            case 20:
                return new a8h[i];
            case 21:
                return new xs5[i];
            case 22:
                return new fr6[i];
            case 23:
                return new ta4[i];
            case 24:
                return new qg0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new teh[i];
            case 27:
                return new ffh[i];
            case 28:
                return new xfh[i];
            default:
                return new eeh[i];
        }
    }
}
