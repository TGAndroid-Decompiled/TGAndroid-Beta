package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s3e extends c4 {
    public static final Parcelable.Creator<s3e> CREATOR = new a1e((byte) 10);
    public final int a;
    public final boolean b;

    public s3e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        w4f.s(parcel, r);
    }
}
