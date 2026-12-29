package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class rq6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public rq6(c71 c71Var, rq6 rq6Var, String str) {
        this.a = (byte) 0;
        this.b = c71Var;
        this.c = rq6Var;
        this.d = str;
        this.e = new DataInputStream(c71Var);
    }

    public void a(xrg xrgVar) {
        xrgVar.v(this);
    }

    public final void b(rq6 rq6Var) {
        rq6Var.g();
        rq6Var.e(this);
        rq6 rq6Var2 = (rq6) this.d;
        if (rq6Var2 != null) {
            rq6Var2.f = rq6Var;
            rq6Var.e = rq6Var2;
            this.d = rq6Var;
            return;
        }
        this.c = rq6Var;
        this.d = rq6Var;
    }

    public final qq6 c() {
        uc9 uc9Var;
        c71 c71Var = (c71) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        qq6 qq6Var = (qq6) this.f;
        if (qq6Var != null) {
            while (qq6Var.i() > 0) {
                if (((uc9) ((c71) qq6Var.b)).skip(qq6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            uc9Var = new uc9(c71Var, 16L, dataInputStream.readLong() - 16);
        } else {
            uc9Var = new uc9(c71Var, 8L, readInt - 8);
        }
        qq6 qq6Var2 = new qq6(uc9Var, this, str, (byte) 0);
        this.f = qq6Var2;
        return qq6Var2;
    }

    public final qq6 d(String str) {
        qq6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        ej6.n(zt6.p("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(rq6 rq6Var) {
        this.b = rq6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        rq6 rq6Var = (rq6) this.e;
        if (rq6Var != null) {
            rq6Var.f = (rq6) this.f;
        } else {
            rq6 rq6Var2 = (rq6) this.b;
            if (rq6Var2 != null) {
                rq6Var2.c = (rq6) this.f;
            }
        }
        rq6 rq6Var3 = (rq6) this.f;
        if (rq6Var3 != null) {
            rq6Var3.e = rq6Var;
        } else {
            rq6 rq6Var4 = (rq6) this.b;
            if (rq6Var4 != null) {
                rq6Var4.d = rq6Var;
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

    public rq6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
