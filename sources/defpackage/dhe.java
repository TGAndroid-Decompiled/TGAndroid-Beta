package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dhe extends c4 {
    public static final Parcelable.Creator<dhe> CREATOR = new y9e((byte) 19);
    public final m3f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public dhe(m3f[] m3fVarArr, String str, boolean z, Account account) {
        this.a = m3fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dhe) {
            dhe dheVar = (dhe) obj;
            if (p1f.a(this.b, dheVar.b) && p1f.a(Boolean.valueOf(this.c), Boolean.valueOf(dheVar.c)) && p1f.a(this.d, dheVar.d) && Arrays.equals(this.a, dheVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Boolean.valueOf(this.c), this.d, Integer.valueOf(Arrays.hashCode(this.a))});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.o(parcel, 1, this.a, i);
        v4f.l(parcel, 2, this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.k(parcel, 4, this.d, i);
        v4f.s(parcel, r);
    }
}
