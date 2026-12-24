package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class d2e implements Parcelable.Creator {
    public final byte a;

    public d2e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d2e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new h83[i];
            case 1:
                return new sf9[i];
            case 2:
                return new tf9[i];
            case 3:
                return new g2e[i];
            case 4:
                return new m2e[i];
            case 5:
                return new bv9[i];
            case 6:
                return new v2e[i];
            case 7:
                return new b3e[i];
            case 8:
                return new yec[i];
            case 9:
                return new afc[i];
            case 10:
                return new u00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new oc4[i];
            case 13:
                return new rxd[i];
            case 14:
                return new uh0[i];
            case 15:
                return new uxd[i];
            case 16:
                return new yxd[i];
            case 17:
                return new zfe[i];
            case 18:
                return new pg4[i];
            case 19:
                return new da[i];
            case 20:
                return new cxc[i];
            case 21:
                return new dxc[i];
            case 22:
                return new ryc[i];
            case 23:
                return new syc[i];
            case 24:
                return new m5e[i];
            case 25:
                return new f7e[i];
            case 26:
                return new kf6[i];
            case 27:
                return new j8e[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
