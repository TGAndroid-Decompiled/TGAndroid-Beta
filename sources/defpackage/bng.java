package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class bng implements Parcelable.Creator {
    public final byte a;

    public bng(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bng.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new o33[i];
            case 1:
                return new z29[i];
            case 2:
                return new a39[i];
            case 3:
                return new eng[i];
            case 4:
                return new kng[i];
            case 5:
                return new wh9[i];
            case 6:
                return new tng[i];
            case 7:
                return new zng[i];
            case 8:
                return new z0f[i];
            case 9:
                return new b1f[i];
            case 10:
                return new zz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new s64[i];
            case 13:
                return new oig[i];
            case 14:
                return new sg0[i];
            case 15:
                return new rig[i];
            case 16:
                return new vig[i];
            case 17:
                return new u0h[i];
            case 18:
                return new sa4[i];
            case 19:
                return new da[i];
            case 20:
                return new rif[i];
            case 21:
                return new sif[i];
            case 22:
                return new fkf[i];
            case 23:
                return new gkf[i];
            case 24:
                return new jqg[i];
            case 25:
                return new dsg[i];
            case 26:
                return new t56[i];
            case 27:
                return new htg[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
