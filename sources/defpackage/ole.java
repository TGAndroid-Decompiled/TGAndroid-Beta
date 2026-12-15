package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ole extends c4 {
    public static final Parcelable.Creator<ole> CREATOR = new jee((byte) 19);
    public final x7f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public ole(x7f[] x7fVarArr, String str, boolean z, Account account) {
        this.a = x7fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ole) {
            ole oleVar = (ole) obj;
            if (j6f.a(this.b, oleVar.b) && j6f.a(Boolean.valueOf(this.c), Boolean.valueOf(oleVar.c)) && j6f.a(this.d, oleVar.d) && Arrays.equals(this.a, oleVar.a)) {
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
        int r = o9f.r(parcel, 20293);
        o9f.o(parcel, 1, this.a, i);
        o9f.l(parcel, 2, this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o9f.k(parcel, 4, this.d, i);
        o9f.s(parcel, r);
    }
}
