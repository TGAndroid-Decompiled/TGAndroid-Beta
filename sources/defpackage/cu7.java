package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cu7 extends c4 {
    public static final Parcelable.Creator<cu7> CREATOR = new ha7((byte) 29);
    public final boolean a;
    public final int b;

    public cu7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.s(parcel, r);
    }
}
