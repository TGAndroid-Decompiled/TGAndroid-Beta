package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class htd implements Parcelable.Creator {
    public final byte a;

    public htd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new btd[i];
            case 1:
                return new qx6[i];
            case 2:
                return new oj2[i];
            case 3:
                return new ri5[i];
            case 4:
                return new thd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new tr2[i];
            case 7:
                return new w50[i];
            case 8:
                return new ba[i];
            case 9:
                return new sx6[i];
            case 10:
                return new bvd[i];
            case 11:
                return new ux6[i];
            case 12:
                return new ly6[i];
            case 13:
                return new qvd[i];
            case 14:
                return new my6[i];
            case 15:
                return new ny6[i];
            case 16:
                return new r47[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new std[i];
            case 19:
                return new o74[i];
            case 20:
                return new mf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new f36[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new eud[i];
            case 25:
                return new Scope[i];
            case 26:
                return new v50[i];
            case 27:
                return new js[i];
            case 28:
                return new i1e[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
