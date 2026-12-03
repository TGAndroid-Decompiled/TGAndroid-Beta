package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class cp6 extends c4 {
    public static final Parcelable.Creator<cp6> CREATOR = new yse((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public ks9 d;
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
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        ks9 ks9Var = this.d;
        if (ks9Var == null) {
            asBinder = null;
        } else {
            asBinder = ((uo5) ks9Var.b).asBinder();
        }
        v4f.f(parcel, 5, asBinder);
        float f = this.e;
        v4f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        v4f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        v4f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        v4f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        v4f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        v4f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        v4f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        v4f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        v4f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        v4f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        v4f.s(parcel, r);
    }
}
