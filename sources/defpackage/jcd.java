package defpackage;

import android.os.Parcelable;
public final class jcd implements Parcelable.Creator {
    public final byte a;

    public jcd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jcd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ne0[i];
            case 1:
                return new ek2[i];
            case 2:
                return new ft2[i];
            case 3:
                return new te6[i];
            case 4:
                return new s38[i];
            case 5:
                return new kq7[i];
            case 6:
                return new opf[i];
            case 7:
                return new jpf[i];
            case 8:
                return new ue6[i];
            case 9:
                return new t38[i];
            case 10:
                return new cdd[i];
            case 11:
                return new ddd[i];
            case 12:
                return new ldd[i];
            case 13:
                return new a58[i];
            case 14:
                return new pdd[i];
            case 15:
                return new b58[i];
            case 16:
                return new e25[i];
            case 17:
                return new lp9[i];
            case 18:
                return new ied[i];
            case 19:
                return new ted[i];
            case 20:
                return new bfd[i];
            case 21:
                return new mfd[i];
            case 22:
                return new qma[i];
            case 23:
                return new c09[i];
            case 24:
                return new a09[i];
            case 25:
                return new d5c[i];
            case 26:
                return new fgd[i];
            case 27:
                return new d09[i];
            case 28:
                return new e09[i];
            default:
                return new f09[i];
        }
    }
}
