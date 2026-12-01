package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class pe9 extends c4 {
    public static final Parcelable.Creator<pe9> CREATOR = new q07((byte) 17);
    public final Bundle a;
    public os b;

    public pe9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.b(parcel, 2, this.a);
        x3f.s(parcel, r);
    }
}
