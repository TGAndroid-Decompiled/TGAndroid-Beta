package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class q3e extends n9d {
    public final sld Z() {
        sld n9dVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof sld) {
                n9dVar = (sld) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return n9dVar;
    }

    public final s6f a0(iv7 iv7Var) {
        s6f n9dVar;
        Parcel R = R();
        brd.c(R, iv7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof s6f) {
                n9dVar = (s6f) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return n9dVar;
    }

    public final xre b0() {
        xre n9dVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = kme.b;
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof xre) {
                n9dVar = (xre) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return n9dVar;
    }
}
