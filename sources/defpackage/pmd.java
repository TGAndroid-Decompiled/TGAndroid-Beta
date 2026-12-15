package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pmd extends c4 {
    public static final Parcelable.Creator<pmd> CREATOR = new qkd((byte) 18);
    public final String a;

    public pmd(String str) {
        n7f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pmd)) {
            return false;
        }
        return this.a.equals(((pmd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
