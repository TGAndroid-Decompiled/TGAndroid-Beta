package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jq extends c4 {
    public static final Parcelable.Creator<jq> CREATOR = e61.b;
    public static final jq d;
    public final tu2 a;
    public final boolean b;
    public boolean c;

    static {
        jq jqVar = new jq(null, false);
        jqVar.c = false;
        d = jqVar;
    }

    public jq(tu2 tu2Var, boolean z) {
        this.a = tu2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jq) {
            jq jqVar = (jq) obj;
            if (lif.a(this.a, jqVar.a) && this.c == jqVar.c && this.b == jqVar.b) {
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
        return jz6.p("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        nlf.s(parcel, r);
    }
}
