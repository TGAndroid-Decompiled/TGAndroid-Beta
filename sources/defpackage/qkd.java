package defpackage;

import android.os.Parcelable;
public final class qkd implements Parcelable.Creator {
    public final byte a;

    public qkd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkd.createFromParcel(android.os.Parcel):java.lang.Object");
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
                return new lk6[i];
            case 4:
                return new na8[i];
            case 5:
                return new ax7[i];
            case 6:
                return new vxf[i];
            case 7:
                return new qxf[i];
            case 8:
                return new mk6[i];
            case 9:
                return new oa8[i];
            case 10:
                return new jld[i];
            case 11:
                return new kld[i];
            case 12:
                return new sld[i];
            case 13:
                return new vb8[i];
            case 14:
                return new wld[i];
            case 15:
                return new wb8[i];
            case 16:
                return new f75[i];
            case 17:
                return new cw9[i];
            case 18:
                return new pmd[i];
            case 19:
                return new and[i];
            case 20:
                return new ind[i];
            case 21:
                return new tnd[i];
            case 22:
                return new rta[i];
            case 23:
                return new d79[i];
            case 24:
                return new b79[i];
            case 25:
                return new wcc[i];
            case 26:
                return new mod[i];
            case 27:
                return new e79[i];
            case 28:
                return new f79[i];
            default:
                return new g79[i];
        }
    }
}
