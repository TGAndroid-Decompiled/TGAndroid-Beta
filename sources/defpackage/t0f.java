package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class t0f implements Parcelable.Creator {
    public final byte a;

    public t0f(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t0f.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new bt6[i];
            case 1:
                return new kve[i];
            case 2:
                return new dg0[i];
            case 3:
                return new sp6[i];
            case 4:
                return new nve[i];
            case 5:
                return new bbf[i];
            case 6:
                return new s0f[i];
            case 7:
                return new ac8[i];
            case 8:
                return new y2a[i];
            case 9:
                return new cg0[i];
            case 10:
                return new rp6[i];
            case 11:
                return new v0f[i];
            case 12:
                return new j60[i];
            case 13:
                return new x0f[i];
            case 14:
                return new s5f[i];
            case 15:
                return new fg0[i];
            case 16:
                return new zxb[i];
            case 17:
                return new z5f[i];
            case 18:
                return new k60[i];
            case 19:
                return new d6f[i];
            case 20:
                return new cbf[i];
            case 21:
                return new eg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new n4c[i];
            case 24:
                return new mv2[i];
            case 25:
                return new l60[i];
            case 26:
                return new hbf[i];
            case 27:
                return new hg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new snc[i];
        }
    }
}
