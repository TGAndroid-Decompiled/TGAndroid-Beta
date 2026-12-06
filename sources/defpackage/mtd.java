package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class mtd implements Parcelable.Creator {
    public final byte a;

    public mtd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mtd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new gtd[i];
            case 1:
                return new wx6[i];
            case 2:
                return new tj2[i];
            case 3:
                return new xi5[i];
            case 4:
                return new zhd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new xr2[i];
            case 7:
                return new b60[i];
            case 8:
                return new da[i];
            case 9:
                return new yx6[i];
            case 10:
                return new gvd[i];
            case 11:
                return new ay6[i];
            case 12:
                return new qy6[i];
            case 13:
                return new vvd[i];
            case 14:
                return new ry6[i];
            case 15:
                return new sy6[i];
            case 16:
                return new x47[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new xtd[i];
            case 19:
                return new s74[i];
            case 20:
                return new rf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new k36[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new jud[i];
            case 25:
                return new Scope[i];
            case 26:
                return new a60[i];
            case 27:
                return new os[i];
            case 28:
                return new n1e[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
