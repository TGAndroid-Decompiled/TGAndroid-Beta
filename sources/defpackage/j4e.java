package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class j4e {
    public static jxe a;

    public static el0 a(Bitmap bitmap) {
        try {
            jxe jxeVar = a;
            n7f.i(jxeVar, "IBitmapDescriptorFactory is not initialized");
            sle sleVar = (sle) jxeVar;
            Parcel R = sleVar.R();
            nwd.b(R, bitmap);
            Parcel Q = sleVar.Q(R, 6);
            mr5 T = kz7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            bbd.g(e);
            return null;
        }
    }

    public static el0 b(int i) {
        try {
            jxe jxeVar = a;
            n7f.i(jxeVar, "IBitmapDescriptorFactory is not initialized");
            sle sleVar = (sle) jxeVar;
            Parcel R = sleVar.R();
            R.writeInt(i);
            Parcel Q = sleVar.Q(R, 1);
            mr5 T = kz7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            bbd.g(e);
            return null;
        }
    }
}
