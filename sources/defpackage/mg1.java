package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class mg1 extends c4 {
    public final String a;
    public final String b;
    public final n2e c;
    public final b48 d;
    public final boolean e;
    public final boolean f;
    public static final pr6 h = new pr6("CastMediaOptions", null);
    public static final Parcelable.Creator<mg1> CREATOR = new msd((byte) 28);

    public mg1(String str, String str2, IBinder iBinder, b48 b48Var, boolean z, boolean z2) {
        n2e pqdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof n2e) {
                pqdVar = (n2e) queryLocalInterface;
            } else {
                pqdVar = new pqd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = pqdVar;
        this.d = b48Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        n2e n2eVar = this.c;
        if (n2eVar != null) {
            try {
                Parcel T = n2eVar.T(n2eVar.R(), 2);
                hx5 T2 = m68.T(T.readStrongBinder());
                T.recycle();
                if (m68.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", n2e.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        n2e n2eVar = this.c;
        if (n2eVar == null) {
            iBinder = null;
        } else {
            iBinder = n2eVar.b;
        }
        nlf.f(parcel, 4, iBinder);
        nlf.k(parcel, 5, this.d, i);
        nlf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        nlf.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        nlf.s(parcel, r);
    }
}
