package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class pl2 extends c4 {
    public static final Parcelable.Creator<pl2> CREATOR = new f7g((byte) 1);
    public final Intent a;

    public pl2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.s(parcel, r);
    }
}
