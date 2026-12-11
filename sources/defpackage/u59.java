package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u59 extends c4 {
    public static final Parcelable.Creator<u59> CREATOR = new jid((byte) 24);
    public final String a;
    public final String b;
    public final doe c;
    public final j60 d;
    public final i60 e;
    public final k60 f;
    public final g60 h;
    public final String n;

    public u59(String str, String str2, byte[] bArr, j60 j60Var, i60 i60Var, k60 k60Var, g60 g60Var, String str3) {
        doe o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = doe.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((j60Var != null && i60Var == null && k60Var == null) || ((j60Var == null && i60Var != null && k60Var == null) || (j60Var == null && i60Var == null && k60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        f5f.a("Must provide a response object.", z);
        if (k60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        f5f.a("Must provide id and rawId if not an error response.", z2);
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
        if (obj instanceof u59) {
            u59 u59Var = (u59) obj;
            if (d4f.a(this.a, u59Var.a) && d4f.a(this.b, u59Var.b) && d4f.a(this.c, u59Var.c) && d4f.a(this.d, u59Var.d) && d4f.a(this.e, u59Var.e) && d4f.a(this.f, u59Var.f) && d4f.a(this.h, u59Var.h) && d4f.a(this.n, u59Var.n)) {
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
        doe doeVar = this.c;
        if (doeVar == null) {
            p = null;
        } else {
            p = doeVar.p();
        }
        String b = q1e.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = gwb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        xz6.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        xz6.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        awe aweVar = (awe) lve.b.a.a;
        awe.a.b();
        throw null;
    }
}
