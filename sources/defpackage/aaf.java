package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class aaf {
    public static void a(qq5 qq5Var) {
        if (qq5Var != null) {
            try {
                pq5 pq5Var = (pq5) qq5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                pq5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
