package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class cdd extends c4 {
    public static final Parcelable.Creator<cdd> CREATOR = new u17((byte) 24);
    public final ArrayList a;

    public cdd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.p(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
