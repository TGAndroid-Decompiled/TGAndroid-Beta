package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class mq9 extends c4 {
    public static final Parcelable.Creator<mq9> CREATOR = new ha7((byte) 17);
    public final Bundle a;
    public ru b;

    public mq9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.b(parcel, 2, this.a);
        nlf.s(parcel, r);
    }
}
