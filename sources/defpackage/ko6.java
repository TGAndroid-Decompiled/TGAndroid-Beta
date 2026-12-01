package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class ko6 extends c4 {
    public static final Parcelable.Creator<ko6> CREATOR = new zre((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public tr9 d;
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
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        tr9 tr9Var = this.d;
        if (tr9Var == null) {
            asBinder = null;
        } else {
            asBinder = ((bo5) tr9Var.b).asBinder();
        }
        x3f.f(parcel, 5, asBinder);
        float f = this.e;
        x3f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        x3f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        x3f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        x3f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        x3f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        x3f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        x3f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        x3f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        x3f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        x3f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        x3f.s(parcel, r);
    }
}
