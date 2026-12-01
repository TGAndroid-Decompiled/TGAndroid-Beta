package defpackage;

import android.os.Parcelable;
public final class efd implements Parcelable.Creator {
    public final byte a;

    public efd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.efd.createFromParcel(android.os.Parcel):java.lang.Object");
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
                return new wg6[i];
            case 4:
                return new c68[i];
            case 5:
                return new ts7[i];
            case 6:
                return new isf[i];
            case 7:
                return new dsf[i];
            case 8:
                return new xg6[i];
            case 9:
                return new d68[i];
            case 10:
                return new xfd[i];
            case 11:
                return new yfd[i];
            case 12:
                return new ggd[i];
            case 13:
                return new l78[i];
            case 14:
                return new kgd[i];
            case 15:
                return new m78[i];
            case 16:
                return new x35[i];
            case 17:
                return new ur9[i];
            case 18:
                return new dhd[i];
            case 19:
                return new ohd[i];
            case 20:
                return new whd[i];
            case 21:
                return new hid[i];
            case 22:
                return new epa[i];
            case 23:
                return new o29[i];
            case 24:
                return new m29[i];
            case 25:
                return new p7c[i];
            case 26:
                return new ajd[i];
            case 27:
                return new p29[i];
            case 28:
                return new q29[i];
            default:
                return new r29[i];
        }
    }
}
