package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
public final class hi2 extends c4 {
    public static final Parcelable.Creator<hi2> CREATOR = new wnd((byte) 2);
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
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        double d = this.b;
        a1f.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        a1f.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        a1f.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        a1f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        a1f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        a1f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        a1f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        a1f.p(parcel, 10, this.r);
        a1f.s(parcel, r);
    }
}
