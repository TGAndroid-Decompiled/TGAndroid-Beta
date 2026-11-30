package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class l4e extends c4 {
    public static final Parcelable.Creator<l4e> CREATOR = new xyd((byte) 23);
    public final int a;
    public final ArrayList b;

    public l4e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.p(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
