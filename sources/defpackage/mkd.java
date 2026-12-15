package defpackage;

import android.os.Parcelable;
public final class mkd implements Parcelable.Creator {
    public final byte a;

    public mkd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mkd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wf0[i];
            case 1:
                return new gm2[i];
            case 2:
                return new mv2[i];
            case 3:
                return new ik6[i];
            case 4:
                return new ka8[i];
            case 5:
                return new xw7[i];
            case 6:
                return new rxf[i];
            case 7:
                return new mxf[i];
            case 8:
                return new jk6[i];
            case 9:
                return new la8[i];
            case 10:
                return new fld[i];
            case 11:
                return new gld[i];
            case 12:
                return new old[i];
            case 13:
                return new sb8[i];
            case 14:
                return new sld[i];
            case 15:
                return new tb8[i];
            case 16:
                return new c75[i];
            case 17:
                return new zv9[i];
            case 18:
                return new lmd[i];
            case 19:
                return new wmd[i];
            case 20:
                return new end[i];
            case 21:
                return new pnd[i];
            case 22:
                return new ota[i];
            case 23:
                return new a79[i];
            case 24:
                return new y69[i];
            case 25:
                return new scc[i];
            case 26:
                return new iod[i];
            case 27:
                return new b79[i];
            case 28:
                return new c79[i];
            default:
                return new d79[i];
        }
    }
}
