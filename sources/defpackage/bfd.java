package defpackage;

import android.os.Parcelable;
public final class bfd implements Parcelable.Creator {
    public final byte a;

    public bfd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bfd.createFromParcel(android.os.Parcel):java.lang.Object");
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
                return new a68[i];
            case 5:
                return new qs7[i];
            case 6:
                return new fsf[i];
            case 7:
                return new asf[i];
            case 8:
                return new wg6[i];
            case 9:
                return new b68[i];
            case 10:
                return new ufd[i];
            case 11:
                return new vfd[i];
            case 12:
                return new dgd[i];
            case 13:
                return new i78[i];
            case 14:
                return new hgd[i];
            case 15:
                return new j78[i];
            case 16:
                return new w35[i];
            case 17:
                return new rr9[i];
            case 18:
                return new ahd[i];
            case 19:
                return new lhd[i];
            case 20:
                return new thd[i];
            case 21:
                return new eid[i];
            case 22:
                return new bpa[i];
            case 23:
                return new l29[i];
            case 24:
                return new j29[i];
            case 25:
                return new m7c[i];
            case 26:
                return new xid[i];
            case 27:
                return new m29[i];
            case 28:
                return new n29[i];
            default:
                return new o29[i];
        }
    }
}
