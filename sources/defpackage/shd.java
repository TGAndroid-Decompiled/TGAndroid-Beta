package defpackage;

import android.os.Parcelable;
public final class shd implements Parcelable.Creator {
    public final byte a;

    public shd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.shd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lf0[i];
            case 1:
                return new ll2[i];
            case 2:
                return new su2[i];
            case 3:
                return new bi6[i];
            case 4:
                return new d88[i];
            case 5:
                return new xu7[i];
            case 6:
                return new yuf[i];
            case 7:
                return new tuf[i];
            case 8:
                return new ci6[i];
            case 9:
                return new e88[i];
            case 10:
                return new lid[i];
            case 11:
                return new mid[i];
            case 12:
                return new uid[i];
            case 13:
                return new k98[i];
            case 14:
                return new yid[i];
            case 15:
                return new l98[i];
            case 16:
                return new a55[i];
            case 17:
                return new rt9[i];
            case 18:
                return new rjd[i];
            case 19:
                return new ckd[i];
            case 20:
                return new lkd[i];
            case 21:
                return new wkd[i];
            case 22:
                return new bra[i];
            case 23:
                return new o49[i];
            case 24:
                return new m49[i];
            case 25:
                return new y9c[i];
            case 26:
                return new pld[i];
            case 27:
                return new p49[i];
            case 28:
                return new q49[i];
            default:
                return new r49[i];
        }
    }
}
