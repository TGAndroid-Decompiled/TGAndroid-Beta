package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class abe extends c4 {
    public static final Parcelable.Creator<abe> CREATOR = new m5e((byte) 23);
    public final int a;
    public final ArrayList b;

    public abe(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.p(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
