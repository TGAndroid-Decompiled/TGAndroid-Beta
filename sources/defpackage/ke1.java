package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class ke1 extends c4 {
    public final String a;
    public final String b;
    public final dod c;
    public final xu7 d;
    public final boolean e;
    public final boolean f;
    public static final ui6 h = new ui6("CastMediaOptions", null);
    public static final Parcelable.Creator<ke1> CREATOR = new ydd((byte) 28);

    public ke1(String str, String str2, IBinder iBinder, xu7 xu7Var, boolean z, boolean z2) {
        dod bcdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof dod) {
                bcdVar = (dod) queryLocalInterface;
            } else {
                bcdVar = new bcd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = bcdVar;
        this.d = xu7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        dod dodVar = this.c;
        if (dodVar != null) {
            try {
                Parcel T = dodVar.T(dodVar.R(), 2);
                dp5 T2 = ix7.T(T.readStrongBinder());
                T.recycle();
                if (ix7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", dod.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        dod dodVar = this.c;
        if (dodVar == null) {
            iBinder = null;
        } else {
            iBinder = dodVar.b;
        }
        q6f.f(parcel, 4, iBinder);
        q6f.k(parcel, 5, this.d, i);
        q6f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q6f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        q6f.s(parcel, r);
    }
}
