package defpackage;

import android.os.Parcelable;
public final class bed implements Parcelable.Creator {
    public final byte a;

    public bed(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bed.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ne0[i];
            case 1:
                return new fk2[i];
            case 2:
                return new gt2[i];
            case 3:
                return new yf6[i];
            case 4:
                return new z48[i];
            case 5:
                return new rr7[i];
            case 6:
                return new grf[i];
            case 7:
                return new brf[i];
            case 8:
                return new zf6[i];
            case 9:
                return new a58[i];
            case 10:
                return new ued[i];
            case 11:
                return new ved[i];
            case 12:
                return new dfd[i];
            case 13:
                return new i68[i];
            case 14:
                return new hfd[i];
            case 15:
                return new j68[i];
            case 16:
                return new z25[i];
            case 17:
                return new sq9[i];
            case 18:
                return new agd[i];
            case 19:
                return new lgd[i];
            case 20:
                return new tgd[i];
            case 21:
                return new ehd[i];
            case 22:
                return new xna[i];
            case 23:
                return new l19[i];
            case 24:
                return new j19[i];
            case 25:
                return new k6c[i];
            case 26:
                return new xhd[i];
            case 27:
                return new m19[i];
            case 28:
                return new n19[i];
            default:
                return new o19[i];
        }
    }
}
