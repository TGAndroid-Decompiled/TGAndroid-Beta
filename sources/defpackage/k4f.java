package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class k4f {
    public static void a(hn5 hn5Var) {
        if (hn5Var != null) {
            try {
                gn5 gn5Var = (gn5) hn5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                gn5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
