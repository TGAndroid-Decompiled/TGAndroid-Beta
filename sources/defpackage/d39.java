package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d39 extends c4 {
    public static final Parcelable.Creator<d39> CREATOR = new dgd((byte) 24);
    public final String a;
    public final String b;
    public final xle c;
    public final y50 d;
    public final x50 e;
    public final z50 f;
    public final v50 h;
    public final String n;

    public d39(String str, String str2, byte[] bArr, y50 y50Var, x50 x50Var, z50 z50Var, v50 v50Var, String str3) {
        xle o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = xle.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((y50Var != null && x50Var == null && z50Var == null) || ((y50Var == null && x50Var != null && z50Var == null) || (y50Var == null && x50Var == null && z50Var != null))) {
            z = true;
        } else {
            z = false;
        }
        u2f.a("Must provide a response object.", z);
        if (z50Var != null || (str != null && o != null)) {
            z2 = true;
        }
        u2f.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = y50Var;
        this.e = x50Var;
        this.f = z50Var;
        this.h = v50Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d39) {
            d39 d39Var = (d39) obj;
            if (p1f.a(this.a, d39Var.a) && p1f.a(this.b, d39Var.b) && p1f.a(this.c, d39Var.c) && p1f.a(this.d, d39Var.d) && p1f.a(this.e, d39Var.e) && p1f.a(this.f, d39Var.f) && p1f.a(this.h, d39Var.h) && p1f.a(this.n, d39Var.n)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        byte[] p;
        xle xleVar = this.c;
        if (xleVar == null) {
            p = null;
        } else {
            p = xleVar.p();
        }
        String b = kzd.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = ttb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        my6.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        my6.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        ute uteVar = (ute) fte.b.a.a;
        ute.a.b();
        throw null;
    }
}
