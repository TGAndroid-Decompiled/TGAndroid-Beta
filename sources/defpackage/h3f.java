package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class h3f {
    public static void a(jm5 jm5Var) {
        if (jm5Var != null) {
            try {
                im5 im5Var = (im5) jm5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                im5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
