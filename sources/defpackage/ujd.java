package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class ujd implements Parcelable.Creator {
    public final byte a;

    public ujd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new l43[i];
            case 1:
                return new t29[i];
            case 2:
                return new u29[i];
            case 3:
                return new xjd[i];
            case 4:
                return new dkd[i];
            case 5:
                return new ki9[i];
            case 6:
                return new mkd[i];
            case 7:
                return new skd[i];
            case 8:
                return new czb[i];
            case 9:
                return new ezb[i];
            case 10:
                return new py[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new t64[i];
            case 13:
                return new dfd[i];
            case 14:
                return new jf0[i];
            case 15:
                return new gfd[i];
            case 16:
                return new lfd[i];
            case 17:
                return new rxd[i];
            case 18:
                return new ha4[i];
            case 19:
                return new z9[i];
            case 20:
                return new wgc[i];
            case 21:
                return new xgc[i];
            case 22:
                return new zhc[i];
            case 23:
                return new aic[i];
            case 24:
                return new fnd[i];
            case 25:
                return new yod[i];
            case 26:
                return new i56[i];
            case 27:
                return new bqd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
