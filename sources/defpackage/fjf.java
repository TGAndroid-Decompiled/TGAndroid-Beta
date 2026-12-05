package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fjf extends c4 {
    public static final Parcelable.Creator<fjf> CREATOR = new zcf((byte) 11);
    public final float a;
    public final int b;

    public fjf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.s(parcel, r);
    }
}
