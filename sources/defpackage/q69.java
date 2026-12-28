package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class q69 extends c4 {
    public static final Parcelable.Creator<q69> CREATOR = new sbg((byte) 2);
    public final rch a;
    public final String b;
    public final String c;
    public final String d;

    public q69(String str, byte[] bArr, String str2, String str3) {
        dvh.h(bArr);
        this.a = rch.o(bArr.length, bArr);
        dvh.h(str);
        this.b = str;
        this.c = str2;
        dvh.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q69) {
            q69 q69Var = (q69) obj;
            if (tth.a(this.a, q69Var.a) && tth.a(this.b, q69Var.b) && tth.a(this.c, q69Var.c) && tth.a(this.d, q69Var.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder p = vs8.p("PublicKeyCredentialUserEntity{\n id=", grg.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return h50.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.c(parcel, 2, this.a.p());
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.l(parcel, 5, this.d);
        wwh.s(parcel, r);
    }
}
