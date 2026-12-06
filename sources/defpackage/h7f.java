package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class h7f {
    public static void a(po5 po5Var) {
        if (po5Var != null) {
            try {
                oo5 oo5Var = (oo5) po5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                oo5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
