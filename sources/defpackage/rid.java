package defpackage;

import android.os.Parcelable;
public final class rid implements Parcelable.Creator {
    public final byte a;

    public rid(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rid.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new vf0[i];
            case 1:
                return new ul2[i];
            case 2:
                return new bv2[i];
            case 3:
                return new lj6[i];
            case 4:
                return new p98[i];
            case 5:
                return new jw7[i];
            case 6:
                return new xvf[i];
            case 7:
                return new svf[i];
            case 8:
                return new mj6[i];
            case 9:
                return new q98[i];
            case 10:
                return new kjd[i];
            case 11:
                return new ljd[i];
            case 12:
                return new tjd[i];
            case 13:
                return new wa8[i];
            case 14:
                return new xjd[i];
            case 15:
                return new xa8[i];
            case 16:
                return new k65[i];
            case 17:
                return new yu9[i];
            case 18:
                return new qkd[i];
            case 19:
                return new bld[i];
            case 20:
                return new jld[i];
            case 21:
                return new uld[i];
            case 22:
                return new ksa[i];
            case 23:
                return new g69[i];
            case 24:
                return new e69[i];
            case 25:
                return new yac[i];
            case 26:
                return new nmd[i];
            case 27:
                return new h69[i];
            case 28:
                return new i69[i];
            default:
                return new j69[i];
        }
    }
}
