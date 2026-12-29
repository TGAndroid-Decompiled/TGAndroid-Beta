package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class ft6 extends c4 {
    public static final Parcelable.Creator<ft6> CREATOR = new mnh((byte) 0);
    public float H;
    public LatLng a;
    public String b;
    public String c;
    public kq6 d;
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
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        kq6 kq6Var = this.d;
        if (kq6Var == null) {
            asBinder = null;
        } else {
            asBinder = ((pr5) kq6Var.b).asBinder();
        }
        n0i.f(parcel, 5, asBinder);
        float f = this.e;
        n0i.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        n0i.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        n0i.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        n0i.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        n0i.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        n0i.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        n0i.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        n0i.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        n0i.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.H;
        n0i.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        n0i.s(parcel, r);
    }
}
