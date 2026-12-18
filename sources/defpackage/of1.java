package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class of1 extends c4 {
    public final String a;
    public final String b;
    public final i1e c;
    public final b38 d;
    public final boolean e;
    public final boolean f;
    public static final jq6 h = new jq6("CastMediaOptions", null);
    public static final Parcelable.Creator<of1> CREATOR = new ird((byte) 28);

    public of1(String str, String str2, IBinder iBinder, b38 b38Var, boolean z, boolean z2) {
        i1e kpdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof i1e) {
                kpdVar = (i1e) queryLocalInterface;
            } else {
                kpdVar = new kpd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = kpdVar;
        this.d = b38Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        i1e i1eVar = this.c;
        if (i1eVar != null) {
            try {
                Parcel T = i1eVar.T(i1eVar.R(), 2);
                ew5 T2 = l58.T(T.readStrongBinder());
                T.recycle();
                if (l58.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", i1e.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        i1e i1eVar = this.c;
        if (i1eVar == null) {
            iBinder = null;
        } else {
            iBinder = i1eVar.b;
        }
        hkf.f(parcel, 4, iBinder);
        hkf.k(parcel, 5, this.d, i);
        hkf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        hkf.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        hkf.s(parcel, r);
    }
}
