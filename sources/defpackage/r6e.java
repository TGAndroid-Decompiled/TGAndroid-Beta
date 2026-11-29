package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r6e extends c4 {
    public static final Parcelable.Creator<r6e> CREATOR = new q6e((byte) 8);
    public final String a;

    public r6e(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.s(parcel, r);
    }
}
