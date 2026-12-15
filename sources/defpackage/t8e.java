package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class t8e extends c4 {
    public static final Parcelable.Creator<t8e> CREATOR = new xde((byte) 2);
    public final lqf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final ca4[] h;
    public final boolean n;
    public final zre r;

    public t8e(lqf lqfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, ca4[] ca4VarArr) {
        this.a = lqfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = ca4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t8e) {
            t8e t8eVar = (t8e) obj;
            if (x5f.a(this.a, t8eVar.a) && Arrays.equals(this.b, t8eVar.b) && Arrays.equals(this.c, t8eVar.c) && Arrays.equals(this.d, t8eVar.d) && x5f.a(this.r, t8eVar.r) && x5f.a(null, null) && x5f.a(null, null) && Arrays.equals(this.e, t8eVar.e) && Arrays.deepEquals(this.f, t8eVar.f) && Arrays.equals(this.h, t8eVar.h) && this.n == t8eVar.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.r, null, null, this.e, this.f, this.h, Boolean.valueOf(this.n)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.a);
        sb.append(", LogEventBytes: ");
        byte[] bArr = this.b;
        if (bArr == null) {
            str = null;
        } else {
            str = new String(bArr);
        }
        sb.append(str);
        sb.append(", TestCodes: ");
        sb.append(Arrays.toString(this.c));
        sb.append(", MendelPackages: ");
        sb.append(Arrays.toString(this.d));
        sb.append(", LogEvent: ");
        sb.append(this.r);
        sb.append(", ExtensionProducer: null, VeProducer: null, ExperimentIDs: ");
        sb.append(Arrays.toString(this.e));
        sb.append(", ExperimentTokens: ");
        sb.append(Arrays.toString(this.f));
        sb.append(", ExperimentTokensParcelables: ");
        sb.append(Arrays.toString(this.h));
        sb.append(", AddPhenotypeExperimentTokens: ");
        sb.append(this.n);
        sb.append("]");
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        c9f.c(parcel, 3, this.b);
        c9f.g(parcel, 4, this.c);
        c9f.m(parcel, 5, this.d);
        c9f.g(parcel, 6, this.e);
        c9f.d(parcel, 7, this.f);
        c9f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        c9f.o(parcel, 9, this.h, i);
        c9f.s(parcel, r);
    }

    public t8e(lqf lqfVar, zre zreVar) {
        this.a = lqfVar;
        this.r = zreVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
