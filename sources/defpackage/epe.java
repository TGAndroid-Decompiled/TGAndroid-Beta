package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class epe extends c4 {
    public static final Parcelable.Creator<epe> CREATOR = new z9e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public epe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        w4f.p(parcel, 4, this.c);
        w4f.s(parcel, r);
    }
}
