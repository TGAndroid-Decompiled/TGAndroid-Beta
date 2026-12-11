package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class bnd implements Parcelable.Creator {
    public final byte a;

    public bnd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bnd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new m53[i];
            case 1:
                return new b69[i];
            case 2:
                return new c69[i];
            case 3:
                return new end[i];
            case 4:
                return new knd[i];
            case 5:
                return new dl9[i];
            case 6:
                return new tnd[i];
            case 7:
                return new znd[i];
            case 8:
                return new h2c[i];
            case 9:
                return new j2c[i];
            case 10:
                return new mz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new u74[i];
            case 13:
                return new iid[i];
            case 14:
                return new hg0[i];
            case 15:
                return new lid[i];
            case 16:
                return new qid[i];
            case 17:
                return new x0e[i];
            case 18:
                return new hb4[i];
            case 19:
                return new ca[i];
            case 20:
                return new zjc[i];
            case 21:
                return new akc[i];
            case 22:
                return new elc[i];
            case 23:
                return new flc[i];
            case 24:
                return new lqd[i];
            case 25:
                return new fsd[i];
            case 26:
                return new w76[i];
            case 27:
                return new itd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
