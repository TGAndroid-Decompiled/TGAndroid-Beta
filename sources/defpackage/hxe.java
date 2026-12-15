package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class hxe implements Parcelable.Creator {
    public final byte a;

    public hxe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hxe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wr6[i];
            case 1:
                return new yre[i];
            case 2:
                return new dg0[i];
            case 3:
                return new bp6[i];
            case 4:
                return new bse[i];
            case 5:
                return new p7f[i];
            case 6:
                return new gxe[i];
            case 7:
                return new ia8[i];
            case 8:
                return new c1a[i];
            case 9:
                return new cg0[i];
            case 10:
                return new ap6[i];
            case 11:
                return new jxe[i];
            case 12:
                return new j60[i];
            case 13:
                return new lxe[i];
            case 14:
                return new g2f[i];
            case 15:
                return new fg0[i];
            case 16:
                return new pvb[i];
            case 17:
                return new n2f[i];
            case 18:
                return new k60[i];
            case 19:
                return new r2f[i];
            case 20:
                return new q7f[i];
            case 21:
                return new eg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new w1c[i];
            case 24:
                return new ov2[i];
            case 25:
                return new l60[i];
            case 26:
                return new v7f[i];
            case 27:
                return new hg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new wkc[i];
        }
    }
}
