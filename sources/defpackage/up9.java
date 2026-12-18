package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class up9 extends c4 {
    public static final Parcelable.Creator<up9> CREATOR = new k97((byte) 17);
    public final Bundle a;
    public rt b;

    public up9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.b(parcel, 2, this.a);
        hkf.s(parcel, r);
    }
}
