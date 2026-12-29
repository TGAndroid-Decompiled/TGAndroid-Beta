package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class mfg implements Parcelable.Creator {
    public final byte a;

    public mfg(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mfg.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new d53[i];
            case 1:
                return new i89[i];
            case 2:
                return new j89[i];
            case 3:
                return new pfg[i];
            case 4:
                return new vfg[i];
            case 5:
                return new jn9[i];
            case 6:
                return new egg[i];
            case 7:
                return new kgg[i];
            case 8:
                return new dse[i];
            case 9:
                return new fse[i];
            case 10:
                return new d00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new t84[i];
            case 13:
                return new yag[i];
            case 14:
                return new yg0[i];
            case 15:
                return new bbg[i];
            case 16:
                return new fbg[i];
            case 17:
                return new gtg[i];
            case 18:
                return new tc4[i];
            case 19:
                return new ba[i];
            case 20:
                return new oaf[i];
            case 21:
                return new paf[i];
            case 22:
                return new bcf[i];
            case 23:
                return new ccf[i];
            case 24:
                return new tig[i];
            case 25:
                return new nkg[i];
            case 26:
                return new e96[i];
            case 27:
                return new slg[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
