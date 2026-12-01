package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class kbd extends c4 implements dj9 {
    public static final Parcelable.Creator<kbd> CREATOR = new lbd((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public kbd(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override
    public final Status a() {
        if (this.b == 0) {
            return Status.e;
        }
        return Status.r;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.k(parcel, 3, this.c, i);
        y3f.s(parcel, r);
    }
}
