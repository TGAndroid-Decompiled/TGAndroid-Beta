package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class up extends c4 {
    public static final Parcelable.Creator<up> CREATOR = x41.b;
    public static final up d;
    public final yr2 a;
    public final boolean b;
    public boolean c;

    static {
        up upVar = new up(null, false);
        upVar.c = false;
        d = upVar;
    }

    public up(yr2 yr2Var, boolean z) {
        this.a = yr2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof up) {
            up upVar = (up) obj;
            if (tth.a(this.a, upVar.a) && this.c == upVar.c && this.b == upVar.b) {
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
        return ss6.q("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        wwh.s(parcel, r);
    }
}
