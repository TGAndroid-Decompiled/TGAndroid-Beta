package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class ld1 extends c4 {
    public final String a;
    public final String b;
    public final sid c;
    public final kq7 d;
    public final boolean e;
    public final boolean f;
    public static final mf6 h = new mf6("CastMediaOptions", null);
    public static final Parcelable.Creator<ld1> CREATOR = new p8d((byte) 28);

    public ld1(String str, String str2, IBinder iBinder, kq7 kq7Var, boolean z, boolean z2) {
        sid s6dVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof sid) {
                s6dVar = (sid) queryLocalInterface;
            } else {
                s6dVar = new s6d(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = s6dVar;
        this.d = kq7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        sid sidVar = this.c;
        if (sidVar != null) {
            try {
                Parcel T = sidVar.T(sidVar.R(), 2);
                zl5 T2 = ws7.T(T.readStrongBinder());
                T.recycle();
                if (ws7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", sid.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        sid sidVar = this.c;
        if (sidVar == null) {
            iBinder = null;
        } else {
            iBinder = sidVar.b;
        }
        a1f.f(parcel, 4, iBinder);
        a1f.k(parcel, 5, this.d, i);
        a1f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        a1f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        a1f.s(parcel, r);
    }
}
