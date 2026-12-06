package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class r3e extends c4 {
    public static final Parcelable.Creator<r3e> CREATOR = new u2e((byte) 2);
    public final int a;
    public final ArrayList b;

    public r3e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.p(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
