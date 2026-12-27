package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rhg extends c4 {
    public static final Parcelable.Creator<rhg> CREATOR = new mag((byte) 19);
    public final z3h[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public rhg(z3h[] z3hVarArr, String str, boolean z, Account account) {
        this.a = z3hVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rhg) {
            rhg rhgVar = (rhg) obj;
            if (a3h.a(this.b, rhgVar.b) && a3h.a(Boolean.valueOf(this.c), Boolean.valueOf(rhgVar.c)) && a3h.a(this.d, rhgVar.d) && Arrays.equals(this.a, rhgVar.a)) {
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
        int r = g6h.r(parcel, 20293);
        g6h.o(parcel, 1, this.a, i);
        g6h.l(parcel, 2, this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.k(parcel, 4, this.d, i);
        g6h.s(parcel, r);
    }
}
