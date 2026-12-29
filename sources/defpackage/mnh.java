package defpackage;

import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;
public final class mnh implements Parcelable.Creator {
    public final byte a;

    public mnh(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mnh.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ft6[i];
            case 1:
                return new dih[i];
            case 2:
                return new tg0[i];
            case 3:
                return new aq6[i];
            case 4:
                return new gih[i];
            case 5:
                return new uxh[i];
            case 6:
                return new lnh[i];
            case 7:
                return new dc8[i];
            case 8:
                return new b2a[i];
            case 9:
                return new sg0[i];
            case 10:
                return new zp6[i];
            case 11:
                return new onh[i];
            case 12:
                return new c70[i];
            case 13:
                return new qnh[i];
            case 14:
                return new lsh[i];
            case 15:
                return new vg0[i];
            case 16:
                return new ije[i];
            case 17:
                return new ssh[i];
            case 18:
                return new d70[i];
            case 19:
                return new wsh[i];
            case 20:
                return new vxh[i];
            case 21:
                return new ug0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new rpe[i];
            case 24:
                return new yu2[i];
            case 25:
                return new e70[i];
            case 26:
                return new ayh[i];
            case 27:
                return new xg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new n9f[i];
        }
    }
}
