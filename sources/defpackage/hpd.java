package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class hpd implements Parcelable.Creator {
    public final byte a;

    public hpd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hpd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a63[i];
            case 1:
                return new i79[i];
            case 2:
                return new j79[i];
            case 3:
                return new kpd[i];
            case 4:
                return new qpd[i];
            case 5:
                return new mm9[i];
            case 6:
                return new zpd[i];
            case 7:
                return new fqd[i];
            case 8:
                return new k4c[i];
            case 9:
                return new m4c[i];
            case 10:
                return new nz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new l84[i];
            case 13:
                return new pkd[i];
            case 14:
                return new ig0[i];
            case 15:
                return new skd[i];
            case 16:
                return new xkd[i];
            case 17:
                return new d3e[i];
            case 18:
                return new yb4[i];
            case 19:
                return new da[i];
            case 20:
                return new emc[i];
            case 21:
                return new fmc[i];
            case 22:
                return new jnc[i];
            case 23:
                return new knc[i];
            case 24:
                return new rsd[i];
            case 25:
                return new kud[i];
            case 26:
                return new x86[i];
            case 27:
                return new nvd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
