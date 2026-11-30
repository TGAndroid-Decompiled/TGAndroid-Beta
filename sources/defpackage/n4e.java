package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n4e extends c4 {
    public static final Parcelable.Creator<n4e> CREATOR = new exd((byte) 28);
    public final int a;
    public final String b;

    public n4e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.l(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
