package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class mvg extends o1g {
    public final qdg Z() {
        qdg o1gVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof qdg) {
                o1gVar = (qdg) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return o1gVar;
    }

    public final lyh a0(oz7 oz7Var) {
        lyh o1gVar;
        Parcel R = R();
        yig.c(R, oz7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof lyh) {
                o1gVar = (lyh) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return o1gVar;
    }

    public final qjh b0() {
        qjh o1gVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = deh.b;
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof qjh) {
                o1gVar = (qjh) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return o1gVar;
    }
}
