package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ele extends c4 {
    public static final Parcelable.Creator<ele> CREATOR = new z8e((byte) 17);
    public final int a;
    public final szd b;

    public ele(int i, szd szdVar) {
        this.a = i;
        this.b = szdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.s(parcel, r);
    }
}
