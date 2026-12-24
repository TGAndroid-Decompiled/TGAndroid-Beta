package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v89 extends c4 {
    public static final Parcelable.Creator<v89> CREATOR = new ynd((byte) 24);
    public final String a;
    public final String b;
    public final ste c;
    public final k60 d;
    public final j60 e;
    public final l60 f;
    public final h60 h;
    public final String n;

    public v89(String str, String str2, byte[] bArr, k60 k60Var, j60 j60Var, l60 l60Var, h60 h60Var, String str3) {
        ste o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = ste.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((k60Var != null && j60Var == null && l60Var == null) || ((k60Var == null && j60Var != null && l60Var == null) || (k60Var == null && j60Var == null && l60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        saf.a("Must provide a response object.", z);
        if (l60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        saf.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = k60Var;
        this.e = j60Var;
        this.f = l60Var;
        this.h = h60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v89) {
            v89 v89Var = (v89) obj;
            if (p9f.a(this.a, v89Var.a) && p9f.a(this.b, v89Var.b) && p9f.a(this.c, v89Var.c) && p9f.a(this.d, v89Var.d) && p9f.a(this.e, v89Var.e) && p9f.a(this.f, v89Var.f) && p9f.a(this.h, v89Var.h) && p9f.a(this.n, v89Var.n)) {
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
        ste steVar = this.c;
        if (steVar == null) {
            p = null;
        } else {
            p = steVar.p();
        }
        String b = e7e.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = m0c.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        j47.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        j47.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        p1f p1fVar = (p1f) a1f.b.a.a;
        p1f.a.b();
        throw null;
    }
}
