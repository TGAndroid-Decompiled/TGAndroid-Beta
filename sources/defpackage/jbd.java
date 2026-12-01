package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class jbd extends c4 implements dj9 {
    public static final Parcelable.Creator<jbd> CREATOR = new kbd((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public jbd(int i, int i2, Intent intent) {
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
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.k(parcel, 3, this.c, i);
        x3f.s(parcel, r);
    }
}
