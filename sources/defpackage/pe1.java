package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class pe1 extends c4 {
    public final String a;
    public final String b;
    public final iod c;
    public final ev7 d;
    public final boolean e;
    public final boolean f;
    public static final zi6 h = new zi6("CastMediaOptions", null);
    public static final Parcelable.Creator<pe1> CREATOR = new eed((byte) 28);

    public pe1(String str, String str2, IBinder iBinder, ev7 ev7Var, boolean z, boolean z2) {
        iod hcdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof iod) {
                hcdVar = (iod) queryLocalInterface;
            } else {
                hcdVar = new hcd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = hcdVar;
        this.d = ev7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        iod iodVar = this.c;
        if (iodVar != null) {
            try {
                Parcel T = iodVar.T(iodVar.R(), 2);
                jp5 T2 = px7.T(T.readStrongBinder());
                T.recycle();
                if (px7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", iod.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        iod iodVar = this.c;
        if (iodVar == null) {
            iBinder = null;
        } else {
            iBinder = iodVar.b;
        }
        u6f.f(parcel, 4, iBinder);
        u6f.k(parcel, 5, this.d, i);
        u6f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u6f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        u6f.s(parcel, r);
    }
}
