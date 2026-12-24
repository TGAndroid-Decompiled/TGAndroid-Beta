package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class lce extends iid {
    public final nud Z() {
        nud iidVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof nud) {
                iidVar = (nud) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return iidVar;
    }

    public final nff a0(o08 o08Var) {
        nff iidVar;
        Parcel R = R();
        xzd.c(R, o08Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof nff) {
                iidVar = (nff) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return iidVar;
    }

    public final r0f b0() {
        r0f iidVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = eve.b;
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof r0f) {
                iidVar = (r0f) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return iidVar;
    }
}
