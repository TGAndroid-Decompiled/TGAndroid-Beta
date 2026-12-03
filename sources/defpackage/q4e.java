package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class q4e extends mad {
    public final smd Z() {
        smd madVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof smd) {
                madVar = (smd) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return madVar;
    }

    public final r7f a0(zv7 zv7Var) {
        r7f madVar;
        Parcel R = R();
        bsd.c(R, zv7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof r7f) {
                madVar = (r7f) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return madVar;
    }

    public final wse b0() {
        wse madVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = jne.b;
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof wse) {
                madVar = (wse) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return madVar;
    }
}
