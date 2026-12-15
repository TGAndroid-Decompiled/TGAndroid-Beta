package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class d9e extends yed {
    public final frd Z() {
        frd yedVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof frd) {
                yedVar = (frd) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return yedVar;
    }

    public final ecf a0(kz7 kz7Var) {
        ecf yedVar;
        Parcel R = R();
        nwd.c(R, kz7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof ecf) {
                yedVar = (ecf) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return yedVar;
    }

    public final jxe b0() {
        jxe yedVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = wre.b;
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof jxe) {
                yedVar = (jxe) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return yedVar;
    }
}
