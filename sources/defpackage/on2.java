package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class on2 extends c4 {
    public static final Parcelable.Creator<on2> CREATOR = new e61((byte) 9);
    public final boolean a;

    public on2(boolean z) {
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
