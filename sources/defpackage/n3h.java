package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class n3h {
    public static yuh a;

    public static tm6 a(Bitmap bitmap) {
        try {
            yuh yuhVar = a;
            z6i.i(yuhVar, "IBitmapDescriptorFactory is not initialized");
            jjh jjhVar = (jjh) yuhVar;
            Parcel R = jjhVar.R();
            hug.b(R, bitmap);
            Parcel Q = jjhVar.Q(R, 6);
            jo5 T = nw7.T(Q.readStrongBinder());
            Q.recycle();
            return new tm6(T);
        } catch (RemoteException e) {
            scg.j(e);
            return null;
        }
    }

    public static tm6 b(int i) {
        try {
            yuh yuhVar = a;
            z6i.i(yuhVar, "IBitmapDescriptorFactory is not initialized");
            jjh jjhVar = (jjh) yuhVar;
            Parcel R = jjhVar.R();
            R.writeInt(i);
            Parcel Q = jjhVar.Q(R, 1);
            jo5 T = nw7.T(Q.readStrongBinder());
            Q.recycle();
            return new tm6(T);
        } catch (RemoteException e) {
            scg.j(e);
            return null;
        }
    }
}
