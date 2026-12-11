package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class qh9 extends c4 {
    public static final Parcelable.Creator<qh9> CREATOR = new s27((byte) 17);
    public final Bundle a;
    public ot b;

    public qh9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.b(parcel, 2, this.a);
        i7f.s(parcel, r);
    }
}
