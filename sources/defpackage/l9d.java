package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class l9d extends c4 {
    public static final Parcelable.Creator<l9d> CREATOR = new rz6((byte) 24);
    public final ArrayList a;

    public l9d(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.p(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
