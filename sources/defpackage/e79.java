package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class e79 extends c4 {
    public static final Parcelable.Creator<e79> CREATOR;
    public final i79 a;
    public final kqe b;
    public final ArrayList c;

    static {
        iyd.y(2, vzd.a, vzd.b);
        CREATOR = new qkd((byte) 27);
    }

    public e79(String str, byte[] bArr, ArrayList arrayList) {
        kqe kqeVar = kqe.c;
        kqe o = kqe.o(bArr.length, bArr);
        n7f.h(str);
        try {
            this.a = i79.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (h79 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e79) {
            e79 e79Var = (e79) obj;
            ArrayList arrayList = e79Var.c;
            if (this.a.equals(e79Var.a) && l6f.a(this.b, e79Var.b)) {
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
        String b = w3e.b(this.b.p());
        return o40.l(n4c.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        this.a.getClass();
        q9f.l(parcel, 2, "public-key");
        q9f.c(parcel, 3, this.b.p());
        q9f.p(parcel, 4, this.c);
        q9f.s(parcel, r);
    }
}
