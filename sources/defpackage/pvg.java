package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class pvg implements Parcelable.Creator {
    public final byte a;

    public pvg(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pvg.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ivg[i];
            case 1:
                return new bwg[i];
            case 2:
                return new mwg[i];
            case 3:
                return new xwg[i];
            case 4:
                return new hka[i];
            case 5:
                return new jxg[i];
            case 6:
                return new qke[i];
            case 7:
                return new icf[i];
            case 8:
                return new vxg[i];
            case 9:
                return new bff[i];
            case 10:
                return new iyg[i];
            case 11:
                return new tyg[i];
            case 12:
                return new qzg[i];
            case 13:
                return new b70[i];
            case 14:
                return new atg[i];
            case 15:
                return new etg[i];
            case 16:
                return new pg0[i];
            case 17:
                return new q4h[i];
            case 18:
                return new se1[i];
            case 19:
                return new Status[i];
            case 20:
                return new wzg[i];
            case 21:
                return new j0h[i];
            case 22:
                return new s0h[i];
            case 23:
                return new d1h[i];
            case 24:
                return new m1h[i];
            case 25:
                return new v1h[i];
            case 26:
                return new f2h[i];
            case 27:
                return new o2h[i];
            case 28:
                return new y2h[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
