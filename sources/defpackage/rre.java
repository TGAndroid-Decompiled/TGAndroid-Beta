package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class rre extends c4 {
    public static final Parcelable.Creator<rre> CREATOR = new mce((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public rre(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        r7f.p(parcel, 4, this.c);
        r7f.s(parcel, r);
    }
}
