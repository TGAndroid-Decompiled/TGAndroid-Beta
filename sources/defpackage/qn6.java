package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qn6 extends c4 {
    public static final Parcelable.Creator<qn6> CREATOR = new w8e((byte) 22);
    public final String a;

    public qn6(String str) {
        t1f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.s(parcel, r);
    }
}
