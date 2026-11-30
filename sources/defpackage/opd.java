package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class opd implements Parcelable.Creator {
    public final byte a;

    public opd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.opd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ipd[i];
            case 1:
                return new ov6[i];
            case 2:
                return new ii2[i];
            case 3:
                return new qg5[i];
            case 4:
                return new ced[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new mq2[i];
            case 7:
                return new y40[i];
            case 8:
                return new ba[i];
            case 9:
                return new qv6[i];
            case 10:
                return new ird[i];
            case 11:
                return new sv6[i];
            case 12:
                return new jw6[i];
            case 13:
                return new xrd[i];
            case 14:
                return new kw6[i];
            case 15:
                return new lw6[i];
            case 16:
                return new o27[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new zpd[i];
            case 19:
                return new y54[i];
            case 20:
                return new oe0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new d16[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new lqd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new x40[i];
            case 27:
                return new wr[i];
            case 28:
                return new qxd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
