package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class gwd {
    public static ppe a;

    public static tp9 a(Bitmap bitmap) {
        try {
            ppe ppeVar = a;
            hze.i(ppeVar, "IBitmapDescriptorFactory is not initialized");
            yde ydeVar = (yde) ppeVar;
            Parcel R = ydeVar.R();
            sod.b(R, bitmap);
            Parcel Q = ydeVar.Q(R, 6);
            um5 T = gt7.T(Q.readStrongBinder());
            Q.recycle();
            return new tp9(T);
        } catch (RemoteException e) {
            w3d.k(e);
            return null;
        }
    }

    public static tp9 b(int i) {
        try {
            ppe ppeVar = a;
            hze.i(ppeVar, "IBitmapDescriptorFactory is not initialized");
            yde ydeVar = (yde) ppeVar;
            Parcel R = ydeVar.R();
            R.writeInt(i);
            Parcel Q = ydeVar.Q(R, 1);
            um5 T = gt7.T(Q.readStrongBinder());
            Q.recycle();
            return new tp9(T);
        } catch (RemoteException e) {
            w3d.k(e);
            return null;
        }
    }
}
