package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class pn6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public pn6(m61 m61Var, pn6 pn6Var, String str) {
        this.a = (byte) 0;
        this.b = m61Var;
        this.c = pn6Var;
        this.d = str;
        this.e = new DataInputStream(m61Var);
    }

    public void a(vyd vydVar) {
        vydVar.v(this);
    }

    public final void b(pn6 pn6Var) {
        pn6Var.g();
        pn6Var.e(this);
        pn6 pn6Var2 = (pn6) this.d;
        if (pn6Var2 != null) {
            pn6Var2.f = pn6Var;
            pn6Var.e = pn6Var2;
            this.d = pn6Var;
            return;
        }
        this.c = pn6Var;
        this.d = pn6Var;
    }

    public final on6 c() {
        o99 o99Var;
        m61 m61Var = (m61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        on6 on6Var = (on6) this.f;
        if (on6Var != null) {
            while (on6Var.i() > 0) {
                if (((o99) ((m61) on6Var.b)).skip(on6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            o99Var = new o99(m61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            o99Var = new o99(m61Var, 8L, readInt - 8);
        }
        on6 on6Var2 = new on6(o99Var, this, str, (byte) 0);
        this.f = on6Var2;
        return on6Var2;
    }

    public final on6 d(String str) {
        on6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        du3.d(xg4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(pn6 pn6Var) {
        this.b = pn6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        pn6 pn6Var = (pn6) this.e;
        if (pn6Var != null) {
            pn6Var.f = (pn6) this.f;
        } else {
            pn6 pn6Var2 = (pn6) this.b;
            if (pn6Var2 != null) {
                pn6Var2.c = (pn6) this.f;
            }
        }
        pn6 pn6Var3 = (pn6) this.f;
        if (pn6Var3 != null) {
            pn6Var3.e = pn6Var;
        } else {
            pn6 pn6Var4 = (pn6) this.b;
            if (pn6Var4 != null) {
                pn6Var4.d = pn6Var;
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

    public pn6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
