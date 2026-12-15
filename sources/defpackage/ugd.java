package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ugd extends c4 implements gn9 {
    public static final Parcelable.Creator<ugd> CREATOR = new vgd((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public ugd(int i, int i2, Intent intent) {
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
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.k(parcel, 3, this.c, i);
        q9f.s(parcel, r);
    }
}
