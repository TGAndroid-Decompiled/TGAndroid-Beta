package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class fpd implements Parcelable.Creator {
    public final byte a;

    public fpd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fpd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a63[i];
            case 1:
                return new g79[i];
            case 2:
                return new h79[i];
            case 3:
                return new ipd[i];
            case 4:
                return new opd[i];
            case 5:
                return new km9[i];
            case 6:
                return new xpd[i];
            case 7:
                return new dqd[i];
            case 8:
                return new i4c[i];
            case 9:
                return new k4c[i];
            case 10:
                return new nz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new l84[i];
            case 13:
                return new nkd[i];
            case 14:
                return new ig0[i];
            case 15:
                return new qkd[i];
            case 16:
                return new vkd[i];
            case 17:
                return new b3e[i];
            case 18:
                return new yb4[i];
            case 19:
                return new da[i];
            case 20:
                return new bmc[i];
            case 21:
                return new cmc[i];
            case 22:
                return new gnc[i];
            case 23:
                return new hnc[i];
            case 24:
                return new psd[i];
            case 25:
                return new iud[i];
            case 26:
                return new v86[i];
            case 27:
                return new lvd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
