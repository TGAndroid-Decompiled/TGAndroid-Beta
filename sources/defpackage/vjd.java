package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class vjd implements Parcelable.Creator {
    public final byte a;

    public vjd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new l43[i];
            case 1:
                return new u29[i];
            case 2:
                return new v29[i];
            case 3:
                return new yjd[i];
            case 4:
                return new ekd[i];
            case 5:
                return new ki9[i];
            case 6:
                return new nkd[i];
            case 7:
                return new tkd[i];
            case 8:
                return new ezb[i];
            case 9:
                return new gzb[i];
            case 10:
                return new py[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new s64[i];
            case 13:
                return new efd[i];
            case 14:
                return new jf0[i];
            case 15:
                return new hfd[i];
            case 16:
                return new mfd[i];
            case 17:
                return new sxd[i];
            case 18:
                return new ga4[i];
            case 19:
                return new z9[i];
            case 20:
                return new zgc[i];
            case 21:
                return new ahc[i];
            case 22:
                return new cic[i];
            case 23:
                return new dic[i];
            case 24:
                return new gnd[i];
            case 25:
                return new zod[i];
            case 26:
                return new h56[i];
            case 27:
                return new cqd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
