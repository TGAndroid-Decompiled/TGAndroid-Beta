package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class oy6 extends c4 {
    public static final Parcelable.Creator<oy6> CREATOR = new w8f((byte) 0);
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
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        pm0 pm0Var = this.d;
        if (pm0Var == null) {
            asBinder = null;
        } else {
            asBinder = pm0Var.a.asBinder();
        }
        nlf.f(parcel, 5, asBinder);
        float f = this.e;
        nlf.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        nlf.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        nlf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        nlf.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        nlf.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        nlf.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        nlf.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        nlf.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        nlf.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.H;
        nlf.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        nlf.s(parcel, r);
    }
}
