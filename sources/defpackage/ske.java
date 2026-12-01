package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ske extends c4 {
    public static final Parcelable.Creator<ske> CREATOR = new z8e((byte) 16);
    public final int a;
    public final String b;

    public ske(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.l(parcel, 3, this.b);
        x3f.s(parcel, r);
    }
}
