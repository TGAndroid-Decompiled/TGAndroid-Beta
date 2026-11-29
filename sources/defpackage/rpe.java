package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class rpe implements Parcelable.Creator {
    public final byte a;

    public rpe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rpe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new dn6[i];
            case 1:
                return new ike[i];
            case 2:
                return new uf0[i];
            case 3:
                return new hk6[i];
            case 4:
                return new lke[i];
            case 5:
                return new zze[i];
            case 6:
                return new qpe[i];
            case 7:
                return new a48[i];
            case 8:
                return new yu9[i];
            case 9:
                return new tf0[i];
            case 10:
                return new gk6[i];
            case 11:
                return new tpe[i];
            case 12:
                return new a60[i];
            case 13:
                return new vpe[i];
            case 14:
                return new que[i];
            case 15:
                return new wf0[i];
            case 16:
                return new mob[i];
            case 17:
                return new xue[i];
            case 18:
                return new b60[i];
            case 19:
                return new bve[i];
            case 20:
                return new a0f[i];
            case 21:
                return new vf0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new rub[i];
            case 24:
                return new eu2[i];
            case 25:
                return new c60[i];
            case 26:
                return new f0f[i];
            case 27:
                return new yf0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new tdc[i];
        }
    }
}
