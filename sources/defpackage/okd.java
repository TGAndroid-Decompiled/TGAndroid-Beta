package defpackage;

import android.os.Parcelable;
public final class okd implements Parcelable.Creator {
    public final byte a;

    public okd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.okd.createFromParcel(android.os.Parcel):java.lang.Object");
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
                return new jk6[i];
            case 4:
                return new la8[i];
            case 5:
                return new yw7[i];
            case 6:
                return new txf[i];
            case 7:
                return new oxf[i];
            case 8:
                return new kk6[i];
            case 9:
                return new ma8[i];
            case 10:
                return new hld[i];
            case 11:
                return new ild[i];
            case 12:
                return new qld[i];
            case 13:
                return new tb8[i];
            case 14:
                return new uld[i];
            case 15:
                return new ub8[i];
            case 16:
                return new d75[i];
            case 17:
                return new aw9[i];
            case 18:
                return new nmd[i];
            case 19:
                return new ymd[i];
            case 20:
                return new gnd[i];
            case 21:
                return new rnd[i];
            case 22:
                return new pta[i];
            case 23:
                return new b79[i];
            case 24:
                return new z69[i];
            case 25:
                return new ucc[i];
            case 26:
                return new kod[i];
            case 27:
                return new c79[i];
            case 28:
                return new d79[i];
            default:
                return new e79[i];
        }
    }
}
