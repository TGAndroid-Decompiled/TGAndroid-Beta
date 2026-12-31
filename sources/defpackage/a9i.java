package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class a9i {
    public static void a(pn5 pn5Var) {
        if (pn5Var != null) {
            try {
                on5 on5Var = (on5) pn5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                on5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
