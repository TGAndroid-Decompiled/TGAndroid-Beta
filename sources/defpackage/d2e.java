package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class d2e {
    public static cve a;

    public static el0 a(Bitmap bitmap) {
        try {
            cve cveVar = a;
            f5f.i(cveVar, "IBitmapDescriptorFactory is not initialized");
            mje mjeVar = (mje) cveVar;
            Parcel R = mjeVar.R();
            iud.b(R, bitmap);
            Parcel Q = mjeVar.Q(R, 6);
            mq5 T = hy7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            t8d.j(e);
            return null;
        }
    }

    public static el0 b(int i) {
        try {
            cve cveVar = a;
            f5f.i(cveVar, "IBitmapDescriptorFactory is not initialized");
            mje mjeVar = (mje) cveVar;
            Parcel R = mjeVar.R();
            R.writeInt(i);
            Parcel Q = mjeVar.Q(R, 1);
            mq5 T = hy7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            t8d.j(e);
            return null;
        }
    }
}
