package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class e4e extends c4 {
    public static final Parcelable.Creator<e4e> CREATOR = new wzd((byte) 20);
    public final int a;
    public final String b;

    public e4e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.l(parcel, 3, this.b);
        u3f.s(parcel, r);
    }
}
