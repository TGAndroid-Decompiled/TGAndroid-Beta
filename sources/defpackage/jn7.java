package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jn7 extends c4 {
    public static final Parcelable.Creator<jn7> CREATOR = new r37((byte) 29);
    public final boolean a;
    public final int b;

    public jn7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.s(parcel, r);
    }
}
