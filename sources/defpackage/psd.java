package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class psd implements Parcelable.Creator {
    public final byte a;

    public psd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.psd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v53[i];
            case 1:
                return new c99[i];
            case 2:
                return new d99[i];
            case 3:
                return new ssd[i];
            case 4:
                return new ysd[i];
            case 5:
                return new jo9[i];
            case 6:
                return new htd[i];
            case 7:
                return new ntd[i];
            case 8:
                return new a7c[i];
            case 9:
                return new c7c[i];
            case 10:
                return new nz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new i84[i];
            case 13:
                return new xnd[i];
            case 14:
                return new ig0[i];
            case 15:
                return new aod[i];
            case 16:
                return new fod[i];
            case 17:
                return new m6e[i];
            case 18:
                return new vb4[i];
            case 19:
                return new da[i];
            case 20:
                return new uoc[i];
            case 21:
                return new voc[i];
            case 22:
                return new jqc[i];
            case 23:
                return new kqc[i];
            case 24:
                return new awd[i];
            case 25:
                return new txd[i];
            case 26:
                return new j96[i];
            case 27:
                return new xyd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
