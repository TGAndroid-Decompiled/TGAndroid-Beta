package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u4e extends c4 {
    public static final Parcelable.Creator<u4e> CREATOR = new y9e((byte) 2);
    public final mmf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final i94[] h;
    public final boolean n;
    public final aoe r;

    public u4e(mmf mmfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, i94[] i94VarArr) {
        this.a = mmfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = i94VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u4e) {
            u4e u4eVar = (u4e) obj;
            if (p1f.a(this.a, u4eVar.a) && Arrays.equals(this.b, u4eVar.b) && Arrays.equals(this.c, u4eVar.c) && Arrays.equals(this.d, u4eVar.d) && p1f.a(this.r, u4eVar.r) && p1f.a(null, null) && p1f.a(null, null) && Arrays.equals(this.e, u4eVar.e) && Arrays.deepEquals(this.f, u4eVar.f) && Arrays.equals(this.h, u4eVar.h) && this.n == u4eVar.n) {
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
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.c(parcel, 3, this.b);
        v4f.g(parcel, 4, this.c);
        v4f.m(parcel, 5, this.d);
        v4f.g(parcel, 6, this.e);
        v4f.d(parcel, 7, this.f);
        v4f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        v4f.o(parcel, 9, this.h, i);
        v4f.s(parcel, r);
    }

    public u4e(mmf mmfVar, aoe aoeVar) {
        this.a = mmfVar;
        this.r = aoeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
