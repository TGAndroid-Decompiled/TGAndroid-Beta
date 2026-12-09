package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t9e extends c4 {
    public static final Parcelable.Creator<t9e> CREATOR = new n3e((byte) 25);
    public final int a;
    public final String b;

    public t9e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.l(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
