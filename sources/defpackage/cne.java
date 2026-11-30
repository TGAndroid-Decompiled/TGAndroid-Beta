package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class cne extends c4 {
    public static final Parcelable.Creator<cne> CREATOR = new w7e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public cne(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        u2f.p(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
