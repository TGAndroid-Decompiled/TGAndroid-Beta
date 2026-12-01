package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class rjd implements Parcelable.Creator {
    public final byte a;

    public rjd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rjd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new l43[i];
            case 1:
                return new q29[i];
            case 2:
                return new r29[i];
            case 3:
                return new ujd[i];
            case 4:
                return new akd[i];
            case 5:
                return new hi9[i];
            case 6:
                return new jkd[i];
            case 7:
                return new pkd[i];
            case 8:
                return new zyb[i];
            case 9:
                return new bzb[i];
            case 10:
                return new py[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new s64[i];
            case 13:
                return new afd[i];
            case 14:
                return new jf0[i];
            case 15:
                return new dfd[i];
            case 16:
                return new ifd[i];
            case 17:
                return new oxd[i];
            case 18:
                return new ga4[i];
            case 19:
                return new z9[i];
            case 20:
                return new tgc[i];
            case 21:
                return new ugc[i];
            case 22:
                return new whc[i];
            case 23:
                return new xhc[i];
            case 24:
                return new cnd[i];
            case 25:
                return new vod[i];
            case 26:
                return new h56[i];
            case 27:
                return new ypd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
