package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class dpd implements Parcelable.Creator {
    public final byte a;

    public dpd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a63[i];
            case 1:
                return new f79[i];
            case 2:
                return new g79[i];
            case 3:
                return new gpd[i];
            case 4:
                return new mpd[i];
            case 5:
                return new jm9[i];
            case 6:
                return new vpd[i];
            case 7:
                return new bqd[i];
            case 8:
                return new g4c[i];
            case 9:
                return new i4c[i];
            case 10:
                return new nz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new k84[i];
            case 13:
                return new lkd[i];
            case 14:
                return new ig0[i];
            case 15:
                return new okd[i];
            case 16:
                return new tkd[i];
            case 17:
                return new z2e[i];
            case 18:
                return new xb4[i];
            case 19:
                return new da[i];
            case 20:
                return new zlc[i];
            case 21:
                return new amc[i];
            case 22:
                return new enc[i];
            case 23:
                return new fnc[i];
            case 24:
                return new nsd[i];
            case 25:
                return new gud[i];
            case 26:
                return new u86[i];
            case 27:
                return new jvd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
