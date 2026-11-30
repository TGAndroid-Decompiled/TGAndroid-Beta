package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class txd {
    public static vqe a;

    public static rq9 a(Bitmap bitmap) {
        try {
            vqe vqeVar = a;
            r0f.i(vqeVar, "IBitmapDescriptorFactory is not initialized");
            efe efeVar = (efe) vqeVar;
            Parcel R = efeVar.R();
            ypd.b(R, bitmap);
            Parcel Q = efeVar.Q(R, 6);
            dn5 T = eu7.T(Q.readStrongBinder());
            Q.recycle();
            return new rq9(T);
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public static rq9 b(int i) {
        try {
            vqe vqeVar = a;
            r0f.i(vqeVar, "IBitmapDescriptorFactory is not initialized");
            efe efeVar = (efe) vqeVar;
            Parcel R = efeVar.R();
            R.writeInt(i);
            Parcel Q = efeVar.Q(R, 1);
            dn5 T = eu7.T(Q.readStrongBinder());
            Q.recycle();
            return new rq9(T);
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }
}
