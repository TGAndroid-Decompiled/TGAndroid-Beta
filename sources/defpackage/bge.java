package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bge extends c4 {
    public static final Parcelable.Creator<bge> CREATOR = new w8e((byte) 19);
    public final l2f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public bge(l2f[] l2fVarArr, String str, boolean z, Account account) {
        this.a = l2fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bge) {
            bge bgeVar = (bge) obj;
            if (o0f.a(this.b, bgeVar.b) && o0f.a(Boolean.valueOf(this.c), Boolean.valueOf(bgeVar.c)) && o0f.a(this.d, bgeVar.d) && Arrays.equals(this.a, bgeVar.a)) {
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
        int r = u3f.r(parcel, 20293);
        u3f.o(parcel, 1, this.a, i);
        u3f.l(parcel, 2, this.b);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u3f.k(parcel, 4, this.d, i);
        u3f.s(parcel, r);
    }
}
