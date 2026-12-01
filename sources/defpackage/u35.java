package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class u35 extends c4 {
    public static final Parcelable.Creator<u35> CREATOR = new q07((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public u35(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.b(parcel, 3, this.c);
        x3f.s(parcel, r);
    }
}
