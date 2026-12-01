package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class boe extends c4 {
    public static final Parcelable.Creator<boe> CREATOR = new w8e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public boe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        u3f.p(parcel, 4, this.c);
        u3f.s(parcel, r);
    }
}
