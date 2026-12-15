package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class olf extends c4 {
    public static final Parcelable.Creator<olf> CREATOR = new iff((byte) 11);
    public final float a;
    public final int b;

    public olf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.s(parcel, r);
    }
}
