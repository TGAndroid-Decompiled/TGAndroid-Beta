package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qhf extends c4 {
    public static final Parcelable.Creator<qhf> CREATOR = new kbf((byte) 11);
    public final float a;
    public final int b;

    public qhf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.s(parcel, r);
    }
}
