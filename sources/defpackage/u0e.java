package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class u0e implements Parcelable.Creator {
    public final byte a;

    public u0e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new f83[i];
            case 1:
                return new te9[i];
            case 2:
                return new ue9[i];
            case 3:
                return new x0e[i];
            case 4:
                return new d1e[i];
            case 5:
                return new bu9[i];
            case 6:
                return new m1e[i];
            case 7:
                return new s1e[i];
            case 8:
                return new odc[i];
            case 9:
                return new qdc[i];
            case 10:
                return new u00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new mc4[i];
            case 13:
                return new iwd[i];
            case 14:
                return new uh0[i];
            case 15:
                return new lwd[i];
            case 16:
                return new pwd[i];
            case 17:
                return new qee[i];
            case 18:
                return new ng4[i];
            case 19:
                return new da[i];
            case 20:
                return new tvc[i];
            case 21:
                return new uvc[i];
            case 22:
                return new jxc[i];
            case 23:
                return new kxc[i];
            case 24:
                return new d4e[i];
            case 25:
                return new w5e[i];
            case 26:
                return new hf6[i];
            case 27:
                return new a7e[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
