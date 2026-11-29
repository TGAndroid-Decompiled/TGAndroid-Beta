package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class dn6 extends c4 {
    public static final Parcelable.Creator<dn6> CREATOR = new rpe((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public tp9 d;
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
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        tp9 tp9Var = this.d;
        if (tp9Var == null) {
            asBinder = null;
        } else {
            asBinder = ((um5) tp9Var.b).asBinder();
        }
        m1f.f(parcel, 5, asBinder);
        float f = this.e;
        m1f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        m1f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        m1f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        m1f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        m1f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        m1f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        m1f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        m1f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        m1f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        m1f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        m1f.s(parcel, r);
    }
}
