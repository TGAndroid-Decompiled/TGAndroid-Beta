package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class kp6 extends e4 {
    public static final Parcelable.Creator<kp6> CREATOR = new avh((byte) 0);
    public float H;
    public LatLng a;
    public String b;
    public String c;
    public tm6 d;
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
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        tm6 tm6Var = this.d;
        if (tm6Var == null) {
            asBinder = null;
        } else {
            asBinder = ((jo5) tm6Var.b).asBinder();
        }
        o8i.f(parcel, 5, asBinder);
        float f = this.e;
        o8i.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        o8i.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        o8i.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        o8i.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        o8i.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        o8i.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        o8i.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        o8i.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        o8i.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.H;
        o8i.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        o8i.s(parcel, r);
    }
}
