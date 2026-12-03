package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class rrd implements Parcelable.Creator {
    public final byte a;

    public rrd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rrd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lrd[i];
            case 1:
                return new gx6[i];
            case 2:
                return new pj2[i];
            case 3:
                return new ji5[i];
            case 4:
                return new egd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new tr2[i];
            case 7:
                return new w50[i];
            case 8:
                return new ba[i];
            case 9:
                return new ix6[i];
            case 10:
                return new ltd[i];
            case 11:
                return new kx6[i];
            case 12:
                return new ay6[i];
            case 13:
                return new aud[i];
            case 14:
                return new by6[i];
            case 15:
                return new cy6[i];
            case 16:
                return new h47[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new csd[i];
            case 19:
                return new p74[i];
            case 20:
                return new mf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new w26[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new osd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new v50[i];
            case 27:
                return new js[i];
            case 28:
                return new szd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
