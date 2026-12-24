package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class og1 extends c4 {
    public final String a;
    public final String b;
    public final w3e c;
    public final p48 d;
    public final boolean e;
    public final boolean f;
    public static final sr6 h = new sr6("CastMediaOptions", null);
    public static final Parcelable.Creator<og1> CREATOR = new vtd((byte) 28);

    public og1(String str, String str2, IBinder iBinder, p48 p48Var, boolean z, boolean z2) {
        w3e yrdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof w3e) {
                yrdVar = (w3e) queryLocalInterface;
            } else {
                yrdVar = new yrd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = yrdVar;
        this.d = p48Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        w3e w3eVar = this.c;
        if (w3eVar != null) {
            try {
                Parcel T = w3eVar.T(w3eVar.R(), 2);
                lx5 T2 = a78.T(T.readStrongBinder());
                T.recycle();
                if (a78.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", w3e.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        w3e w3eVar = this.c;
        if (w3eVar == null) {
            iBinder = null;
        } else {
            iBinder = w3eVar.b;
        }
        umf.f(parcel, 4, iBinder);
        umf.k(parcel, 5, this.d, i);
        umf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        umf.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        umf.s(parcel, r);
    }
}
