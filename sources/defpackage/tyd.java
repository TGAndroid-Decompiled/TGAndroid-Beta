package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class tyd {
    public static ure a;

    public static qr9 a(Bitmap bitmap) {
        try {
            ure ureVar = a;
            t1f.i(ureVar, "IBitmapDescriptorFactory is not initialized");
            dge dgeVar = (dge) ureVar;
            Parcel R = dgeVar.R();
            yqd.b(R, bitmap);
            Parcel Q = dgeVar.Q(R, 6);
            ao5 T = fv7.T(Q.readStrongBinder());
            Q.recycle();
            return new qr9(T);
        } catch (RemoteException e) {
            p5d.k(e);
            return null;
        }
    }

    public static qr9 b(int i) {
        try {
            ure ureVar = a;
            t1f.i(ureVar, "IBitmapDescriptorFactory is not initialized");
            dge dgeVar = (dge) ureVar;
            Parcel R = dgeVar.R();
            R.writeInt(i);
            Parcel Q = dgeVar.Q(R, 1);
            ao5 T = fv7.T(Q.readStrongBinder());
            Q.recycle();
            return new qr9(T);
        } catch (RemoteException e) {
            p5d.k(e);
            return null;
        }
    }
}
