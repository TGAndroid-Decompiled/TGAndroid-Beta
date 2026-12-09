package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class b9e extends c4 {
    public static final Parcelable.Creator<b9e> CREATOR = new n3e((byte) 23);
    public final int a;
    public final ArrayList b;

    public b9e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.p(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
