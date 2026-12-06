package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class tue implements Parcelable.Creator {
    public final byte a;

    public tue(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tue.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new up6[i];
            case 1:
                return new kpe[i];
            case 2:
                return new xf0[i];
            case 3:
                return new ym6[i];
            case 4:
                return new npe[i];
            case 5:
                return new b5f[i];
            case 6:
                return new sue[i];
            case 7:
                return new i88[i];
            case 8:
                return new hz9[i];
            case 9:
                return new wf0[i];
            case 10:
                return new xm6[i];
            case 11:
                return new vue[i];
            case 12:
                return new d60[i];
            case 13:
                return new xue[i];
            case 14:
                return new sze[i];
            case 15:
                return new zf0[i];
            case 16:
                return new dtb[i];
            case 17:
                return new zze[i];
            case 18:
                return new e60[i];
            case 19:
                return new d0f[i];
            case 20:
                return new c5f[i];
            case 21:
                return new yf0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new jzb[i];
            case 24:
                return new yu2[i];
            case 25:
                return new f60[i];
            case 26:
                return new h5f[i];
            case 27:
                return new bg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new nic[i];
        }
    }
}
