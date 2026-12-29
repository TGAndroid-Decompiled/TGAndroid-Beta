package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class o4h implements Parcelable.Creator {
    public final byte a;

    public o4h(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4h.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new hw5[i];
            case 1:
                return new og0[i];
            case 2:
                return new kzg[i];
            case 3:
                return new x56[i];
            case 4:
                return new urh[i];
            case 5:
                return new fbh[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new iw5[i];
            case 8:
                return new p4h[i];
            case 9:
                return new rg0[i];
            case 10:
                return new te1[i];
            case 11:
                return new r4h[i];
            case 12:
                return new u4h[i];
            case 13:
                return new weh[i];
            case 14:
                return new hfh[i];
            case 15:
                return new rfh[i];
            case 16:
                return new fgh[i];
            case 17:
                return new rgh[i];
            case 18:
                return new phh[i];
            case 19:
                return new tbh[i];
            case 20:
                return new ubh[i];
            case 21:
                return new zs5[i];
            case 22:
                return new ms6[i];
            case 23:
                return new ua4[i];
            case 24:
                return new qg0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new nih[i];
            case 27:
                return new zih[i];
            case 28:
                return new rjh[i];
            default:
                return new yhh[i];
        }
    }
}
