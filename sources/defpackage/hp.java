package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hp extends c4 {
    public static final Parcelable.Creator<hp> CREATOR = p41.b;
    public static final hp d;
    public final bs2 a;
    public final boolean b;
    public boolean c;

    static {
        hp hpVar = new hp(null, false);
        hpVar.c = false;
        d = hpVar;
    }

    public hp(bs2 bs2Var, boolean z) {
        this.a = bs2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hp) {
            hp hpVar = (hp) obj;
            if (d4f.a(this.a, hpVar.a) && this.c == hpVar.c && this.b == hpVar.b) {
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
        return xz6.o("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        i7f.s(parcel, r);
    }
}
