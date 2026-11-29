package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class f8d extends c4 {
    public static final Parcelable.Creator<f8d> CREATOR = new jz6((byte) 24);
    public final ArrayList a;

    public f8d(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.p(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
