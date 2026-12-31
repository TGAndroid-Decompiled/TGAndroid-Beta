package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class v6h extends ycg {
    public final zog Z() {
        zog ycgVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof zog) {
                ycgVar = (zog) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ycgVar;
    }

    public final t9i a0(nw7 nw7Var) {
        t9i ycgVar;
        Parcel R = R();
        hug.c(R, nw7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof t9i) {
                ycgVar = (t9i) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ycgVar;
    }

    public final yuh b0() {
        yuh ycgVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = lph.b;
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof yuh) {
                ycgVar = (yuh) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return ycgVar;
    }
}
