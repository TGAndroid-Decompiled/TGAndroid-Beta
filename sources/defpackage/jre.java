package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class jre extends c4 {
    public static final Parcelable.Creator<jre> CREATOR = new fce((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public jre(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        i7f.p(parcel, 4, this.c);
        i7f.s(parcel, r);
    }
}
