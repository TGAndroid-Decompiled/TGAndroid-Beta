package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class op6 extends c4 {
    public static final Parcelable.Creator<op6> CREATOR = new oue((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public qt9 d;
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
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        qt9 qt9Var = this.d;
        if (qt9Var == null) {
            asBinder = null;
        } else {
            asBinder = ((dp5) qt9Var.b).asBinder();
        }
        q6f.f(parcel, 5, asBinder);
        float f = this.e;
        q6f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        q6f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        q6f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        q6f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        q6f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        q6f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        q6f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        q6f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        q6f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        q6f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        q6f.s(parcel, r);
    }
}
