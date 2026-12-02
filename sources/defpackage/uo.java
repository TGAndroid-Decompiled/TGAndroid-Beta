package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class uo extends c4 {
    public static final Parcelable.Creator<uo> CREATOR = e41.b;
    public static final uo d;
    public final sr2 a;
    public final boolean b;
    public boolean c;

    static {
        uo uoVar = new uo(null, false);
        uoVar.c = false;
        d = uoVar;
    }

    public uo(sr2 sr2Var, boolean z) {
        this.a = sr2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uo) {
            uo uoVar = (uo) obj;
            if (q1f.a(this.a, uoVar.a) && this.c == uoVar.c && this.b == uoVar.b) {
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
        return ny6.o("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        w4f.s(parcel, r);
    }
}
