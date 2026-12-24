package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class phe {
    public static daf a;

    public static pm0 a(Bitmap bitmap) {
        try {
            daf dafVar = a;
            zkf.i(dafVar, "IBitmapDescriptorFactory is not initialized");
            nye nyeVar = (nye) dafVar;
            Parcel R = nyeVar.R();
            j9e.b(R, bitmap);
            Parcel Q = nyeVar.Q(R, 6);
            lx5 T = a78.T(Q.readStrongBinder());
            Q.recycle();
            return new pm0(T, (byte) 0);
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public static pm0 b(int i) {
        try {
            daf dafVar = a;
            zkf.i(dafVar, "IBitmapDescriptorFactory is not initialized");
            nye nyeVar = (nye) dafVar;
            Parcel R = nyeVar.R();
            R.writeInt(i);
            Parcel Q = nyeVar.Q(R, 1);
            lx5 T = a78.T(Q.readStrongBinder());
            Q.recycle();
            return new pm0(T, (byte) 0);
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }
}
