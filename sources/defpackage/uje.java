package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uje extends c4 {
    public static final Parcelable.Creator<uje> CREATOR = new z8e((byte) 14);
    public final int a;
    public final yod b;

    public uje(int i, yod yodVar) {
        this.a = i;
        this.b = yodVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.s(parcel, r);
    }
}
