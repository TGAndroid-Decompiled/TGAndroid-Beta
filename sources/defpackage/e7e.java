package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class e7e extends add {
    public final gpd Z() {
        gpd addVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof gpd) {
                addVar = (gpd) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return addVar;
    }

    public final gaf a0(uy7 uy7Var) {
        gaf addVar;
        Parcel R = R();
        oud.c(R, uy7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof gaf) {
                addVar = (gaf) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return addVar;
    }

    public final kve b0() {
        kve addVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = xpe.b;
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof kve) {
                addVar = (kve) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return addVar;
    }
}
