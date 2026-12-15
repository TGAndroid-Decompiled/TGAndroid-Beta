package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class vfd extends c4 {
    public static final Parcelable.Creator<vfd> CREATOR = new q37((byte) 24);
    public final ArrayList a;

    public vfd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.p(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
