package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class gm2 extends c4 {
    public static final Parcelable.Creator<gm2> CREATOR = new mkd((byte) 1);
    public final Intent a;

    public gm2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.s(parcel, r);
    }
}
