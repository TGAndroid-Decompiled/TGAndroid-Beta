package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class o94 extends c4 {
    public static final Parcelable.Creator<o94> CREATOR = new f41((byte) 17);
    public final Bundle a;

    public o94(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.b(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
