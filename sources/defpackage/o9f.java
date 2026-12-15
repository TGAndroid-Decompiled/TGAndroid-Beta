package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class o9f {
    public static void a(nq5 nq5Var) {
        if (nq5Var != null) {
            try {
                mq5 mq5Var = (mq5) nq5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                mq5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
