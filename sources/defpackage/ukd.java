package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class ukd implements Parcelable.Creator {
    public final byte a;

    public ukd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ukd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new e53[i];
            case 1:
                return new k39[i];
            case 2:
                return new l39[i];
            case 3:
                return new xkd[i];
            case 4:
                return new dld[i];
            case 5:
                return new zi9[i];
            case 6:
                return new mld[i];
            case 7:
                return new sld[i];
            case 8:
                return new wzb[i];
            case 9:
                return new yzb[i];
            case 10:
                return new cz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new n74[i];
            case 13:
                return new cgd[i];
            case 14:
                return new wf0[i];
            case 15:
                return new fgd[i];
            case 16:
                return new kgd[i];
            case 17:
                return new ryd[i];
            case 18:
                return new ab4[i];
            case 19:
                return new aa[i];
            case 20:
                return new thc[i];
            case 21:
                return new uhc[i];
            case 22:
                return new wic[i];
            case 23:
                return new xic[i];
            case 24:
                return new fod[i];
            case 25:
                return new ypd[i];
            case 26:
                return new b66[i];
            case 27:
                return new brd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
