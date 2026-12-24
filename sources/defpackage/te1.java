package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class te1 extends c4 {
    public final String a;
    public final String b;
    public final iud c;
    public final dy7 d;
    public final boolean e;
    public final boolean f;
    public static final ql6 h = new ql6("CastMediaOptions", null);
    public static final Parcelable.Creator<te1> CREATOR = new fkd((byte) 28);

    public te1(String str, String str2, IBinder iBinder, dy7 dy7Var, boolean z, boolean z2) {
        iud iidVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof iud) {
                iidVar = (iud) queryLocalInterface;
            } else {
                iidVar = new iid(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = iidVar;
        this.d = dy7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        iud iudVar = this.c;
        if (iudVar != null) {
            try {
                Parcel T = iudVar.T(iudVar.R(), 2);
                xr5 T2 = o08.T(T.readStrongBinder());
                T.recycle();
                if (o08.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", iud.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        iud iudVar = this.c;
        if (iudVar == null) {
            iBinder = null;
        } else {
            iBinder = iudVar.b;
        }
        vcf.f(parcel, 4, iBinder);
        vcf.k(parcel, 5, this.d, i);
        vcf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        vcf.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        vcf.s(parcel, r);
    }
}
