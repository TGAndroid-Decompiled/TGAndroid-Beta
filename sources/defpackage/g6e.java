package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class g6e extends bcd {
    public final iod Z() {
        iod bcdVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof iod) {
                bcdVar = (iod) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return bcdVar;
    }

    public final h9f a0(ix7 ix7Var) {
        h9f bcdVar;
        Parcel R = R();
        rtd.c(R, ix7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof h9f) {
                bcdVar = (h9f) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return bcdVar;
    }

    public final mue b0() {
        mue bcdVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = yoe.b;
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof mue) {
                bcdVar = (mue) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return bcdVar;
    }
}
