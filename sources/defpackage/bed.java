package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class bed extends c4 {
    public static final Parcelable.Creator<bed> CREATOR = new e37((byte) 24);
    public final ArrayList a;

    public bed(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.p(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
