package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class pzd implements Parcelable.Creator {
    public final byte a;

    public pzd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pzd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new d73[i];
            case 1:
                return new ae9[i];
            case 2:
                return new be9[i];
            case 3:
                return new szd[i];
            case 4:
                return new yzd[i];
            case 5:
                return new kt9[i];
            case 6:
                return new h0e[i];
            case 7:
                return new n0e[i];
            case 8:
                return new scc[i];
            case 9:
                return new ucc[i];
            case 10:
                return new sz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new ib4[i];
            case 13:
                return new dvd[i];
            case 14:
                return new tg0[i];
            case 15:
                return new gvd[i];
            case 16:
                return new kvd[i];
            case 17:
                return new ide[i];
            case 18:
                return new lf4[i];
            case 19:
                return new da[i];
            case 20:
                return new uuc[i];
            case 21:
                return new vuc[i];
            case 22:
                return new fwc[i];
            case 23:
                return new gwc[i];
            case 24:
                return new x2e[i];
            case 25:
                return new q4e[i];
            case 26:
                return new be6[i];
            case 27:
                return new u5e[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
