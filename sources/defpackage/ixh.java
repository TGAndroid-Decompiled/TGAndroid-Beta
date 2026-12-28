package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class ixh {
    public static void a(tq5 tq5Var) {
        if (tq5Var != null) {
            try {
                sq5 sq5Var = (sq5) tq5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                sq5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
