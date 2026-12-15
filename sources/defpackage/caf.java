package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class caf {
    public static void a(sq5 sq5Var) {
        if (sq5Var != null) {
            try {
                rq5 rq5Var = (rq5) sq5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                rq5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
