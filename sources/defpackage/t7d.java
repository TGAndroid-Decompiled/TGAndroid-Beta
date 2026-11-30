package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class t7d extends c4 {
    public static final Parcelable.Creator<t7d> CREATOR = new qy6((byte) 24);
    public final ArrayList a;

    public t7d(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.p(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
