package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v8e extends c4 {
    public static final Parcelable.Creator<v8e> CREATOR = new p2e((byte) 25);
    public final int a;
    public final String b;

    public v8e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.l(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
