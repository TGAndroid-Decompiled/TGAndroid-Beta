package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class ke1 extends c4 {
    public final String a;
    public final String b;
    public final ejd c;
    public final uq7 d;
    public final boolean e;
    public final boolean f;
    public static final hg6 h = new hg6("CastMediaOptions", null);
    public static final Parcelable.Creator<ke1> CREATOR = new b9d((byte) 28);

    public ke1(String str, String str2, IBinder iBinder, uq7 uq7Var, boolean z, boolean z2) {
        ejd e7dVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof ejd) {
                e7dVar = (ejd) queryLocalInterface;
            } else {
                e7dVar = new e7d(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = e7dVar;
        this.d = uq7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        ejd ejdVar = this.c;
        if (ejdVar != null) {
            try {
                Parcel T = ejdVar.T(ejdVar.R(), 2);
                um5 T2 = gt7.T(T.readStrongBinder());
                T.recycle();
                if (gt7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", ejd.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        ejd ejdVar = this.c;
        if (ejdVar == null) {
            iBinder = null;
        } else {
            iBinder = ejdVar.b;
        }
        m1f.f(parcel, 4, iBinder);
        m1f.k(parcel, 5, this.d, i);
        m1f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m1f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        m1f.s(parcel, r);
    }
}
