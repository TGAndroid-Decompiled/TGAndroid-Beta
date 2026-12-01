package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
public final class bj2 extends c4 {
    public static final Parcelable.Creator<bj2> CREATOR = new oqd((byte) 2);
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
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 2, this.a, i);
        double d = this.b;
        u3f.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        u3f.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        u3f.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        u3f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        u3f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        u3f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        u3f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u3f.p(parcel, 10, this.r);
        u3f.s(parcel, r);
    }
}
