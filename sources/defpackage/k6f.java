package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class k6f extends c4 {
    public static final Parcelable.Creator<k6f> CREATOR = new gre((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public k6f(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        umf.p(parcel, 4, this.c);
        umf.s(parcel, r);
    }
}
