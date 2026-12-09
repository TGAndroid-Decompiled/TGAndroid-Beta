package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class d8f {
    public static void a(tp5 tp5Var) {
        if (tp5Var != null) {
            try {
                sp5 sp5Var = (sp5) tp5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                sp5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
