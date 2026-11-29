package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class dl2 extends c4 {
    public static final Parcelable.Creator<dl2> CREATOR = new vcd((byte) 1);
    public final Intent a;

    public dl2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.s(parcel, r);
    }
}
