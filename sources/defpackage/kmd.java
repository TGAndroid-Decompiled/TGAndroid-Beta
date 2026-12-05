package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class kmd implements Parcelable.Creator {
    public final byte a;

    public kmd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new e53[i];
            case 1:
                return new t49[i];
            case 2:
                return new u49[i];
            case 3:
                return new nmd[i];
            case 4:
                return new tmd[i];
            case 5:
                return new gk9[i];
            case 6:
                return new cnd[i];
            case 7:
                return new ind[i];
            case 8:
                return new m1c[i];
            case 9:
                return new o1c[i];
            case 10:
                return new dz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new n74[i];
            case 13:
                return new rhd[i];
            case 14:
                return new xf0[i];
            case 15:
                return new uhd[i];
            case 16:
                return new zhd[i];
            case 17:
                return new h0e[i];
            case 18:
                return new ab4[i];
            case 19:
                return new aa[i];
            case 20:
                return new jjc[i];
            case 21:
                return new kjc[i];
            case 22:
                return new mkc[i];
            case 23:
                return new nkc[i];
            case 24:
                return new vpd[i];
            case 25:
                return new ord[i];
            case 26:
                return new m66[i];
            case 27:
                return new rsd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
