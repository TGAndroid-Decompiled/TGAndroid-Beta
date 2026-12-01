package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class a9e implements Parcelable.Creator {
    public final byte a;

    public a9e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a9e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new os5[i];
            case 1:
                return new ze0[i];
            case 2:
                return new w3e[i];
            case 3:
                return new b26[i];
            case 4:
                return new jwe[i];
            case 5:
                return new rfe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new ps5[i];
            case 8:
                return new b9e[i];
            case 9:
                return new cf0[i];
            case 10:
                return new qd1[i];
            case 11:
                return new d9e[i];
            case 12:
                return new g9e[i];
            case 13:
                return new jje[i];
            case 14:
                return new vje[i];
            case 15:
                return new fke[i];
            case 16:
                return new tke[i];
            case 17:
                return new fle[i];
            case 18:
                return new dme[i];
            case 19:
                return new fge[i];
            case 20:
                return new gge[i];
            case 21:
                return new gp5[i];
            case 22:
                return new qn6[i];
            case 23:
                return new m84[i];
            case 24:
                return new bf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new bne[i];
            case 27:
                return new nne[i];
            case 28:
                return new foe[i];
            default:
                return new mme[i];
        }
    }
}
