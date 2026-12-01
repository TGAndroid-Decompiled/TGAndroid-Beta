package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class afd extends c4 {
    public static final Parcelable.Creator<afd> CREATOR = new rjd((byte) 13);
    public final String a;

    public afd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.s(parcel, r);
    }
}
