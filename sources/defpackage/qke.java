package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class qke extends pqd {
    public final s2e Z() {
        s2e pqdVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof s2e) {
                pqdVar = (s2e) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return pqdVar;
    }

    public final onf a0(m68 m68Var) {
        onf pqdVar;
        Parcel R = R();
        a8e.c(R, m68Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof onf) {
                pqdVar = (onf) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return pqdVar;
    }

    public final u8f b0() {
        u8f pqdVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = h3f.b;
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof u8f) {
                pqdVar = (u8f) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return pqdVar;
    }
}
