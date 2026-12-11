package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class jgd extends c4 implements wl9 {
    public static final Parcelable.Creator<jgd> CREATOR = new qed((byte) 10);
    public final ArrayList a;
    public final String b;

    public jgd(String str, ArrayList arrayList) {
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
        int r = i7f.r(parcel, 20293);
        i7f.n(parcel, 1, this.a);
        i7f.l(parcel, 2, this.b);
        i7f.s(parcel, r);
    }
}
