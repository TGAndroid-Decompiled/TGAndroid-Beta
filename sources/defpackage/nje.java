package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nje extends c4 {
    public static final Parcelable.Creator<nje> CREATOR = new roe((byte) 2);
    public final f1g a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final kd4[] h;
    public final boolean n;
    public final u2f r;

    public nje(f1g f1gVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, kd4[] kd4VarArr) {
        this.a = f1gVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = kd4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nje) {
            nje njeVar = (nje) obj;
            if (ghf.a(this.a, njeVar.a) && Arrays.equals(this.b, njeVar.b) && Arrays.equals(this.c, njeVar.c) && Arrays.equals(this.d, njeVar.d) && ghf.a(this.r, njeVar.r) && ghf.a(null, null) && ghf.a(null, null) && Arrays.equals(this.e, njeVar.e) && Arrays.deepEquals(this.f, njeVar.f) && Arrays.equals(this.h, njeVar.h) && this.n == njeVar.n) {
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
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.c(parcel, 3, this.b);
        hkf.g(parcel, 4, this.c);
        hkf.m(parcel, 5, this.d);
        hkf.g(parcel, 6, this.e);
        hkf.d(parcel, 7, this.f);
        hkf.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        hkf.o(parcel, 9, this.h, i);
        hkf.s(parcel, r);
    }

    public nje(f1g f1gVar, u2f u2fVar) {
        this.a = f1gVar;
        this.r = u2fVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
