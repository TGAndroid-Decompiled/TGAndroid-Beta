package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class a0e implements Parcelable.Creator {
    public final byte a;

    public a0e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tzd[i];
            case 1:
                return new m0e[i];
            case 2:
                return new x0e[i];
            case 3:
                return new i1e[i];
            case 4:
                return new ffa[i];
            case 5:
                return new u1e[i];
            case 6:
                return new yrb[i];
            case 7:
                return new jic[i];
            case 8:
                return new g2e[i];
            case 9:
                return new ikc[i];
            case 10:
                return new s2e[i];
            case 11:
                return new d3e[i];
            case 12:
                return new c4e[i];
            case 13:
                return new j50[i];
            case 14:
                return new lxd[i];
            case 15:
                return new qxd[i];
            case 16:
                return new af0[i];
            case 17:
                return new c9e[i];
            case 18:
                return new pd1[i];
            case 19:
                return new Status[i];
            case 20:
                return new i4e[i];
            case 21:
                return new v4e[i];
            case 22:
                return new e5e[i];
            case 23:
                return new p5e[i];
            case 24:
                return new y5e[i];
            case 25:
                return new h6e[i];
            case 26:
                return new r6e[i];
            case 27:
                return new a7e[i];
            case 28:
                return new k7e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
