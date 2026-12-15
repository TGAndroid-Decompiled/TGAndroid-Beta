package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class pp6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public pp6(u61 u61Var, pp6 pp6Var, String str) {
        this.a = (byte) 0;
        this.b = u61Var;
        this.c = pp6Var;
        this.d = str;
        this.e = new DataInputStream(u61Var);
    }

    public void a(z0e z0eVar) {
        z0eVar.v(this);
    }

    public final void b(pp6 pp6Var) {
        pp6Var.g();
        pp6Var.e(this);
        pp6 pp6Var2 = (pp6) this.d;
        if (pp6Var2 != null) {
            pp6Var2.f = pp6Var;
            pp6Var.e = pp6Var2;
            this.d = pp6Var;
            return;
        }
        this.c = pp6Var;
        this.d = pp6Var;
    }

    public final op6 c() {
        lb9 lb9Var;
        u61 u61Var = (u61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        op6 op6Var = (op6) this.f;
        if (op6Var != null) {
            while (op6Var.i() > 0) {
                if (((lb9) ((u61) op6Var.b)).skip(op6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            lb9Var = new lb9(u61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            lb9Var = new lb9(u61Var, 8L, readInt - 8);
        }
        op6 op6Var2 = new op6(lb9Var, this, str, (byte) 0);
        this.f = op6Var2;
        return op6Var2;
    }

    public final op6 d(String str) {
        op6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        tu3.d(go4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(pp6 pp6Var) {
        this.b = pp6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        pp6 pp6Var = (pp6) this.e;
        if (pp6Var != null) {
            pp6Var.f = (pp6) this.f;
        } else {
            pp6 pp6Var2 = (pp6) this.b;
            if (pp6Var2 != null) {
                pp6Var2.c = (pp6) this.f;
            }
        }
        pp6 pp6Var3 = (pp6) this.f;
        if (pp6Var3 != null) {
            pp6Var3.e = pp6Var;
        } else {
            pp6 pp6Var4 = (pp6) this.b;
            if (pp6Var4 != null) {
                pp6Var4.d = pp6Var;
            }
        }
        this.b = null;
        this.f = null;
        this.e = null;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return getClass().getSimpleName() + "{" + f() + "}";
            default:
                return super.toString();
        }
    }

    public pp6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
