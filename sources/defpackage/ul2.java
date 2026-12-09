package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class ul2 extends c4 {
    public static final Parcelable.Creator<ul2> CREATOR = new rid((byte) 1);
    public final Intent a;

    public ul2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.s(parcel, r);
    }
}
