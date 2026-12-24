package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class j7e {
    public static r0f a;

    public static dl0 a(Bitmap bitmap) {
        try {
            r0f r0fVar = a;
            saf.i(r0fVar, "IBitmapDescriptorFactory is not initialized");
            bpe bpeVar = (bpe) r0fVar;
            Parcel R = bpeVar.R();
            xzd.b(R, bitmap);
            Parcel Q = bpeVar.Q(R, 6);
            xr5 T = o08.T(Q.readStrongBinder());
            Q.recycle();
            return new dl0(T, (byte) 0);
        } catch (RemoteException e) {
            hed.f(e);
            return null;
        }
    }

    public static dl0 b(int i) {
        try {
            r0f r0fVar = a;
            saf.i(r0fVar, "IBitmapDescriptorFactory is not initialized");
            bpe bpeVar = (bpe) r0fVar;
            Parcel R = bpeVar.R();
            R.writeInt(i);
            Parcel Q = bpeVar.Q(R, 1);
            xr5 T = o08.T(Q.readStrongBinder());
            Q.recycle();
            return new dl0(T, (byte) 0);
        } catch (RemoteException e) {
            hed.f(e);
            return null;
        }
    }
}
