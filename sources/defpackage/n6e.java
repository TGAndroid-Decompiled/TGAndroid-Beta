package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class n6e extends c4 {
    public static final Parcelable.Creator<n6e> CREATOR = new z0e((byte) 23);
    public final int a;
    public final ArrayList b;

    public n6e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.p(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
