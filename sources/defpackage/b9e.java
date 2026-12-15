package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class b9e extends wed {
    public final drd Z() {
        drd wedVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof drd) {
                wedVar = (drd) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return wedVar;
    }

    public final ccf a0(iz7 iz7Var) {
        ccf wedVar;
        Parcel R = R();
        lwd.c(R, iz7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof ccf) {
                wedVar = (ccf) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return wedVar;
    }

    public final hxe b0() {
        hxe wedVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = ure.b;
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof hxe) {
                wedVar = (hxe) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return wedVar;
    }
}
