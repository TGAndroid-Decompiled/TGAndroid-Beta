package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tie extends c4 {
    public static final Parcelable.Creator<tie> CREATOR = new obe((byte) 19);
    public final d5f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public tie(d5f[] d5fVarArr, String str, boolean z, Account account) {
        this.a = d5fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tie) {
            tie tieVar = (tie) obj;
            if (k3f.a(this.b, tieVar.b) && k3f.a(Boolean.valueOf(this.c), Boolean.valueOf(tieVar.c)) && k3f.a(this.d, tieVar.d) && Arrays.equals(this.a, tieVar.a)) {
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
        int r = q6f.r(parcel, 20293);
        q6f.o(parcel, 1, this.a, i);
        q6f.l(parcel, 2, this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.k(parcel, 4, this.d, i);
        q6f.s(parcel, r);
    }
}
