package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class dz6 extends c4 {
    public static final Parcelable.Creator<dz6> CREATOR = new faf((byte) 0);
    public float H;
    public LatLng a;
    public String b;
    public String c;
    public pm0 d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public float s;
    public float w;
    public float x;
    public float y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder asBinder;
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        pm0 pm0Var = this.d;
        if (pm0Var == null) {
            asBinder = null;
        } else {
            asBinder = pm0Var.a.asBinder();
        }
        umf.f(parcel, 5, asBinder);
        float f = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        umf.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        umf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        umf.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        umf.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        umf.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        umf.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        umf.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        umf.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.H;
        umf.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        umf.s(parcel, r);
    }
}
