package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class ovd extends c4 implements vv9 {
    public static final Parcelable.Creator<ovd> CREATOR = new vtd((byte) 10);
    public final ArrayList a;
    public final String b;

    public ovd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override
    public final Status a() {
        if (this.b != null) {
            return Status.e;
        }
        return Status.r;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.n(parcel, 1, this.a);
        umf.l(parcel, 2, this.b);
        umf.s(parcel, r);
    }
}
