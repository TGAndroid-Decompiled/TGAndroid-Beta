package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class h4f {
    public static void a(gn5 gn5Var) {
        if (gn5Var != null) {
            try {
                fn5 fn5Var = (fn5) gn5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                fn5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
