package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class me9 extends c4 {
    public static final Parcelable.Creator<me9> CREATOR = new p07((byte) 17);
    public final Bundle a;
    public os b;

    public me9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.b(parcel, 2, this.a);
        u3f.s(parcel, r);
    }
}
