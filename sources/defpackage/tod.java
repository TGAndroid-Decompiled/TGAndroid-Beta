package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class tod implements Parcelable.Creator {
    public final byte a;

    public tod(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tod.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a63[i];
            case 1:
                return new c79[i];
            case 2:
                return new d79[i];
            case 3:
                return new wod[i];
            case 4:
                return new cpd[i];
            case 5:
                return new gm9[i];
            case 6:
                return new lpd[i];
            case 7:
                return new rpd[i];
            case 8:
                return new z3c[i];
            case 9:
                return new b4c[i];
            case 10:
                return new nz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new i84[i];
            case 13:
                return new ckd[i];
            case 14:
                return new ig0[i];
            case 15:
                return new fkd[i];
            case 16:
                return new kkd[i];
            case 17:
                return new p2e[i];
            case 18:
                return new vb4[i];
            case 19:
                return new da[i];
            case 20:
                return new slc[i];
            case 21:
                return new tlc[i];
            case 22:
                return new xmc[i];
            case 23:
                return new ymc[i];
            case 24:
                return new dsd[i];
            case 25:
                return new wtd[i];
            case 26:
                return new s86[i];
            case 27:
                return new zud[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
