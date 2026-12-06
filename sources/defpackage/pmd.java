package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class pmd implements Parcelable.Creator {
    public final byte a;

    public pmd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pmd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new i53[i];
            case 1:
                return new c59[i];
            case 2:
                return new d59[i];
            case 3:
                return new smd[i];
            case 4:
                return new ymd[i];
            case 5:
                return new rk9[i];
            case 6:
                return new hnd[i];
            case 7:
                return new nnd[i];
            case 8:
                return new t1c[i];
            case 9:
                return new v1c[i];
            case 10:
                return new iz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new r74[i];
            case 13:
                return new xhd[i];
            case 14:
                return new cg0[i];
            case 15:
                return new aid[i];
            case 16:
                return new fid[i];
            case 17:
                return new l0e[i];
            case 18:
                return new eb4[i];
            case 19:
                return new ca[i];
            case 20:
                return new qjc[i];
            case 21:
                return new rjc[i];
            case 22:
                return new tkc[i];
            case 23:
                return new ukc[i];
            case 24:
                return new zpd[i];
            case 25:
                return new trd[i];
            case 26:
                return new r66[i];
            case 27:
                return new wsd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
