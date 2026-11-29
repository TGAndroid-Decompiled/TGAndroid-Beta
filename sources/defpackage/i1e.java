package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class i1e extends e7d {
    public final jjd Z() {
        jjd e7dVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof jjd) {
                e7dVar = (jjd) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return e7dVar;
    }

    public final k4f a0(gt7 gt7Var) {
        k4f e7dVar;
        Parcel R = R();
        sod.c(R, gt7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof k4f) {
                e7dVar = (k4f) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return e7dVar;
    }

    public final ppe b0() {
        ppe e7dVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = cke.b;
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof ppe) {
                e7dVar = (ppe) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return e7dVar;
    }
}
