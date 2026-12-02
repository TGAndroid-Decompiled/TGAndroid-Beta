package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uke extends c4 {
    public static final Parcelable.Creator<uke> CREATOR = new z9e((byte) 14);
    public final int a;
    public final zpd b;

    public uke(int i, zpd zpdVar) {
        this.a = i;
        this.b = zpdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.s(parcel, r);
    }
}
