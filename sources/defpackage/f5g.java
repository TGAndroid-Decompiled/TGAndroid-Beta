package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class f5g extends ebf {
    public final inf Z() {
        inf ebfVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof inf) {
                ebfVar = (inf) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ebfVar;
    }

    public final e8h a0(v68 v68Var) {
        e8h ebfVar;
        Parcel R = R();
        qsf.c(R, v68Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof e8h) {
                ebfVar = (e8h) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ebfVar;
    }

    public final jtg b0() {
        jtg ebfVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = wng.b;
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof jtg) {
                ebfVar = (jtg) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ebfVar;
    }
}
