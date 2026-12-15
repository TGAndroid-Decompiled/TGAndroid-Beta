package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class cte extends c4 {
    public static final Parcelable.Creator<cte> CREATOR = new xde((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public cte(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        c9f.p(parcel, 4, this.c);
        c9f.s(parcel, r);
    }
}
