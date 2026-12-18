package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class tkf {
    public static void a(kv5 kv5Var) {
        if (kv5Var != null) {
            try {
                jv5 jv5Var = (jv5) kv5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                jv5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
