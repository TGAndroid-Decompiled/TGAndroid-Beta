package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jk7 extends c4 {
    public static final Parcelable.Creator<jk7> CREATOR = new kbd((byte) 5);
    public final int a;
    public final boolean b;

    public jk7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x3f.s(parcel, r);
    }
}
