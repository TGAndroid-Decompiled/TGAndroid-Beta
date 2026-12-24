package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class bt6 extends c4 {
    public static final Parcelable.Creator<bt6> CREATOR = new t0f((byte) 0);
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
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 2, this.a, i);
        vcf.l(parcel, 3, this.b);
        vcf.l(parcel, 4, this.c);
        dl0 dl0Var = this.d;
        if (dl0Var == null) {
            asBinder = null;
        } else {
            asBinder = dl0Var.a.asBinder();
        }
        vcf.f(parcel, 5, asBinder);
        float f = this.e;
        vcf.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        vcf.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        vcf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        vcf.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        vcf.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        vcf.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        vcf.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        vcf.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        vcf.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        vcf.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        vcf.s(parcel, r);
    }
}
