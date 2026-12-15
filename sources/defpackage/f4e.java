package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class f4e {
    public static fxe a;

    public static el0 a(Bitmap bitmap) {
        try {
            fxe fxeVar = a;
            j7f.i(fxeVar, "IBitmapDescriptorFactory is not initialized");
            ole oleVar = (ole) fxeVar;
            Parcel R = oleVar.R();
            jwd.b(R, bitmap);
            Parcel Q = oleVar.Q(R, 6);
            jr5 T = hz7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            xad.g(e);
            return null;
        }
    }

    public static el0 b(int i) {
        try {
            fxe fxeVar = a;
            j7f.i(fxeVar, "IBitmapDescriptorFactory is not initialized");
            ole oleVar = (ole) fxeVar;
            Parcel R = oleVar.R();
            R.writeInt(i);
            Parcel Q = oleVar.Q(R, 1);
            jr5 T = hz7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            xad.g(e);
            return null;
        }
    }
}
