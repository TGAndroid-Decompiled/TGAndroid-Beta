package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class fm6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public fm6(u51 u51Var, fm6 fm6Var, String str) {
        this.a = (byte) 0;
        this.b = u51Var;
        this.c = fm6Var;
        this.d = str;
        this.e = new DataInputStream(u51Var);
    }

    public void a(bwd bwdVar) {
        bwdVar.v(this);
    }

    public final void b(fm6 fm6Var) {
        fm6Var.g();
        fm6Var.e(this);
        fm6 fm6Var2 = (fm6) this.d;
        if (fm6Var2 != null) {
            fm6Var2.f = fm6Var;
            fm6Var.e = fm6Var2;
            this.d = fm6Var;
            return;
        }
        this.c = fm6Var;
        this.d = fm6Var;
    }

    public final em6 c() {
        c79 c79Var;
        u51 u51Var = (u51) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        em6 em6Var = (em6) this.f;
        if (em6Var != null) {
            while (em6Var.i() > 0) {
                if (((c79) ((u51) em6Var.b)).skip(em6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            c79Var = new c79(u51Var, 16L, dataInputStream.readLong() - 16);
        } else {
            c79Var = new c79(u51Var, 8L, readInt - 8);
        }
        em6 em6Var2 = new em6(c79Var, this, str, (byte) 0);
        this.f = em6Var2;
        return em6Var2;
    }

    public final em6 d(String str) {
        em6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        et3.d(of4.r("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(fm6 fm6Var) {
        this.b = fm6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        fm6 fm6Var = (fm6) this.e;
        if (fm6Var != null) {
            fm6Var.f = (fm6) this.f;
        } else {
            fm6 fm6Var2 = (fm6) this.b;
            if (fm6Var2 != null) {
                fm6Var2.c = (fm6) this.f;
            }
        }
        fm6 fm6Var3 = (fm6) this.f;
        if (fm6Var3 != null) {
            fm6Var3.e = fm6Var;
        } else {
            fm6 fm6Var4 = (fm6) this.b;
            if (fm6Var4 != null) {
                fm6Var4.d = fm6Var;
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

    public fm6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
