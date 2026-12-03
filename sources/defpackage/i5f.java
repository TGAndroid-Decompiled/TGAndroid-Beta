package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class i5f {
    public static void a(ao5 ao5Var) {
        if (ao5Var != null) {
            try {
                zn5 zn5Var = (zn5) ao5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                zn5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
