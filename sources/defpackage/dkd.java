package defpackage;

import android.os.Parcelable;
public final class dkd implements Parcelable.Creator {
    public final byte a;

    public dkd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkd.createFromParcel(android.os.Parcel):java.lang.Object");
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
                return new gk6[i];
            case 4:
                return new ha8[i];
            case 5:
                return new uw7[i];
            case 6:
                return new hxf[i];
            case 7:
                return new cxf[i];
            case 8:
                return new hk6[i];
            case 9:
                return new ia8[i];
            case 10:
                return new wkd[i];
            case 11:
                return new xkd[i];
            case 12:
                return new fld[i];
            case 13:
                return new pb8[i];
            case 14:
                return new jld[i];
            case 15:
                return new qb8[i];
            case 16:
                return new a75[i];
            case 17:
                return new wv9[i];
            case 18:
                return new cmd[i];
            case 19:
                return new nmd[i];
            case 20:
                return new vmd[i];
            case 21:
                return new gnd[i];
            case 22:
                return new lta[i];
            case 23:
                return new x69[i];
            case 24:
                return new v69[i];
            case 25:
                return new lcc[i];
            case 26:
                return new znd[i];
            case 27:
                return new y69[i];
            case 28:
                return new z69[i];
            default:
                return new a79[i];
        }
    }
}
