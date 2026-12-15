package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class j6e extends c4 {
    public static final Parcelable.Creator<j6e> CREATOR = new m5e((byte) 2);
    public final int a;
    public final ArrayList b;

    public j6e(int i, ArrayList arrayList) {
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
