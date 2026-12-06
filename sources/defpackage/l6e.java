package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class l6e extends hcd {
    public final nod Z() {
        nod hcdVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof nod) {
                hcdVar = (nod) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return hcdVar;
    }

    public final m9f a0(px7 px7Var) {
        m9f hcdVar;
        Parcel R = R();
        wtd.c(R, px7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof m9f) {
                hcdVar = (m9f) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return hcdVar;
    }

    public final rue b0() {
        rue hcdVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = epe.b;
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof rue) {
                hcdVar = (rue) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return hcdVar;
    }
}
