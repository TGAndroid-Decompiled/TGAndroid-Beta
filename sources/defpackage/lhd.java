package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class lhd implements Parcelable.Creator {
    public final byte a;

    public lhd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lhd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new m43[i];
            case 1:
                return new p09[i];
            case 2:
                return new q09[i];
            case 3:
                return new ohd[i];
            case 4:
                return new uhd[i];
            case 5:
                return new jg9[i];
            case 6:
                return new did[i];
            case 7:
                return new jid[i];
            case 8:
                return new zwb[i];
            case 9:
                return new bxb[i];
            case 10:
                return new dz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new q64[i];
            case 13:
                return new ucd[i];
            case 14:
                return new zf0[i];
            case 15:
                return new xcd[i];
            case 16:
                return new cdd[i];
            case 17:
                return new ivd[i];
            case 18:
                return new da4[i];
            case 19:
                return new aa[i];
            case 20:
                return new vec[i];
            case 21:
                return new wec[i];
            case 22:
                return new yfc[i];
            case 23:
                return new zfc[i];
            case 24:
                return new vkd[i];
            case 25:
                return new omd[i];
            case 26:
                return new c46[i];
            case 27:
                return new snd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
