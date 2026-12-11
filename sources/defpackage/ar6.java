package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class ar6 extends c4 {
    public static final Parcelable.Creator<ar6> CREATOR = new eve((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public el0 d;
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
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        el0 el0Var = this.d;
        if (el0Var == null) {
            asBinder = null;
        } else {
            asBinder = el0Var.a.asBinder();
        }
        i7f.f(parcel, 5, asBinder);
        float f = this.e;
        i7f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        i7f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        i7f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        i7f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        i7f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        i7f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        i7f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        i7f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        i7f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        i7f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        i7f.s(parcel, r);
    }
}
