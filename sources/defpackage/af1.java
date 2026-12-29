package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class af1 extends c4 {
    public final String a;
    public final String b;
    public final fhg c;
    public final ky7 d;
    public final boolean e;
    public final boolean f;
    public static final zl6 h = new zl6("CastMediaOptions", null);
    public static final Parcelable.Creator<af1> CREATOR = new f7g((byte) 28);

    public af1(String str, String str2, IBinder iBinder, ky7 ky7Var, boolean z, boolean z2) {
        fhg i5gVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof fhg) {
                i5gVar = (fhg) queryLocalInterface;
            } else {
                i5gVar = new i5g(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = i5gVar;
        this.d = ky7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        fhg fhgVar = this.c;
        if (fhgVar != null) {
            try {
                Parcel T = fhgVar.T(fhgVar.R(), 2);
                pr5 T2 = u08.T(T.readStrongBinder());
                T.recycle();
                if (u08.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", fhg.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        fhg fhgVar = this.c;
        if (fhgVar == null) {
            iBinder = null;
        } else {
            iBinder = fhgVar.b;
        }
        n0i.f(parcel, 4, iBinder);
        n0i.k(parcel, 5, this.d, i);
        n0i.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        n0i.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        n0i.s(parcel, r);
    }
}
