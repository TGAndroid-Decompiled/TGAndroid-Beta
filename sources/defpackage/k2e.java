package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class k2e {
    public static kve a;

    public static dl0 a(Bitmap bitmap) {
        try {
            kve kveVar = a;
            o5f.i(kveVar, "IBitmapDescriptorFactory is not initialized");
            tje tjeVar = (tje) kveVar;
            Parcel R = tjeVar.R();
            oud.b(R, bitmap);
            Parcel Q = tjeVar.Q(R, 6);
            nq5 T = uy7.T(Q.readStrongBinder());
            Q.recycle();
            return new dl0(T, (byte) 0);
        } catch (RemoteException e) {
            c9d.j(e);
            return null;
        }
    }

    public static dl0 b(int i) {
        try {
            kve kveVar = a;
            o5f.i(kveVar, "IBitmapDescriptorFactory is not initialized");
            tje tjeVar = (tje) kveVar;
            Parcel R = tjeVar.R();
            R.writeInt(i);
            Parcel Q = tjeVar.Q(R, 1);
            nq5 T = uy7.T(Q.readStrongBinder());
            Q.recycle();
            return new dl0(T, (byte) 0);
        } catch (RemoteException e) {
            c9d.j(e);
            return null;
        }
    }
}
