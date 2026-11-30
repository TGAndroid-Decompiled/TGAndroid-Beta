package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class jm6 extends c4 {
    public static final Parcelable.Creator<jm6> CREATOR = new fpe((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public kp9 d;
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
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        kp9 kp9Var = this.d;
        if (kp9Var == null) {
            asBinder = null;
        } else {
            asBinder = ((zl5) kp9Var.b).asBinder();
        }
        a1f.f(parcel, 5, asBinder);
        float f = this.e;
        a1f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        a1f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        a1f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        a1f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        a1f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        a1f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        a1f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        a1f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        a1f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        a1f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        a1f.s(parcel, r);
    }
}
