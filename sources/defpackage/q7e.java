package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class q7e implements Parcelable.Creator {
    public final byte a;

    public q7e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new k7e[i];
            case 1:
                return new g67[i];
            case 2:
                return new nm2[i];
            case 3:
                return new vq5[i];
            case 4:
                return new kwd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new tu2[i];
            case 7:
                return new s70[i];
            case 8:
                return new ea[i];
            case 9:
                return new i67[i];
            case 10:
                return new k9e[i];
            case 11:
                return new k67[i];
            case 12:
                return new y67[i];
            case 13:
                return new aae[i];
            case 14:
                return new z67[i];
            case 15:
                return new a77[i];
            case 16:
                return new ed7[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new b8e[i];
            case 19:
                return new nc4[i];
            case 20:
                return new jh0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new yb6[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new n8e[i];
            case 25:
                return new Scope[i];
            case 26:
                return new r70[i];
            case 27:
                return new xt[i];
            case 28:
                return new rfe[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
