package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class v5e extends c4 {
    public static final Parcelable.Creator<v5e> CREATOR = new y4e((byte) 2);
    public final int a;
    public final ArrayList b;

    public v5e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.p(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
