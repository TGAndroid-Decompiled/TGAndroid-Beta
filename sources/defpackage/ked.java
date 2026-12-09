package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class ked extends c4 {
    public static final Parcelable.Creator<ked> CREATOR = new e37((byte) 26);
    public final List a;

    public ked(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.h(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
