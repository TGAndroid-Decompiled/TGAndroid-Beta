package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class cxe extends c4 {
    public static final Parcelable.Creator<cxe> CREATOR = new xpe((byte) 19);
    public final kjf[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public cxe(kjf[] kjfVarArr, String str, boolean z, Account account) {
        this.a = kjfVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cxe) {
            cxe cxeVar = (cxe) obj;
            if (lif.a(this.b, cxeVar.b) && lif.a(Boolean.valueOf(this.c), Boolean.valueOf(cxeVar.c)) && lif.a(this.d, cxeVar.d) && Arrays.equals(this.a, cxeVar.a)) {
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
        int r = nlf.r(parcel, 20293);
        nlf.o(parcel, 1, this.a, i);
        nlf.l(parcel, 2, this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        nlf.k(parcel, 4, this.d, i);
        nlf.s(parcel, r);
    }
}
