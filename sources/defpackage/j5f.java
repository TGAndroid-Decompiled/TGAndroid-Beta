package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class j5f {
    public static void a(bo5 bo5Var) {
        if (bo5Var != null) {
            try {
                ao5 ao5Var = (ao5) bo5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                ao5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
