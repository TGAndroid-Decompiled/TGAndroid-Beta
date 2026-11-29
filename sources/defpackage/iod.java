package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class iod implements Parcelable.Creator {
    public final byte a;

    public iod(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iod.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new cod[i];
            case 1:
                return new gv6[i];
            case 2:
                return new gj2[i];
            case 3:
                return new hg5[i];
            case 4:
                return new wcd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new ir2[i];
            case 7:
                return new y50[i];
            case 8:
                return new ba[i];
            case 9:
                return new iv6[i];
            case 10:
                return new cqd[i];
            case 11:
                return new kv6[i];
            case 12:
                return new aw6[i];
            case 13:
                return new rqd[i];
            case 14:
                return new bw6[i];
            case 15:
                return new cw6[i];
            case 16:
                return new g27[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new tod[i];
            case 19:
                return new r64[i];
            case 20:
                return new of0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new v06[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new fpd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new x50[i];
            case 27:
                return new ws[i];
            case 28:
                return new kwd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
