package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class gre implements Parcelable.Creator {
    public final byte a;

    public gre(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gre.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new d26[i];
            case 1:
                return new kh0[i];
            case 2:
                return new dme[i];
            case 3:
                return new cc6[i];
            case 4:
                return new nef[i];
            case 5:
                return new xxe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new e26[i];
            case 8:
                return new hre[i];
            case 9:
                return new nh0[i];
            case 10:
                return new hg1[i];
            case 11:
                return new jre[i];
            case 12:
                return new mre[i];
            case 13:
                return new o1f[i];
            case 14:
                return new a2f[i];
            case 15:
                return new k2f[i];
            case 16:
                return new y2f[i];
            case 17:
                return new k3f[i];
            case 18:
                return new i4f[i];
            case 19:
                return new lye[i];
            case 20:
                return new mye[i];
            case 21:
                return new vy5[i];
            case 22:
                return new ky6[i];
            case 23:
                return new pe4[i];
            case 24:
                return new mh0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new g5f[i];
            case 27:
                return new s5f[i];
            case 28:
                return new k6f[i];
            default:
                return new r4f[i];
        }
    }
}
