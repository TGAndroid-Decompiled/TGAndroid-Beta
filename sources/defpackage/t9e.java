package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t9e extends c4 {
    public static final Parcelable.Creator<t9e> CREATOR = new m5e((byte) 20);
    public final int a;
    public final String b;

    public t9e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.l(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
