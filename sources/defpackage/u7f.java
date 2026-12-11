package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class u7f {
    public static void a(sp5 sp5Var) {
        if (sp5Var != null) {
            try {
                rp5 rp5Var = (rp5) sp5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                rp5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
