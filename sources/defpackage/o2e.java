package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class o2e extends k8d {
    public final pkd Z() {
        pkd k8dVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof pkd) {
                k8dVar = (pkd) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return k8dVar;
    }

    public final q5f a0(eu7 eu7Var) {
        q5f k8dVar;
        Parcel R = R();
        ypd.c(R, eu7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof q5f) {
                k8dVar = (q5f) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return k8dVar;
    }

    public final vqe b0() {
        vqe k8dVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = ile.b;
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof vqe) {
                k8dVar = (vqe) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return k8dVar;
    }
}
