package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class l69 extends c4 {
    public static final Parcelable.Creator<l69> CREATOR;
    public final p69 a;
    public final rch b;
    public final ArrayList c;

    static {
        skg.y(2, wmg.a, wmg.b);
        CREATOR = new f7g((byte) 27);
    }

    public l69(String str, byte[] bArr, ArrayList arrayList) {
        rch rchVar = rch.c;
        rch o = rch.o(bArr.length, bArr);
        dvh.h(str);
        try {
            this.a = p69.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (o69 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l69) {
            l69 l69Var = (l69) obj;
            ArrayList arrayList = l69Var.c;
            if (this.a.equals(l69Var.a) && tth.a(this.b, l69Var.b)) {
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
        String b = grg.b(this.b.p());
        return h50.k(emb.n("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        this.a.getClass();
        wwh.l(parcel, 2, "public-key");
        wwh.c(parcel, 3, this.b.p());
        wwh.p(parcel, 4, this.c);
        wwh.s(parcel, r);
    }
}
