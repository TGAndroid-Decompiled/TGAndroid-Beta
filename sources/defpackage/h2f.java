package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h2f extends c4 {
    public static final Parcelable.Creator<h2f> CREATOR = new xwe((byte) 19);
    public final boolean a;

    public h2f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9f.s(parcel, r);
    }
}
