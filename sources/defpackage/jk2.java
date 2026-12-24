package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
public final class jk2 extends c4 {
    public static final Parcelable.Creator<jk2> CREATOR = new nzd((byte) 2);
    public LatLng a;
    public double b;
    public float c;
    public int d;
    public int e;
    public float f;
    public boolean h;
    public boolean n;
    public ArrayList r;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 2, this.a, i);
        double d = this.b;
        vcf.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        vcf.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        vcf.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        vcf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        vcf.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        vcf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        vcf.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        vcf.p(parcel, 10, this.r);
        vcf.s(parcel, r);
    }
}
