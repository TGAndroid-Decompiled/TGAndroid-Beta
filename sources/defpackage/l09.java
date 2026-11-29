package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class l09 extends c4 {
    public static final Parcelable.Creator<l09> CREATOR;
    public final p09 a;
    public final qie b;
    public final ArrayList c;

    static {
        mqd.y(2, opd.a, opd.b);
        CREATOR = new vcd((byte) 27);
    }

    public l09(String str, byte[] bArr, ArrayList arrayList) {
        qie qieVar = qie.c;
        qie o = qie.o(bArr.length, bArr);
        hze.h(str);
        try {
            this.a = p09.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (o09 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l09) {
            l09 l09Var = (l09) obj;
            ArrayList arrayList = l09Var.c;
            if (this.a.equals(l09Var.a) && fye.a(this.b, l09Var.b)) {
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
        String b = awd.b(this.b.p());
        return b10.k(yqb.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        this.a.getClass();
        m1f.l(parcel, 2, "public-key");
        m1f.c(parcel, 3, this.b.p());
        m1f.p(parcel, 4, this.c);
        m1f.s(parcel, r);
    }
}
