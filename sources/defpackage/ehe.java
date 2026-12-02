package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ehe extends c4 {
    public static final Parcelable.Creator<ehe> CREATOR = new z9e((byte) 19);
    public final n3f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public ehe(n3f[] n3fVarArr, String str, boolean z, Account account) {
        this.a = n3fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ehe) {
            ehe eheVar = (ehe) obj;
            if (q1f.a(this.b, eheVar.b) && q1f.a(Boolean.valueOf(this.c), Boolean.valueOf(eheVar.c)) && q1f.a(this.d, eheVar.d) && Arrays.equals(this.a, eheVar.a)) {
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
        int r = w4f.r(parcel, 20293);
        w4f.o(parcel, 1, this.a, i);
        w4f.l(parcel, 2, this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        w4f.k(parcel, 4, this.d, i);
        w4f.s(parcel, r);
    }
}
