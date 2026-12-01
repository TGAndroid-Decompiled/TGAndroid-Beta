package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d9e extends c4 {
    public static final Parcelable.Creator<d9e> CREATOR = new a9e((byte) 11);
    public final int a;

    public d9e(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.s(parcel, r);
    }
}
