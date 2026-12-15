package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class h4e {
    public static hxe a;

    public static el0 a(Bitmap bitmap) {
        try {
            hxe hxeVar = a;
            l7f.i(hxeVar, "IBitmapDescriptorFactory is not initialized");
            qle qleVar = (qle) hxeVar;
            Parcel R = qleVar.R();
            lwd.b(R, bitmap);
            Parcel Q = qleVar.Q(R, 6);
            kr5 T = iz7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            zad.g(e);
            return null;
        }
    }

    public static el0 b(int i) {
        try {
            hxe hxeVar = a;
            l7f.i(hxeVar, "IBitmapDescriptorFactory is not initialized");
            qle qleVar = (qle) hxeVar;
            Parcel R = qleVar.R();
            R.writeInt(i);
            Parcel Q = qleVar.Q(R, 1);
            kr5 T = iz7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            zad.g(e);
            return null;
        }
    }
}
