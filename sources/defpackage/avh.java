package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class avh implements Parcelable.Creator {
    public final byte a;

    public avh(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.avh.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kp6[i];
            case 1:
                return new rph[i];
            case 2:
                return new ng0[i];
            case 3:
                return new jm6[i];
            case 4:
                return new uph[i];
            case 5:
                return new i5i[i];
            case 6:
                return new zuh[i];
            case 7:
                return new n78[i];
            case 8:
                return new dw9[i];
            case 9:
                return new mg0[i];
            case 10:
                return new im6[i];
            case 11:
                return new cvh[i];
            case 12:
                return new x60[i];
            case 13:
                return new evh[i];
            case 14:
                return new zzh[i];
            case 15:
                return new pg0[i];
            case 16:
                return new kse[i];
            case 17:
                return new g0i[i];
            case 18:
                return new y60[i];
            case 19:
                return new k0i[i];
            case 20:
                return new j5i[i];
            case 21:
                return new og0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new nye[i];
            case 24:
                return new it2[i];
            case 25:
                return new z60[i];
            case 26:
                return new o5i[i];
            case 27:
                return new rg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new thf[i];
        }
    }
}
