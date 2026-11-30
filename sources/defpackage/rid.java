package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class rid implements Parcelable.Creator {
    public final byte a;

    public rid(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rid.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new q33[i];
            case 1:
                return new q19[i];
            case 2:
                return new r19[i];
            case 3:
                return new uid[i];
            case 4:
                return new ajd[i];
            case 5:
                return new gh9[i];
            case 6:
                return new jjd[i];
            case 7:
                return new pjd[i];
            case 8:
                return new wxb[i];
            case 9:
                return new yxb[i];
            case 10:
                return new dy[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new x54[i];
            case 13:
                return new aed[i];
            case 14:
                return new ze0[i];
            case 15:
                return new ded[i];
            case 16:
                return new ied[i];
            case 17:
                return new owd[i];
            case 18:
                return new l94[i];
            case 19:
                return new aa[i];
            case 20:
                return new rfc[i];
            case 21:
                return new sfc[i];
            case 22:
                return new ugc[i];
            case 23:
                return new vgc[i];
            case 24:
                return new bmd[i];
            case 25:
                return new und[i];
            case 26:
                return new k46[i];
            case 27:
                return new yod[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
