package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class gsf implements Parcelable.Creator {
    public final byte a;

    public gsf(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gsf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new asf[i];
            case 1:
                return new o67[i];
            case 2:
                return new hm2[i];
            case 3:
                return new qq5[i];
            case 4:
                return new ahf[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new nu2[i];
            case 7:
                return new q70[i];
            case 8:
                return new ea[i];
            case 9:
                return new q67[i];
            case 10:
                return new auf[i];
            case 11:
                return new s67[i];
            case 12:
                return new g77[i];
            case 13:
                return new quf[i];
            case 14:
                return new h77[i];
            case 15:
                return new i77[i];
            case 16:
                return new ld7[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new rsf[i];
            case 19:
                return new ic4[i];
            case 20:
                return new gh0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new tb6[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new dtf[i];
            case 25:
                return new Scope[i];
            case 26:
                return new p70[i];
            case 27:
                return new vt[i];
            case 28:
                return new g0g[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
