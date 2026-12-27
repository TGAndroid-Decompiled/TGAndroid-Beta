package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class ig1 extends c4 {
    public final String a;
    public final String b;
    public final dnf c;
    public final k48 d;
    public final boolean e;
    public final boolean f;
    public static final lr6 h = new lr6("CastMediaOptions", null);
    public static final Parcelable.Creator<ig1> CREATOR = new bdf((byte) 28);

    public ig1(String str, String str2, IBinder iBinder, k48 k48Var, boolean z, boolean z2) {
        dnf ebfVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof dnf) {
                ebfVar = (dnf) queryLocalInterface;
            } else {
                ebfVar = new ebf(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = ebfVar;
        this.d = k48Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        dnf dnfVar = this.c;
        if (dnfVar != null) {
            try {
                Parcel T = dnfVar.T(dnfVar.R(), 2);
                cx5 T2 = v68.T(T.readStrongBinder());
                T.recycle();
                if (v68.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", dnf.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        dnf dnfVar = this.c;
        if (dnfVar == null) {
            iBinder = null;
        } else {
            iBinder = dnfVar.b;
        }
        g6h.f(parcel, 4, iBinder);
        g6h.k(parcel, 5, this.d, i);
        g6h.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        g6h.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        g6h.s(parcel, r);
    }
}
