package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f36 extends c4 {
    public static final Parcelable.Creator<f36> CREATOR = new htd((byte) 22);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
