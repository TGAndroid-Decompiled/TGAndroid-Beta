package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e39 extends c4 {
    public static final Parcelable.Creator<e39> CREATOR = new egd((byte) 24);
    public final String a;
    public final String b;
    public final yle c;
    public final y50 d;
    public final x50 e;
    public final z50 f;
    public final v50 h;
    public final String n;

    public e39(String str, String str2, byte[] bArr, y50 y50Var, x50 x50Var, z50 z50Var, v50 v50Var, String str3) {
        yle o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = yle.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((y50Var != null && x50Var == null && z50Var == null) || ((y50Var == null && x50Var != null && z50Var == null) || (y50Var == null && x50Var == null && z50Var != null))) {
            z = true;
        } else {
            z = false;
        }
        v2f.a("Must provide a response object.", z);
        if (z50Var != null || (str != null && o != null)) {
            z2 = true;
        }
        v2f.a("Must provide id and rawId if not an error response.", z2);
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
        if (obj instanceof e39) {
            e39 e39Var = (e39) obj;
            if (q1f.a(this.a, e39Var.a) && q1f.a(this.b, e39Var.b) && q1f.a(this.c, e39Var.c) && q1f.a(this.d, e39Var.d) && q1f.a(this.e, e39Var.e) && q1f.a(this.f, e39Var.f) && q1f.a(this.h, e39Var.h) && q1f.a(this.n, e39Var.n)) {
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
        yle yleVar = this.c;
        if (yleVar == null) {
            p = null;
        } else {
            p = yleVar.p();
        }
        String b = lzd.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = utb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        ny6.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        ny6.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        vte vteVar = (vte) gte.b.a.a;
        vte.a.b();
        throw null;
    }
}
