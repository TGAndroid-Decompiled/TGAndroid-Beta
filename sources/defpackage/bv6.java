package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class bv6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public bv6(l71 l71Var, bv6 bv6Var, String str) {
        this.a = (byte) 0;
        this.b = l71Var;
        this.c = bv6Var;
        this.d = str;
        this.e = new DataInputStream(l71Var);
    }

    public void a(ube ubeVar) {
        ubeVar.v(this);
    }

    public final void b(bv6 bv6Var) {
        bv6Var.g();
        bv6Var.e(this);
        bv6 bv6Var2 = (bv6) this.d;
        if (bv6Var2 != null) {
            bv6Var2.f = bv6Var;
            bv6Var.e = bv6Var2;
            this.d = bv6Var;
            return;
        }
        this.c = bv6Var;
        this.d = bv6Var;
    }

    public final av6 c() {
        ni9 ni9Var;
        l71 l71Var = (l71) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        av6 av6Var = (av6) this.f;
        if (av6Var != null) {
            while (av6Var.i() > 0) {
                if (((ni9) ((l71) av6Var.b)).skip(av6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            ni9Var = new ni9(l71Var, 16L, dataInputStream.readLong() - 16);
        } else {
            ni9Var = new ni9(l71Var, 8L, readInt - 8);
        }
        av6 av6Var2 = new av6(ni9Var, this, str, (byte) 0);
        this.f = av6Var2;
        return av6Var2;
    }

    public final av6 d(String str) {
        av6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        nn6.o(ny6.n("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(bv6 bv6Var) {
        this.b = bv6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        bv6 bv6Var = (bv6) this.e;
        if (bv6Var != null) {
            bv6Var.f = (bv6) this.f;
        } else {
            bv6 bv6Var2 = (bv6) this.b;
            if (bv6Var2 != null) {
                bv6Var2.c = (bv6) this.f;
            }
        }
        bv6 bv6Var3 = (bv6) this.f;
        if (bv6Var3 != null) {
            bv6Var3.e = bv6Var;
        } else {
            bv6 bv6Var4 = (bv6) this.b;
            if (bv6Var4 != null) {
                bv6Var4.d = bv6Var;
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

    public bv6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
