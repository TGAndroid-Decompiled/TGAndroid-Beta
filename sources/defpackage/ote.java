package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ote extends c4 {
    public static final Parcelable.Creator<ote> CREATOR = new jee((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public ote(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        o9f.p(parcel, 4, this.c);
        o9f.s(parcel, r);
    }
}
