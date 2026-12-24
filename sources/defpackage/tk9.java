package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class tk9 extends c4 {
    public static final Parcelable.Creator<tk9> CREATOR = new w47((byte) 17);
    public final Bundle a;
    public pt b;

    public tk9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.b(parcel, 2, this.a);
        ucf.s(parcel, r);
    }
}
