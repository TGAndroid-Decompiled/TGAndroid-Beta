package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v3e extends c4 {
    public static final Parcelable.Creator<v3e> CREATOR = new z8e((byte) 2);
    public final mlf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final n84[] h;
    public final boolean n;
    public final bne r;

    public v3e(mlf mlfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, n84[] n84VarArr) {
        this.a = mlfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = n84VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v3e) {
            v3e v3eVar = (v3e) obj;
            if (r0f.a(this.a, v3eVar.a) && Arrays.equals(this.b, v3eVar.b) && Arrays.equals(this.c, v3eVar.c) && Arrays.equals(this.d, v3eVar.d) && r0f.a(this.r, v3eVar.r) && r0f.a(null, null) && r0f.a(null, null) && Arrays.equals(this.e, v3eVar.e) && Arrays.deepEquals(this.f, v3eVar.f) && Arrays.equals(this.h, v3eVar.h) && this.n == v3eVar.n) {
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
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        x3f.c(parcel, 3, this.b);
        x3f.g(parcel, 4, this.c);
        x3f.m(parcel, 5, this.d);
        x3f.g(parcel, 6, this.e);
        x3f.d(parcel, 7, this.f);
        x3f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        x3f.o(parcel, 9, this.h, i);
        x3f.s(parcel, r);
    }

    public v3e(mlf mlfVar, bne bneVar) {
        this.a = mlfVar;
        this.r = bneVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
