package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class eoe extends c4 {
    public static final Parcelable.Creator<eoe> CREATOR = new z8e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public eoe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        x3f.p(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
