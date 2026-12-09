package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class br6 extends c4 {
    public static final Parcelable.Creator<br6> CREATOR = new mve((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public dl0 d;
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
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        dl0 dl0Var = this.d;
        if (dl0Var == null) {
            asBinder = null;
        } else {
            asBinder = dl0Var.a.asBinder();
        }
        r7f.f(parcel, 5, asBinder);
        float f = this.e;
        r7f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        r7f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        r7f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        r7f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        r7f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        r7f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        r7f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        r7f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        r7f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        r7f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        r7f.s(parcel, r);
    }
}
