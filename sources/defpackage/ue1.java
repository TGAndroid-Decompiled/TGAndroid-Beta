package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class ue1 extends c4 {
    public final String a;
    public final String b;
    public final bpd c;
    public final jw7 d;
    public final boolean e;
    public final boolean f;
    public static final ek6 h = new ek6("CastMediaOptions", null);
    public static final Parcelable.Creator<ue1> CREATOR = new xed((byte) 28);

    public ue1(String str, String str2, IBinder iBinder, jw7 jw7Var, boolean z, boolean z2) {
        bpd addVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof bpd) {
                addVar = (bpd) queryLocalInterface;
            } else {
                addVar = new add(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = addVar;
        this.d = jw7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        bpd bpdVar = this.c;
        if (bpdVar != null) {
            try {
                Parcel T = bpdVar.T(bpdVar.R(), 2);
                nq5 T2 = uy7.T(T.readStrongBinder());
                T.recycle();
                if (uy7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", bpd.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        bpd bpdVar = this.c;
        if (bpdVar == null) {
            iBinder = null;
        } else {
            iBinder = bpdVar.b;
        }
        r7f.f(parcel, 4, iBinder);
        r7f.k(parcel, 5, this.d, i);
        r7f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        r7f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        r7f.s(parcel, r);
    }
}
