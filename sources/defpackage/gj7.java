package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gj7 extends c4 {
    public static final Parcelable.Creator<gj7> CREATOR = new rz6((byte) 29);
    public final boolean a;
    public final int b;

    public gj7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.s(parcel, r);
    }
}
