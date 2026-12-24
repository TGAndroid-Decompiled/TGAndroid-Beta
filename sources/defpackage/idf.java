package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class idf {
    public static void a(dr5 dr5Var) {
        if (dr5Var != null) {
            try {
                cr5 cr5Var = (cr5) dr5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                cr5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
