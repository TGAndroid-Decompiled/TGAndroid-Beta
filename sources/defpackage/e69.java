package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e69 extends c4 {
    public static final Parcelable.Creator<e69> CREATOR = new rid((byte) 24);
    public final String a;
    public final String b;
    public final loe c;
    public final j60 d;
    public final i60 e;
    public final k60 f;
    public final g60 h;
    public final String n;

    public e69(String str, String str2, byte[] bArr, j60 j60Var, i60 i60Var, k60 k60Var, g60 g60Var, String str3) {
        loe o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = loe.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((j60Var != null && i60Var == null && k60Var == null) || ((j60Var == null && i60Var != null && k60Var == null) || (j60Var == null && i60Var == null && k60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        o5f.a("Must provide a response object.", z);
        if (k60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        o5f.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = j60Var;
        this.e = i60Var;
        this.f = k60Var;
        this.h = g60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e69) {
            e69 e69Var = (e69) obj;
            if (m4f.a(this.a, e69Var.a) && m4f.a(this.b, e69Var.b) && m4f.a(this.c, e69Var.c) && m4f.a(this.d, e69Var.d) && m4f.a(this.e, e69Var.e) && m4f.a(this.f, e69Var.f) && m4f.a(this.h, e69Var.h) && m4f.a(this.n, e69Var.n)) {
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
        loe loeVar = this.c;
        if (loeVar == null) {
            p = null;
        } else {
            p = loeVar.p();
        }
        String b = x1e.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = kwb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        j07.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        j07.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        iwe iweVar = (iwe) tve.b.a.a;
        iwe.a.b();
        throw null;
    }
}
