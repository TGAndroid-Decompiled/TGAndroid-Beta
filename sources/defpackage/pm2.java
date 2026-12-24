package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
public final class pm2 extends c4 {
    public static final Parcelable.Creator<pm2> CREATOR = new z8e((byte) 2);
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
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        double d = this.b;
        umf.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        umf.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        umf.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        umf.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        umf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        umf.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        umf.p(parcel, 10, this.r);
        umf.s(parcel, r);
    }
}
