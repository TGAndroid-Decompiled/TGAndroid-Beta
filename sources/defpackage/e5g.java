package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class e5g extends c4 implements km9 {
    public static final Parcelable.Creator<e5g> CREATOR = new l3g((byte) 10);
    public final ArrayList a;
    public final String b;

    public e5g(String str, ArrayList arrayList) {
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
        int r = wwh.r(parcel, 20293);
        wwh.n(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.s(parcel, r);
    }
}
