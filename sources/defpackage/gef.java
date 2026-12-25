package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gef extends c4 {
    public static final Parcelable.Creator<gef> CREATOR = new w8f((byte) 19);
    public final boolean a;

    public gef(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.s(parcel, r);
    }
}
