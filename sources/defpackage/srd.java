package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class srd implements Parcelable.Creator {
    public final byte a;

    public srd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.srd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mrd[i];
            case 1:
                return new fx6[i];
            case 2:
                return new oj2[i];
            case 3:
                return new ii5[i];
            case 4:
                return new fgd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new sr2[i];
            case 7:
                return new v50[i];
            case 8:
                return new ba[i];
            case 9:
                return new hx6[i];
            case 10:
                return new mtd[i];
            case 11:
                return new jx6[i];
            case 12:
                return new zx6[i];
            case 13:
                return new bud[i];
            case 14:
                return new ay6[i];
            case 15:
                return new by6[i];
            case 16:
                return new g47[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new dsd[i];
            case 19:
                return new o74[i];
            case 20:
                return new lf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new v26[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new psd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new u50[i];
            case 27:
                return new is[i];
            case 28:
                return new tzd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
