package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ime extends c4 {
    public static final Parcelable.Creator<ime> CREATOR = new obe((byte) 14);
    public final int a;
    public final ord b;

    public ime(int i, ord ordVar) {
        this.a = i;
        this.b = ordVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.s(parcel, r);
    }
}
