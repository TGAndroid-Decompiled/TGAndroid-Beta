package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class fk2 extends c4 {
    public static final Parcelable.Creator<fk2> CREATOR = new bed((byte) 1);
    public final Intent a;

    public fk2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.s(parcel, r);
    }
}
