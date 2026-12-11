package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class d4e extends c4 {
    public static final Parcelable.Creator<d4e> CREATOR = new g3e((byte) 2);
    public final int a;
    public final ArrayList b;

    public d4e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.p(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
