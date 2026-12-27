package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class klf implements Parcelable.Creator {
    public final byte a;

    public klf(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.klf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new y73[i];
            case 1:
                return new pf9[i];
            case 2:
                return new qf9[i];
            case 3:
                return new nlf[i];
            case 4:
                return new tlf[i];
            case 5:
                return new wu9[i];
            case 6:
                return new cmf[i];
            case 7:
                return new imf[i];
            case 8:
                return new byd[i];
            case 9:
                return new dyd[i];
            case 10:
                return new s00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new hc4[i];
            case 13:
                return new ygf[i];
            case 14:
                return new rh0[i];
            case 15:
                return new bhf[i];
            case 16:
                return new fhf[i];
            case 17:
                return new fzf[i];
            case 18:
                return new ig4[i];
            case 19:
                return new da[i];
            case 20:
                return new hge[i];
            case 21:
                return new ige[i];
            case 22:
                return new xhe[i];
            case 23:
                return new yhe[i];
            case 24:
                return new tof[i];
            case 25:
                return new mqf[i];
            case 26:
                return new cf6[i];
            case 27:
                return new qrf[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
