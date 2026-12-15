package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f9e extends c4 {
    public static final Parcelable.Creator<f9e> CREATOR = new y4e((byte) 20);
    public final int a;
    public final String b;

    public f9e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.l(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
