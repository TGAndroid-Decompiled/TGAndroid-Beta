package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class lw6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public lw6(l81 l81Var, lw6 lw6Var, String str) {
        this.a = (byte) 0;
        this.b = l81Var;
        this.c = lw6Var;
        this.d = str;
        this.e = new DataInputStream(l81Var);
    }

    public void a(lee leeVar) {
        leeVar.v(this);
    }

    public final void b(lw6 lw6Var) {
        lw6Var.g();
        lw6Var.e(this);
        lw6 lw6Var2 = (lw6) this.d;
        if (lw6Var2 != null) {
            lw6Var2.f = lw6Var;
            lw6Var.e = lw6Var2;
            this.d = lw6Var;
            return;
        }
        this.c = lw6Var;
        this.d = lw6Var;
    }

    public final kw6 c() {
        hk9 hk9Var;
        l81 l81Var = (l81) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        kw6 kw6Var = (kw6) this.f;
        if (kw6Var != null) {
            while (kw6Var.i() > 0) {
                if (((hk9) ((l81) kw6Var.b)).skip(kw6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            hk9Var = new hk9(l81Var, 16L, dataInputStream.readLong() - 16);
        } else {
            hk9Var = new hk9(l81Var, 8L, readInt - 8);
        }
        kw6 kw6Var2 = new kw6(hk9Var, this, str, (byte) 0);
        this.f = kw6Var2;
        return kw6Var2;
    }

    public final kw6 d(String str) {
        kw6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        wo6.o(yz6.n("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(lw6 lw6Var) {
        this.b = lw6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        lw6 lw6Var = (lw6) this.e;
        if (lw6Var != null) {
            lw6Var.f = (lw6) this.f;
        } else {
            lw6 lw6Var2 = (lw6) this.b;
            if (lw6Var2 != null) {
                lw6Var2.c = (lw6) this.f;
            }
        }
        lw6 lw6Var3 = (lw6) this.f;
        if (lw6Var3 != null) {
            lw6Var3.e = lw6Var;
        } else {
            lw6 lw6Var4 = (lw6) this.b;
            if (lw6Var4 != null) {
                lw6Var4.d = lw6Var;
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

    public lw6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
