package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class gnf {
    public static void a(rw5 rw5Var) {
        if (rw5Var != null) {
            try {
                qw5 qw5Var = (qw5) rw5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                qw5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
