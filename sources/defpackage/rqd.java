package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class rqd implements Parcelable.Creator {
    public final byte a;

    public rqd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rqd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lqd[i];
            case 1:
                return new mw6[i];
            case 2:
                return new bj2[i];
            case 3:
                return new oh5[i];
            case 4:
                return new ffd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new fr2[i];
            case 7:
                return new i50[i];
            case 8:
                return new aa[i];
            case 9:
                return new ow6[i];
            case 10:
                return new lsd[i];
            case 11:
                return new qw6[i];
            case 12:
                return new hx6[i];
            case 13:
                return new btd[i];
            case 14:
                return new ix6[i];
            case 15:
                return new jx6[i];
            case 16:
                return new n37[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new crd[i];
            case 19:
                return new u64[i];
            case 20:
                return new ye0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new b26[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new ord[i];
            case 25:
                return new Scope[i];
            case 26:
                return new h50[i];
            case 27:
                return new vr[i];
            case 28:
                return new syd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
