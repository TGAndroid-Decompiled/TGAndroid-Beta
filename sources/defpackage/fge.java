package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fge extends c4 {
    public static final Parcelable.Creator<fge> CREATOR = new a9e((byte) 19);
    public final p2f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public fge(p2f[] p2fVarArr, String str, boolean z, Account account) {
        this.a = p2fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fge) {
            fge fgeVar = (fge) obj;
            if (s0f.a(this.b, fgeVar.b) && s0f.a(Boolean.valueOf(this.c), Boolean.valueOf(fgeVar.c)) && s0f.a(this.d, fgeVar.d) && Arrays.equals(this.a, fgeVar.a)) {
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
        int r = y3f.r(parcel, 20293);
        y3f.o(parcel, 1, this.a, i);
        y3f.l(parcel, 2, this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.k(parcel, 4, this.d, i);
        y3f.s(parcel, r);
    }
}
