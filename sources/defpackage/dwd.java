package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class dwd implements Parcelable.Creator {
    public final byte a;

    public dwd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xvd[i];
            case 1:
                return new qz6[i];
            case 2:
                return new jk2[i];
            case 3:
                return new al5[i];
            case 4:
                return new rkd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new ns2[i];
            case 7:
                return new h60[i];
            case 8:
                return new ea[i];
            case 9:
                return new sz6[i];
            case 10:
                return new xxd[i];
            case 11:
                return new uz6[i];
            case 12:
                return new k07[i];
            case 13:
                return new nyd[i];
            case 14:
                return new l07[i];
            case 15:
                return new m07[i];
            case 16:
                return new q67[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new owd[i];
            case 19:
                return new m84[i];
            case 20:
                return new xf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new o56[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new axd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new g60[i];
            case 27:
                return new vs[i];
            case 28:
                return new f4e[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
