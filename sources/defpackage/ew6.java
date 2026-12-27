package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class ew6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ew6(f81 f81Var, ew6 ew6Var, String str) {
        this.a = (byte) 0;
        this.b = f81Var;
        this.c = ew6Var;
        this.d = str;
        this.e = new DataInputStream(f81Var);
    }

    public void a(wxf wxfVar) {
        wxfVar.v(this);
    }

    public final void b(ew6 ew6Var) {
        ew6Var.g();
        ew6Var.e(this);
        ew6 ew6Var2 = (ew6) this.d;
        if (ew6Var2 != null) {
            ew6Var2.f = ew6Var;
            ew6Var.e = ew6Var2;
            this.d = ew6Var;
            return;
        }
        this.c = ew6Var;
        this.d = ew6Var;
    }

    public final dw6 c() {
        ck9 ck9Var;
        f81 f81Var = (f81) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        dw6 dw6Var = (dw6) this.f;
        if (dw6Var != null) {
            while (dw6Var.i() > 0) {
                if (((ck9) ((f81) dw6Var.b)).skip(dw6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            ck9Var = new ck9(f81Var, 16L, dataInputStream.readLong() - 16);
        } else {
            ck9Var = new ck9(f81Var, 8L, readInt - 8);
        }
        dw6 dw6Var2 = new dw6(ck9Var, this, str, (byte) 0);
        this.f = dw6Var2;
        return dw6Var2;
    }

    public final dw6 d(String str) {
        dw6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        po6.o(qz6.o("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(ew6 ew6Var) {
        this.b = ew6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        ew6 ew6Var = (ew6) this.e;
        if (ew6Var != null) {
            ew6Var.f = (ew6) this.f;
        } else {
            ew6 ew6Var2 = (ew6) this.b;
            if (ew6Var2 != null) {
                ew6Var2.c = (ew6) this.f;
            }
        }
        ew6 ew6Var3 = (ew6) this.f;
        if (ew6Var3 != null) {
            ew6Var3.e = ew6Var;
        } else {
            ew6 ew6Var4 = (ew6) this.b;
            if (ew6Var4 != null) {
                ew6Var4.d = ew6Var;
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

    public ew6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
