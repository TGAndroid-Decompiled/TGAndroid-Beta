package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class lg9 extends c4 {
    public static final Parcelable.Creator<lg9> CREATOR = new u17((byte) 17);
    public final Bundle a;
    public ct b;

    public lg9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.b(parcel, 2, this.a);
        q6f.s(parcel, r);
    }
}
