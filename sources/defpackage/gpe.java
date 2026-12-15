package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gpe extends c4 {
    public static final Parcelable.Creator<gpe> CREATOR = new lee((byte) 14);
    public final int a;
    public final kud b;

    public gpe(int i, kud kudVar) {
        this.a = i;
        this.b = kudVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 3, this.b, i);
        q9f.s(parcel, r);
    }
}
