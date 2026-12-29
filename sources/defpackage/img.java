package defpackage;

import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
public final class img implements Parcelable.Creator {
    public final byte a;

    public img(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.img.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new cmg[i];
            case 1:
                return new x07[i];
            case 2:
                return new uj2[i];
            case 3:
                return new el5[i];
            case 4:
                return new abg[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new zr2[i];
            case 7:
                return new a70[i];
            case 8:
                return new ca[i];
            case 9:
                return new z07[i];
            case 10:
                return new cog[i];
            case 11:
                return new b17[i];
            case 12:
                return new q17[i];
            case 13:
                return new rog[i];
            case 14:
                return new r17[i];
            case 15:
                return new s17[i];
            case 16:
                return new v77[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new tmg[i];
            case 19:
                return new u84[i];
            case 20:
                return new ng0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new w56[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new fng[i];
            case 25:
                return new Scope[i];
            case 26:
                return new z60[i];
            case 27:
                return new ht[i];
            case 28:
                return new iug[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
