package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class d8e extends c4 {
    public static final Parcelable.Creator<d8e> CREATOR = new p2e((byte) 23);
    public final int a;
    public final ArrayList b;

    public d8e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.p(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
