package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class m1e {
    public static mue a;

    public static qt9 a(Bitmap bitmap) {
        try {
            mue mueVar = a;
            n4f.i(mueVar, "IBitmapDescriptorFactory is not initialized");
            vie vieVar = (vie) mueVar;
            Parcel R = vieVar.R();
            rtd.b(R, bitmap);
            Parcel Q = vieVar.Q(R, 6);
            dp5 T = ix7.T(Q.readStrongBinder());
            Q.recycle();
            return new qt9(T);
        } catch (RemoteException e) {
            b8d.j(e);
            return null;
        }
    }

    public static qt9 b(int i) {
        try {
            mue mueVar = a;
            n4f.i(mueVar, "IBitmapDescriptorFactory is not initialized");
            vie vieVar = (vie) mueVar;
            Parcel R = vieVar.R();
            R.writeInt(i);
            Parcel Q = vieVar.Q(R, 1);
            dp5 T = ix7.T(Q.readStrongBinder());
            Q.recycle();
            return new qt9(T);
        } catch (RemoteException e) {
            b8d.j(e);
            return null;
        }
    }
}
