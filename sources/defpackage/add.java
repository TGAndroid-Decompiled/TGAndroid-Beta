package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class add extends c4 implements aj9 {
    public static final Parcelable.Creator<add> CREATOR = new hbd((byte) 10);
    public final ArrayList a;
    public final String b;

    public add(String str, ArrayList arrayList) {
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
        int r = u3f.r(parcel, 20293);
        u3f.n(parcel, 1, this.a);
        u3f.l(parcel, 2, this.b);
        u3f.s(parcel, r);
    }
}
