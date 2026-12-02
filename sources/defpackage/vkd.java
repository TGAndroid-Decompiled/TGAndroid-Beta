package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class vkd implements Parcelable.Creator {
    public final byte a;

    public vkd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vkd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new e53[i];
            case 1:
                return new l39[i];
            case 2:
                return new m39[i];
            case 3:
                return new ykd[i];
            case 4:
                return new eld[i];
            case 5:
                return new aj9[i];
            case 6:
                return new nld[i];
            case 7:
                return new tld[i];
            case 8:
                return new xzb[i];
            case 9:
                return new zzb[i];
            case 10:
                return new cz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new n74[i];
            case 13:
                return new dgd[i];
            case 14:
                return new wf0[i];
            case 15:
                return new ggd[i];
            case 16:
                return new lgd[i];
            case 17:
                return new syd[i];
            case 18:
                return new bb4[i];
            case 19:
                return new aa[i];
            case 20:
                return new uhc[i];
            case 21:
                return new vhc[i];
            case 22:
                return new xic[i];
            case 23:
                return new yic[i];
            case 24:
                return new god[i];
            case 25:
                return new zpd[i];
            case 26:
                return new c66[i];
            case 27:
                return new crd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
