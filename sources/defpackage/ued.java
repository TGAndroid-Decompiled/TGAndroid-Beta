package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ued extends c4 {
    public static final Parcelable.Creator<ued> CREATOR = new vcd((byte) 18);
    public final String a;

    public ued(String str) {
        hze.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ued)) {
            return false;
        }
        return this.a.equals(((ued) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
