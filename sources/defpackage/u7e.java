package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u7e extends c4 {
    public static final Parcelable.Creator<u7e> CREATOR = new n3e((byte) 20);
    public final int a;
    public final String b;

    public u7e(int i, String str) {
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
