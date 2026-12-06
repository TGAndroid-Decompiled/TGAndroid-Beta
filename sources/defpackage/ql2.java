package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ql2 extends c4 {
    public static final Parcelable.Creator<ql2> CREATOR = new yhd((byte) 1);
    public final Intent a;

    public ql2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.s(parcel, r);
    }
}
