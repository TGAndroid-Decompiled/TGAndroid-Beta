package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s3e extends c4 {
    public static final Parcelable.Creator<s3e> CREATOR = new w8e((byte) 2);
    public final jlf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final m84[] h;
    public final boolean n;
    public final yme r;

    public s3e(jlf jlfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, m84[] m84VarArr) {
        this.a = jlfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = m84VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s3e) {
            s3e s3eVar = (s3e) obj;
            if (o0f.a(this.a, s3eVar.a) && Arrays.equals(this.b, s3eVar.b) && Arrays.equals(this.c, s3eVar.c) && Arrays.equals(this.d, s3eVar.d) && o0f.a(this.r, s3eVar.r) && o0f.a(null, null) && o0f.a(null, null) && Arrays.equals(this.e, s3eVar.e) && Arrays.deepEquals(this.f, s3eVar.f) && Arrays.equals(this.h, s3eVar.h) && this.n == s3eVar.n) {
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
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 2, this.a, i);
        u3f.c(parcel, 3, this.b);
        u3f.g(parcel, 4, this.c);
        u3f.m(parcel, 5, this.d);
        u3f.g(parcel, 6, this.e);
        u3f.d(parcel, 7, this.f);
        u3f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        u3f.o(parcel, 9, this.h, i);
        u3f.s(parcel, r);
    }

    public s3e(jlf jlfVar, yme ymeVar) {
        this.a = jlfVar;
        this.r = ymeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
