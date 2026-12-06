package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v49 extends c4 {
    public static final Parcelable.Creator<v49> CREATOR = new yhd((byte) 24);
    public final String a;
    public final String b;
    public final sne c;
    public final e60 d;
    public final d60 e;
    public final f60 f;
    public final b60 h;
    public final String n;

    public v49(String str, String str2, byte[] bArr, e60 e60Var, d60 d60Var, f60 f60Var, b60 b60Var, String str3) {
        sne o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = sne.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((e60Var != null && d60Var == null && f60Var == null) || ((e60Var == null && d60Var != null && f60Var == null) || (e60Var == null && d60Var == null && f60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        r4f.a("Must provide a response object.", z);
        if (f60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        r4f.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = e60Var;
        this.e = d60Var;
        this.f = f60Var;
        this.h = b60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v49) {
            v49 v49Var = (v49) obj;
            if (o3f.a(this.a, v49Var.a) && o3f.a(this.b, v49Var.b) && o3f.a(this.c, v49Var.c) && o3f.a(this.d, v49Var.d) && o3f.a(this.e, v49Var.e) && o3f.a(this.f, v49Var.f) && o3f.a(this.h, v49Var.h) && o3f.a(this.n, v49Var.n)) {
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
        sne sneVar = this.c;
        if (sneVar == null) {
            p = null;
        } else {
            p = sneVar.p();
        }
        String b = e1e.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = pvb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        ez6.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        ez6.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        pve pveVar = (pve) ave.b.a.a;
        pve.a.b();
        throw null;
    }
}
