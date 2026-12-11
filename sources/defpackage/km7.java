package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class km7 extends c4 {
    public static final Parcelable.Creator<km7> CREATOR = new s27((byte) 29);
    public final boolean a;
    public final int b;

    public km7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.s(parcel, r);
    }
}
