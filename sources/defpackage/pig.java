package defpackage;

import android.os.Parcelable;
public final class pig implements Parcelable.Creator {
    public final byte a;

    public pig(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pig.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new gg0[i];
            case 1:
                return new dk2[i];
            case 2:
                return new gt2[i];
            case 3:
                return new ph6[i];
            case 4:
                return new p78[i];
            case 5:
                return new cu7[i];
            case 6:
                return new gvi[i];
            case 7:
                return new bvi[i];
            case 8:
                return new qh6[i];
            case 9:
                return new q78[i];
            case 10:
                return new hjg[i];
            case 11:
                return new ijg[i];
            case 12:
                return new qjg[i];
            case 13:
                return new t88[i];
            case 14:
                return new tjg[i];
            case 15:
                return new u88[i];
            case 16:
                return new z55[i];
            case 17:
                return new uq9[i];
            case 18:
                return new kkg[i];
            case 19:
                return new vkg[i];
            case 20:
                return new dlg[i];
            case 21:
                return new olg[i];
            case 22:
                return new tma[i];
            case 23:
                return new u29[i];
            case 24:
                return new s29[i];
            case 25:
                return new c9f[i];
            case 26:
                return new img[i];
            case 27:
                return new v29[i];
            case 28:
                return new w29[i];
            default:
                return new x29[i];
        }
    }
}
