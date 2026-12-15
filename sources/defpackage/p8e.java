package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class p8e extends led {
    public final rqd Z() {
        rqd ledVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof rqd) {
                ledVar = (rqd) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ledVar;
    }

    public final qbf a0(ez7 ez7Var) {
        qbf ledVar;
        Parcel R = R();
        zvd.c(R, ez7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof qbf) {
                ledVar = (qbf) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ledVar;
    }

    public final vwe b0() {
        vwe ledVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = ire.b;
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof vwe) {
                ledVar = (vwe) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ledVar;
    }
}
