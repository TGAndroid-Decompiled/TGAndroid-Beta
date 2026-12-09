package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class ind implements Parcelable.Creator {
    public final byte a;

    public ind(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ind.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new o53[i];
            case 1:
                return new l69[i];
            case 2:
                return new m69[i];
            case 3:
                return new lnd[i];
            case 4:
                return new rnd[i];
            case 5:
                return new ll9[i];
            case 6:
                return new aod[i];
            case 7:
                return new god[i];
            case 8:
                return new n2c[i];
            case 9:
                return new p2c[i];
            case 10:
                return new oz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new v74[i];
            case 13:
                return new qid[i];
            case 14:
                return new hg0[i];
            case 15:
                return new tid[i];
            case 16:
                return new yid[i];
            case 17:
                return new e1e[i];
            case 18:
                return new ib4[i];
            case 19:
                return new ca[i];
            case 20:
                return new jkc[i];
            case 21:
                return new kkc[i];
            case 22:
                return new nlc[i];
            case 23:
                return new olc[i];
            case 24:
                return new sqd[i];
            case 25:
                return new lsd[i];
            case 26:
                return new y76[i];
            case 27:
                return new otd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
