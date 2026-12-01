package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class ase implements Parcelable.Creator {
    public final byte a;

    public ase(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ase.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jo6[i];
            case 1:
                return new rme[i];
            case 2:
                return new ef0[i];
            case 3:
                return new nl6[i];
            case 4:
                return new ume[i];
            case 5:
                return new j2f[i];
            case 6:
                return new zre[i];
            case 7:
                return new c68[i];
            case 8:
                return new zw9[i];
            case 9:
                return new df0[i];
            case 10:
                return new ml6[i];
            case 11:
                return new cse[i];
            case 12:
                return new k50[i];
            case 13:
                return new ese[i];
            case 14:
                return new axe[i];
            case 15:
                return new gf0[i];
            case 16:
                return new qqb[i];
            case 17:
                return new hxe[i];
            case 18:
                return new l50[i];
            case 19:
                return new lxe[i];
            case 20:
                return new k2f[i];
            case 21:
                return new ff0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new twb[i];
            case 24:
                return new bu2[i];
            case 25:
                return new m50[i];
            case 26:
                return new p2f[i];
            case 27:
                return new if0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new wfc[i];
        }
    }
}
