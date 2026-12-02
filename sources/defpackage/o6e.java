package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class o6e extends c4 {
    public static final Parcelable.Creator<o6e> CREATOR = new a1e((byte) 23);
    public final int a;
    public final ArrayList b;

    public o6e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.p(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
