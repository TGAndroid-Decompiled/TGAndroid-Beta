package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class r1e {
    public static rue a;

    public static yk0 a(Bitmap bitmap) {
        try {
            rue rueVar = a;
            r4f.i(rueVar, "IBitmapDescriptorFactory is not initialized");
            aje ajeVar = (aje) rueVar;
            Parcel R = ajeVar.R();
            wtd.b(R, bitmap);
            Parcel Q = ajeVar.Q(R, 6);
            jp5 T = px7.T(Q.readStrongBinder());
            Q.recycle();
            return new yk0(T, (byte) 0);
        } catch (RemoteException e) {
            i8d.j(e);
            return null;
        }
    }

    public static yk0 b(int i) {
        try {
            rue rueVar = a;
            r4f.i(rueVar, "IBitmapDescriptorFactory is not initialized");
            aje ajeVar = (aje) rueVar;
            Parcel R = ajeVar.R();
            R.writeInt(i);
            Parcel Q = ajeVar.Q(R, 1);
            jp5 T = px7.T(Q.readStrongBinder());
            Q.recycle();
            return new yk0(T, (byte) 0);
        } catch (RemoteException e) {
            i8d.j(e);
            return null;
        }
    }
}
