package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class ltg implements Parcelable.Creator {
    public final byte a;

    public ltg(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ltg.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wy6[i];
            case 1:
                return new cog[i];
            case 2:
                return new mh0[i];
            case 3:
                return new nv6[i];
            case 4:
                return new fog[i];
            case 5:
                return new t3h[i];
            case 6:
                return new ktg[i];
            case 7:
                return new ji8[i];
            case 8:
                return new x9a[i];
            case 9:
                return new lh0[i];
            case 10:
                return new mv6[i];
            case 11:
                return new ntg[i];
            case 12:
                return new s70[i];
            case 13:
                return new ptg[i];
            case 14:
                return new kyg[i];
            case 15:
                return new oh0[i];
            case 16:
                return new apd[i];
            case 17:
                return new ryg[i];
            case 18:
                return new t70[i];
            case 19:
                return new vyg[i];
            case 20:
                return new u3h[i];
            case 21:
                return new nh0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new ovd[i];
            case 24:
                return new px2[i];
            case 25:
                return new u70[i];
            case 26:
                return new z3h[i];
            case 27:
                return new qh0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new ffe[i];
        }
    }
}
