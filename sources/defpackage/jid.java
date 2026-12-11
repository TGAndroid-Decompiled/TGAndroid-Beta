package defpackage;

import android.os.Parcelable;
public final class jid implements Parcelable.Creator {
    public final byte a;

    public jid(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jid.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new vf0[i];
            case 1:
                return new ul2[i];
            case 2:
                return new av2[i];
            case 3:
                return new kj6[i];
            case 4:
                return new f98[i];
            case 5:
                return new xv7[i];
            case 6:
                return new pvf[i];
            case 7:
                return new kvf[i];
            case 8:
                return new lj6[i];
            case 9:
                return new g98[i];
            case 10:
                return new cjd[i];
            case 11:
                return new djd[i];
            case 12:
                return new ljd[i];
            case 13:
                return new na8[i];
            case 14:
                return new pjd[i];
            case 15:
                return new oa8[i];
            case 16:
                return new k65[i];
            case 17:
                return new pu9[i];
            case 18:
                return new ikd[i];
            case 19:
                return new tkd[i];
            case 20:
                return new cld[i];
            case 21:
                return new nld[i];
            case 22:
                return new csa[i];
            case 23:
                return new w59[i];
            case 24:
                return new u59[i];
            case 25:
                return new sac[i];
            case 26:
                return new gmd[i];
            case 27:
                return new x59[i];
            case 28:
                return new y59[i];
            default:
                return new z59[i];
        }
    }
}
