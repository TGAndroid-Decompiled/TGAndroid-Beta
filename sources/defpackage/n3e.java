package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class n3e extends k9d {
    public final pld Z() {
        pld k9dVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof pld) {
                k9dVar = (pld) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return k9dVar;
    }

    public final p6f a0(fv7 fv7Var) {
        p6f k9dVar;
        Parcel R = R();
        yqd.c(R, fv7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof p6f) {
                k9dVar = (p6f) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return k9dVar;
    }

    public final ure b0() {
        ure k9dVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = hme.b;
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof ure) {
                k9dVar = (ure) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return k9dVar;
    }
}
