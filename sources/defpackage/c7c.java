package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c7c extends c4 {
    public static final Parcelable.Creator<c7c> CREATOR = new psd((byte) 9);
    public final a7c a;
    public final String b;

    static {
        new c7c("supported", null);
        new c7c("not-supported", null);
    }

    public c7c(String str, String str2) {
        saf.h(str);
        try {
            this.a = a7c.a(str);
            this.b = str2;
        } catch (b7c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c7c)) {
            return false;
        }
        c7c c7cVar = (c7c) obj;
        if (!rjf.a(this.a, c7cVar.a) || !rjf.a(this.b, c7cVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a.a);
        vcf.l(parcel, 3, this.b);
        vcf.s(parcel, r);
    }
}
