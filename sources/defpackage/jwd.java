package defpackage;

import android.os.Parcelable;
public final class jwd implements Parcelable.Creator {
    public final byte a;

    public jwd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jwd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ih0[i];
            case 1:
                return new ko2[i];
            case 2:
                return new tx2[i];
            case 3:
                return new wq6[i];
            case 4:
                return new qh8[i];
            case 5:
                return new b48[i];
            case 6:
                return new e9g[i];
            case 7:
                return new z8g[i];
            case 8:
                return new xq6[i];
            case 9:
                return new rh8[i];
            case 10:
                return new bxd[i];
            case 11:
                return new cxd[i];
            case 12:
                return new kxd[i];
            case 13:
                return new xi8[i];
            case 14:
                return new nxd[i];
            case 15:
                return new yi8[i];
            case 16:
                return new zc5[i];
            case 17:
                return new n3a[i];
            case 18:
                return new eyd[i];
            case 19:
                return new pyd[i];
            case 20:
                return new xyd[i];
            case 21:
                return new izd[i];
            case 22:
                return new y1b[i];
            case 23:
                return new oe9[i];
            case 24:
                return new me9[i];
            case 25:
                return new bmc[i];
            case 26:
                return new b0e[i];
            case 27:
                return new pe9[i];
            case 28:
                return new qe9[i];
            default:
                return new re9[i];
        }
    }
}
