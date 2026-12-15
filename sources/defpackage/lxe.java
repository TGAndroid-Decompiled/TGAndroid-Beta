package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class lxe implements Parcelable.Creator {
    public final byte a;

    public lxe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zr6[i];
            case 1:
                return new cse[i];
            case 2:
                return new dg0[i];
            case 3:
                return new ep6[i];
            case 4:
                return new fse[i];
            case 5:
                return new t7f[i];
            case 6:
                return new kxe[i];
            case 7:
                return new la8[i];
            case 8:
                return new f1a[i];
            case 9:
                return new cg0[i];
            case 10:
                return new dp6[i];
            case 11:
                return new nxe[i];
            case 12:
                return new j60[i];
            case 13:
                return new pxe[i];
            case 14:
                return new k2f[i];
            case 15:
                return new fg0[i];
            case 16:
                return new tvb[i];
            case 17:
                return new r2f[i];
            case 18:
                return new k60[i];
            case 19:
                return new v2f[i];
            case 20:
                return new u7f[i];
            case 21:
                return new eg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new a2c[i];
            case 24:
                return new ov2[i];
            case 25:
                return new l60[i];
            case 26:
                return new z7f[i];
            case 27:
                return new hg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new alc[i];
        }
    }
}
