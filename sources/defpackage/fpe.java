package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class fpe implements Parcelable.Creator {
    public final byte a;

    public fpe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fpe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jm6[i];
            case 1:
                return new vje[i];
            case 2:
                return new ue0[i];
            case 3:
                return new mj6[i];
            case 4:
                return new yje[i];
            case 5:
                return new nze[i];
            case 6:
                return new epe[i];
            case 7:
                return new q38[i];
            case 8:
                return new ou9[i];
            case 9:
                return new te0[i];
            case 10:
                return new lj6[i];
            case 11:
                return new hpe[i];
            case 12:
                return new a50[i];
            case 13:
                return new jpe[i];
            case 14:
                return new eue[i];
            case 15:
                return new we0[i];
            case 16:
                return new aob[i];
            case 17:
                return new lue[i];
            case 18:
                return new b50[i];
            case 19:
                return new pue[i];
            case 20:
                return new oze[i];
            case 21:
                return new ve0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new fub[i];
            case 24:
                return new ht2[i];
            case 25:
                return new c50[i];
            case 26:
                return new tze[i];
            case 27:
                return new ye0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new idc[i];
        }
    }
}
