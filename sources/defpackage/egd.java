package defpackage;

import android.os.Parcelable;
public final class egd implements Parcelable.Creator {
    public final byte a;

    public egd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.egd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kf0[i];
            case 1:
                return new ll2[i];
            case 2:
                return new ru2[i];
            case 3:
                return new qh6[i];
            case 4:
                return new u68[i];
            case 5:
                return new kt7[i];
            case 6:
                return new jtf[i];
            case 7:
                return new etf[i];
            case 8:
                return new rh6[i];
            case 9:
                return new v68[i];
            case 10:
                return new xgd[i];
            case 11:
                return new ygd[i];
            case 12:
                return new ghd[i];
            case 13:
                return new c88[i];
            case 14:
                return new khd[i];
            case 15:
                return new d88[i];
            case 16:
                return new r45[i];
            case 17:
                return new ms9[i];
            case 18:
                return new did[i];
            case 19:
                return new oid[i];
            case 20:
                return new wid[i];
            case 21:
                return new hjd[i];
            case 22:
                return new upa[i];
            case 23:
                return new g39[i];
            case 24:
                return new e39[i];
            case 25:
                return new k8c[i];
            case 26:
                return new akd[i];
            case 27:
                return new h39[i];
            case 28:
                return new i39[i];
            default:
                return new j39[i];
        }
    }
}
