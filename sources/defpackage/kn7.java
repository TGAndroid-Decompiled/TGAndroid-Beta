package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kn7 extends c4 {
    public static final Parcelable.Creator<kn7> CREATOR = new q37((byte) 29);
    public final boolean a;
    public final int b;

    public kn7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.s(parcel, r);
    }
}
