package defpackage;

import android.os.Parcelable;
public final class ffd implements Parcelable.Creator {
    public final byte a;

    public ffd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ffd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xe0[i];
            case 1:
                return new yk2[i];
            case 2:
                return new zt2[i];
            case 3:
                return new vg6[i];
            case 4:
                return new e68[i];
            case 5:
                return new us7[i];
            case 6:
                return new jsf[i];
            case 7:
                return new esf[i];
            case 8:
                return new wg6[i];
            case 9:
                return new f68[i];
            case 10:
                return new yfd[i];
            case 11:
                return new zfd[i];
            case 12:
                return new hgd[i];
            case 13:
                return new m78[i];
            case 14:
                return new lgd[i];
            case 15:
                return new n78[i];
            case 16:
                return new w35[i];
            case 17:
                return new wr9[i];
            case 18:
                return new ehd[i];
            case 19:
                return new phd[i];
            case 20:
                return new xhd[i];
            case 21:
                return new iid[i];
            case 22:
                return new fpa[i];
            case 23:
                return new p29[i];
            case 24:
                return new n29[i];
            case 25:
                return new r7c[i];
            case 26:
                return new bjd[i];
            case 27:
                return new q29[i];
            case 28:
                return new r29[i];
            default:
                return new s29[i];
        }
    }
}
