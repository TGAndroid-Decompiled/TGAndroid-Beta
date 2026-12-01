package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class akd extends c4 {
    public static final Parcelable.Creator<akd> CREATOR = new rjd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.b(parcel, 3, this.b);
        u3f.s(parcel, r);
    }
}
