package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jq extends c4 {
    public static final Parcelable.Creator<jq> CREATOR = g61.b;
    public static final jq d;
    public final vu2 a;
    public final boolean b;
    public boolean c;

    static {
        jq jqVar = new jq(null, false);
        jqVar.c = false;
        d = jqVar;
    }

    public jq(vu2 vu2Var, boolean z) {
        this.a = vu2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jq) {
            jq jqVar = (jq) obj;
            if (tjf.a(this.a, jqVar.a) && this.c == jqVar.c && this.b == jqVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return yz6.o("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.s(parcel, r);
    }
}
