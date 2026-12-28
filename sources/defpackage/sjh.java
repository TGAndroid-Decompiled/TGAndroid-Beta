package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class sjh implements Parcelable.Creator {
    public final byte a;

    public sjh(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sjh.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new yr6[i];
            case 1:
                return new jeh[i];
            case 2:
                return new tg0[i];
            case 3:
                return new fp6[i];
            case 4:
                return new meh[i];
            case 5:
                return new auh[i];
            case 6:
                return new rjh[i];
            case 7:
                return new la8[i];
            case 8:
                return new i0a[i];
            case 9:
                return new sg0[i];
            case 10:
                return new ep6[i];
            case 11:
                return new ujh[i];
            case 12:
                return new c70[i];
            case 13:
                return new wjh[i];
            case 14:
                return new roh[i];
            case 15:
                return new vg0[i];
            case 16:
                return new mge[i];
            case 17:
                return new yoh[i];
            case 18:
                return new d70[i];
            case 19:
                return new cph[i];
            case 20:
                return new buh[i];
            case 21:
                return new ug0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new qme[i];
            case 24:
                return new xu2[i];
            case 25:
                return new e70[i];
            case 26:
                return new guh[i];
            case 27:
                return new xg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new v5f[i];
        }
    }
}
