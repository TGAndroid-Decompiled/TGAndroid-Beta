package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class oig implements Parcelable.Creator {
    public final byte a;

    public oig(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oig.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new iig[i];
            case 1:
                return new qz6[i];
            case 2:
                return new tj2[i];
            case 3:
                return new cl5[i];
            case 4:
                return new g7g[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new yr2[i];
            case 7:
                return new a70[i];
            case 8:
                return new ca[i];
            case 9:
                return new sz6[i];
            case 10:
                return new ikg[i];
            case 11:
                return new uz6[i];
            case 12:
                return new j07[i];
            case 13:
                return new xkg[i];
            case 14:
                return new k07[i];
            case 15:
                return new l07[i];
            case 16:
                return new o67[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new zig[i];
            case 19:
                return new t84[i];
            case 20:
                return new ng0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new v56[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new ljg[i];
            case 25:
                return new Scope[i];
            case 26:
                return new z60[i];
            case 27:
                return new ht[i];
            case 28:
                return new nqg[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
