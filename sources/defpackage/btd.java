package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class btd extends c4 implements eu9 {
    public static final Parcelable.Creator<btd> CREATOR = new ird((byte) 10);
    public final ArrayList a;
    public final String b;

    public btd(String str, ArrayList arrayList) {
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
        int r = hkf.r(parcel, 20293);
        hkf.n(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.s(parcel, r);
    }
}
