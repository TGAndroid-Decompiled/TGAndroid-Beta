package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class al7 extends c4 {
    public static final Parcelable.Creator<al7> CREATOR = new k17((byte) 29);
    public final boolean a;
    public final int b;

    public al7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.s(parcel, r);
    }
}
