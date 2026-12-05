package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
public final class oj2 extends c4 {
    public static final Parcelable.Creator<oj2> CREATOR = new htd((byte) 2);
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
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        double d = this.b;
        q6f.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        q6f.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        q6f.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        q6f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        q6f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        q6f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        q6f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q6f.p(parcel, 10, this.r);
        q6f.s(parcel, r);
    }
}
