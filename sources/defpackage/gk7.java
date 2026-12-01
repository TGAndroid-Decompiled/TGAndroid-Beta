package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gk7 extends c4 {
    public static final Parcelable.Creator<gk7> CREATOR = new p07((byte) 29);
    public final boolean a;
    public final int b;

    public gk7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u3f.s(parcel, r);
    }
}
