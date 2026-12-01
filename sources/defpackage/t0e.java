package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class t0e extends c4 {
    public static final Parcelable.Creator<t0e> CREATOR = new wzd((byte) 2);
    public final int a;
    public final ArrayList b;

    public t0e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.p(parcel, 3, this.b);
        u3f.s(parcel, r);
    }
}
