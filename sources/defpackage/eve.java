package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class eve implements Parcelable.Creator {
    public final byte a;

    public eve(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eve.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ar6[i];
            case 1:
                return new vpe[i];
            case 2:
                return new cg0[i];
            case 3:
                return new do6[i];
            case 4:
                return new ype[i];
            case 5:
                return new m5f[i];
            case 6:
                return new dve[i];
            case 7:
                return new d98[i];
            case 8:
                return new tz9[i];
            case 9:
                return new bg0[i];
            case 10:
                return new co6[i];
            case 11:
                return new gve[i];
            case 12:
                return new i60[i];
            case 13:
                return new ive[i];
            case 14:
                return new d0f[i];
            case 15:
                return new eg0[i];
            case 16:
                return new utb[i];
            case 17:
                return new k0f[i];
            case 18:
                return new j60[i];
            case 19:
                return new o0f[i];
            case 20:
                return new n5f[i];
            case 21:
                return new dg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new yzb[i];
            case 24:
                return new cv2[i];
            case 25:
                return new k60[i];
            case 26:
                return new s5f[i];
            case 27:
                return new gg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new wic[i];
        }
    }
}
