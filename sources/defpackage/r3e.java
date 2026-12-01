package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class r3e extends o9d {
    public final tld Z() {
        tld o9dVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof tld) {
                o9dVar = (tld) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return o9dVar;
    }

    public final t6f a0(jv7 jv7Var) {
        t6f o9dVar;
        Parcel R = R();
        crd.c(R, jv7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof t6f) {
                o9dVar = (t6f) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return o9dVar;
    }

    public final yre b0() {
        yre o9dVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = lme.b;
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof yre) {
                o9dVar = (yre) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return o9dVar;
    }
}
