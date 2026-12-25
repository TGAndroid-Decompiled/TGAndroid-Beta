package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class in2 extends c4 {
    public static final Parcelable.Creator<in2> CREATOR = new e61((byte) 8);
    public final boolean a;

    public in2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.s(parcel, r);
    }
}
