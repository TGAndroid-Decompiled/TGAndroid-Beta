package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class v0e extends s6d {
    public final xid Z() {
        xid s6dVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof xid) {
                s6dVar = (xid) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return s6dVar;
    }

    public final y3f a0(ws7 ws7Var) {
        y3f s6dVar;
        Parcel R = R();
        god.c(R, ws7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof y3f) {
                s6dVar = (y3f) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return s6dVar;
    }

    public final dpe b0() {
        dpe s6dVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = pje.b;
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof dpe) {
                s6dVar = (dpe) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return s6dVar;
    }
}
