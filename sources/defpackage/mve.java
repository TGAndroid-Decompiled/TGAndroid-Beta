package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class mve implements Parcelable.Creator {
    public final byte a;

    public mve(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mve.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new br6[i];
            case 1:
                return new dqe[i];
            case 2:
                return new cg0[i];
            case 3:
                return new eo6[i];
            case 4:
                return new gqe[i];
            case 5:
                return new v5f[i];
            case 6:
                return new lve[i];
            case 7:
                return new n98[i];
            case 8:
                return new c0a[i];
            case 9:
                return new bg0[i];
            case 10:
                return new do6[i];
            case 11:
                return new ove[i];
            case 12:
                return new i60[i];
            case 13:
                return new qve[i];
            case 14:
                return new m0f[i];
            case 15:
                return new eg0[i];
            case 16:
                return new ztb[i];
            case 17:
                return new t0f[i];
            case 18:
                return new j60[i];
            case 19:
                return new x0f[i];
            case 20:
                return new w5f[i];
            case 21:
                return new dg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new d0c[i];
            case 24:
                return new dv2[i];
            case 25:
                return new k60[i];
            case 26:
                return new b6f[i];
            case 27:
                return new gg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new gjc[i];
        }
    }
}
