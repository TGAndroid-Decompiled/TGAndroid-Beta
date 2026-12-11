package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s3e extends c4 {
    public static final Parcelable.Creator<s3e> CREATOR = new g3e((byte) 1);
    public final int a;
    public final int b;

    public s3e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.s(parcel, r);
    }
}
