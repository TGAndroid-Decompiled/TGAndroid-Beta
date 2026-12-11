package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o0f extends c4 {
    public static final Parcelable.Creator<o0f> CREATOR = new eve((byte) 19);
    public final boolean a;

    public o0f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        i7f.s(parcel, r);
    }
}
