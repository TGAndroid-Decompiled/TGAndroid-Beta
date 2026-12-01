package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class em6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public em6(u51 u51Var, em6 em6Var, String str) {
        this.a = (byte) 0;
        this.b = u51Var;
        this.c = em6Var;
        this.d = str;
        this.e = new DataInputStream(u51Var);
    }

    public void a(cwd cwdVar) {
        cwdVar.v(this);
    }

    public final void b(em6 em6Var) {
        em6Var.g();
        em6Var.e(this);
        em6 em6Var2 = (em6) this.d;
        if (em6Var2 != null) {
            em6Var2.f = em6Var;
            em6Var.e = em6Var2;
            this.d = em6Var;
            return;
        }
        this.c = em6Var;
        this.d = em6Var;
    }

    public final dm6 c() {
        e79 e79Var;
        u51 u51Var = (u51) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        dm6 dm6Var = (dm6) this.f;
        if (dm6Var != null) {
            while (dm6Var.i() > 0) {
                if (((e79) ((u51) dm6Var.b)).skip(dm6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            e79Var = new e79(u51Var, 16L, dataInputStream.readLong() - 16);
        } else {
            e79Var = new e79(u51Var, 8L, readInt - 8);
        }
        dm6 dm6Var2 = new dm6(e79Var, this, str, (byte) 0);
        this.f = dm6Var2;
        return dm6Var2;
    }

    public final dm6 d(String str) {
        dm6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        dt3.e(nf4.r("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(em6 em6Var) {
        this.b = em6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        em6 em6Var = (em6) this.e;
        if (em6Var != null) {
            em6Var.f = (em6) this.f;
        } else {
            em6 em6Var2 = (em6) this.b;
            if (em6Var2 != null) {
                em6Var2.c = (em6) this.f;
            }
        }
        em6 em6Var3 = (em6) this.f;
        if (em6Var3 != null) {
            em6Var3.e = em6Var;
        } else {
            em6 em6Var4 = (em6) this.b;
            if (em6Var4 != null) {
                em6Var4.d = em6Var;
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

    public em6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
