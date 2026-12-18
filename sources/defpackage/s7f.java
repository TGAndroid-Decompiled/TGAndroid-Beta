package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class s7f implements Parcelable.Creator {
    public final byte a;

    public s7f(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7f.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tx6[i];
            case 1:
                return new i2f[i];
            case 2:
                return new og0[i];
            case 3:
                return new ku6[i];
            case 4:
                return new m2f[i];
            case 5:
                return new aif[i];
            case 6:
                return new r7f[i];
            case 7:
                return new ch8[i];
            case 8:
                return new r8a[i];
            case 9:
                return new ng0[i];
            case 10:
                return new ju6[i];
            case 11:
                return new u7f[i];
            case 12:
                return new u60[i];
            case 13:
                return new w7f[i];
            case 14:
                return new rcf[i];
            case 15:
                return new qg0[i];
            case 16:
                return new u3c[i];
            case 17:
                return new ycf[i];
            case 18:
                return new v60[i];
            case 19:
                return new cdf[i];
            case 20:
                return new bif[i];
            case 21:
                return new pg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new iac[i];
            case 24:
                return new uw2[i];
            case 25:
                return new w60[i];
            case 26:
                return new gif[i];
            case 27:
                return new sg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new stc[i];
        }
    }
}
