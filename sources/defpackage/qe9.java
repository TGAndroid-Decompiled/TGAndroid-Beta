package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class qe9 extends c4 {
    public static final Parcelable.Creator<qe9> CREATOR = new p07((byte) 17);
    public final Bundle a;
    public os b;

    public qe9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.b(parcel, 2, this.a);
        y3f.s(parcel, r);
    }
}
