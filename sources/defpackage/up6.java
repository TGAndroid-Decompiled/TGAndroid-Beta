package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class up6 extends c4 {
    public static final Parcelable.Creator<up6> CREATOR = new tue((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public yk0 d;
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
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        yk0 yk0Var = this.d;
        if (yk0Var == null) {
            asBinder = null;
        } else {
            asBinder = yk0Var.a.asBinder();
        }
        u6f.f(parcel, 5, asBinder);
        float f = this.e;
        u6f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        u6f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        u6f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        u6f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        u6f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        u6f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        u6f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        u6f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        u6f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        u6f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        u6f.s(parcel, r);
    }
}
