package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class d7f {
    public static void a(jo5 jo5Var) {
        if (jo5Var != null) {
            try {
                io5 io5Var = (io5) jo5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                io5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
