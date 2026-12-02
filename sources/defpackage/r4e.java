package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class r4e extends nad {
    public final tmd Z() {
        tmd nadVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof tmd) {
                nadVar = (tmd) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return nadVar;
    }

    public final s7f a0(zv7 zv7Var) {
        s7f nadVar;
        Parcel R = R();
        csd.c(R, zv7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof s7f) {
                nadVar = (s7f) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return nadVar;
    }

    public final xse b0() {
        xse nadVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = kne.b;
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof xse) {
                nadVar = (xse) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return nadVar;
    }
}
