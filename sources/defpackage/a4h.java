package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class a4h extends e4 {
    public static final Parcelable.Creator<a4h> CREATOR = new d3h((byte) 2);
    public final int a;
    public final ArrayList b;

    public a4h(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.p(parcel, 3, this.b);
        o8i.s(parcel, r);
    }
}
