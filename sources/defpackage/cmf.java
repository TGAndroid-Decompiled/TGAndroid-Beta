package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cmf extends c4 {
    public static final Parcelable.Creator<cmf> CREATOR = new wff((byte) 11);
    public final float a;
    public final int b;

    public cmf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.s(parcel, r);
    }
}
