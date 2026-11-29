package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m1e extends c4 {
    public static final Parcelable.Creator<m1e> CREATOR = new q6e((byte) 2);
    public final ejf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final j84[] h;
    public final boolean n;
    public final tke r;

    public m1e(ejf ejfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, j84[] j84VarArr) {
        this.a = ejfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = j84VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m1e) {
            m1e m1eVar = (m1e) obj;
            if (fye.a(this.a, m1eVar.a) && Arrays.equals(this.b, m1eVar.b) && Arrays.equals(this.c, m1eVar.c) && Arrays.equals(this.d, m1eVar.d) && fye.a(this.r, m1eVar.r) && fye.a(null, null) && fye.a(null, null) && Arrays.equals(this.e, m1eVar.e) && Arrays.deepEquals(this.f, m1eVar.f) && Arrays.equals(this.h, m1eVar.h) && this.n == m1eVar.n) {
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
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.c(parcel, 3, this.b);
        m1f.g(parcel, 4, this.c);
        m1f.m(parcel, 5, this.d);
        m1f.g(parcel, 6, this.e);
        m1f.d(parcel, 7, this.f);
        m1f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        m1f.o(parcel, 9, this.h, i);
        m1f.s(parcel, r);
    }

    public m1e(ejf ejfVar, tke tkeVar) {
        this.a = ejfVar;
        this.r = tkeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
