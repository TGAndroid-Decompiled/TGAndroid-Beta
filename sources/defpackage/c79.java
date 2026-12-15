package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class c79 extends c4 {
    public static final Parcelable.Creator<c79> CREATOR;
    public final g79 a;
    public final iqe b;
    public final ArrayList c;

    static {
        gyd.y(2, tzd.a, tzd.b);
        CREATOR = new okd((byte) 27);
    }

    public c79(String str, byte[] bArr, ArrayList arrayList) {
        iqe iqeVar = iqe.c;
        iqe o = iqe.o(bArr.length, bArr);
        l7f.h(str);
        try {
            this.a = g79.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (f79 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c79) {
            c79 c79Var = (c79) obj;
            ArrayList arrayList = c79Var.c;
            if (this.a.equals(c79Var.a) && j6f.a(this.b, c79Var.b)) {
                ArrayList arrayList2 = this.c;
                if (arrayList2 == null) {
                    if (arrayList == null) {
                        return true;
                    }
                    return false;
                } else if (arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2)) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String b = u3e.b(this.b.p());
        return o40.l(l4c.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        this.a.getClass();
        o9f.l(parcel, 2, "public-key");
        o9f.c(parcel, 3, this.b.p());
        o9f.p(parcel, 4, this.c);
        o9f.s(parcel, r);
    }
}
