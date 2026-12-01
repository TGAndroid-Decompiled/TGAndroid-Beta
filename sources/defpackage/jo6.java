package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class jo6 extends c4 {
    public static final Parcelable.Creator<jo6> CREATOR = new ase((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public vr9 d;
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
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        vr9 vr9Var = this.d;
        if (vr9Var == null) {
            asBinder = null;
        } else {
            asBinder = ((ao5) vr9Var.b).asBinder();
        }
        y3f.f(parcel, 5, asBinder);
        float f = this.e;
        y3f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        y3f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        y3f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        y3f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        y3f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        y3f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        y3f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        y3f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        y3f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        y3f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        y3f.s(parcel, r);
    }
}
