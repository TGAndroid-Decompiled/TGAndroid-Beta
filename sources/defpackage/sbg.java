package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class sbg implements Parcelable.Creator {
    public final byte a;

    public sbg(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sbg.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new c53[i];
            case 1:
                return new p69[i];
            case 2:
                return new q69[i];
            case 3:
                return new vbg[i];
            case 4:
                return new bcg[i];
            case 5:
                return new ql9[i];
            case 6:
                return new kcg[i];
            case 7:
                return new qcg[i];
            case 8:
                return new cpe[i];
            case 9:
                return new epe[i];
            case 10:
                return new d00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new s84[i];
            case 13:
                return new e7g[i];
            case 14:
                return new yg0[i];
            case 15:
                return new h7g[i];
            case 16:
                return new l7g[i];
            case 17:
                return new mpg[i];
            case 18:
                return new sc4[i];
            case 19:
                return new ba[i];
            case 20:
                return new v6f[i];
            case 21:
                return new w6f[i];
            case 22:
                return new k8f[i];
            case 23:
                return new l8f[i];
            case 24:
                return new zeg[i];
            case 25:
                return new tgg[i];
            case 26:
                return new a96[i];
            case 27:
                return new yhg[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
