package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class faf implements Parcelable.Creator {
    public final byte a;

    public faf(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.faf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new dz6[i];
            case 1:
                return new w4f[i];
            case 2:
                return new ph0[i];
            case 3:
                return new uv6[i];
            case 4:
                return new z4f[i];
            case 5:
                return new nkf[i];
            case 6:
                return new eaf[i];
            case 7:
                return new oi8[i];
            case 8:
                return new faa[i];
            case 9:
                return new oh0[i];
            case 10:
                return new tv6[i];
            case 11:
                return new haf[i];
            case 12:
                return new u70[i];
            case 13:
                return new jaf[i];
            case 14:
                return new eff[i];
            case 15:
                return new rh0[i];
            case 16:
                return new v5c[i];
            case 17:
                return new lff[i];
            case 18:
                return new v70[i];
            case 19:
                return new pff[i];
            case 20:
                return new okf[i];
            case 21:
                return new qh0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new kcc[i];
            case 24:
                return new xx2[i];
            case 25:
                return new w70[i];
            case 26:
                return new tkf[i];
            case 27:
                return new th0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new awc[i];
        }
    }
}
