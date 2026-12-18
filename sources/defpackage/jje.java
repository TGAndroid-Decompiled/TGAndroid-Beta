package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class jje extends kpd {
    public final n1e Z() {
        n1e kpdVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof n1e) {
                kpdVar = (n1e) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return kpdVar;
    }

    public final kmf a0(l58 l58Var) {
        kmf kpdVar;
        Parcel R = R();
        u6e.c(R, l58Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof kmf) {
                kpdVar = (kmf) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return kpdVar;
    }

    public final q7f b0() {
        q7f kpdVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = c2f.b;
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof q7f) {
                kpdVar = (q7f) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return kpdVar;
    }
}
