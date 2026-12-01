package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class oqd implements Parcelable.Creator {
    public final byte a;

    public oqd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new iqd[i];
            case 1:
                return new lw6[i];
            case 2:
                return new bj2[i];
            case 3:
                return new nh5[i];
            case 4:
                return new cfd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new fr2[i];
            case 7:
                return new i50[i];
            case 8:
                return new aa[i];
            case 9:
                return new nw6[i];
            case 10:
                return new isd[i];
            case 11:
                return new pw6[i];
            case 12:
                return new gx6[i];
            case 13:
                return new ysd[i];
            case 14:
                return new hx6[i];
            case 15:
                return new ix6[i];
            case 16:
                return new m37[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new zqd[i];
            case 19:
                return new t64[i];
            case 20:
                return new ye0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new a26[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new lrd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new h50[i];
            case 27:
                return new vr[i];
            case 28:
                return new pyd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
