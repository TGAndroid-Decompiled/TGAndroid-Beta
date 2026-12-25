package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class kge {
    public static u8f a;

    public static pm0 a(Bitmap bitmap) {
        try {
            u8f u8fVar = a;
            rjf.i(u8fVar, "IBitmapDescriptorFactory is not initialized");
            exe exeVar = (exe) u8fVar;
            Parcel R = exeVar.R();
            a8e.b(R, bitmap);
            Parcel Q = exeVar.Q(R, 6);
            hx5 T = m68.T(Q.readStrongBinder());
            Q.recycle();
            return new pm0(T, (byte) 0);
        } catch (RemoteException e) {
            pod.k(e);
            return null;
        }
    }

    public static pm0 b(int i) {
        try {
            u8f u8fVar = a;
            rjf.i(u8fVar, "IBitmapDescriptorFactory is not initialized");
            exe exeVar = (exe) u8fVar;
            Parcel R = exeVar.R();
            R.writeInt(i);
            Parcel Q = exeVar.Q(R, 1);
            hx5 T = m68.T(Q.readStrongBinder());
            Q.recycle();
            return new pm0(T, (byte) 0);
        } catch (RemoteException e) {
            pod.k(e);
            return null;
        }
    }
}
