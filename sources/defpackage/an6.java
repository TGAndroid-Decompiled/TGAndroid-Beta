package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class an6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public an6(q61 q61Var, an6 an6Var, String str) {
        this.a = (byte) 0;
        this.b = q61Var;
        this.c = an6Var;
        this.d = str;
        this.e = new DataInputStream(q61Var);
    }

    public void a(mzg mzgVar) {
        mzgVar.v(this);
    }

    public final void b(an6 an6Var) {
        an6Var.g();
        an6Var.e(this);
        an6 an6Var2 = (an6) this.d;
        if (an6Var2 != null) {
            an6Var2.f = an6Var;
            an6Var.e = an6Var2;
            this.d = an6Var;
            return;
        }
        this.c = an6Var;
        this.d = an6Var;
    }

    public final zm6 c() {
        m79 m79Var;
        q61 q61Var = (q61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        zm6 zm6Var = (zm6) this.f;
        if (zm6Var != null) {
            while (zm6Var.i() > 0) {
                if (((m79) ((q61) zm6Var.b)).skip(zm6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            m79Var = new m79(q61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            m79Var = new m79(q61Var, 8L, readInt - 8);
        }
        zm6 zm6Var2 = new zm6(m79Var, this, str, (byte) 0);
        this.f = zm6Var2;
        return zm6Var2;
    }

    public final zm6 d(String str) {
        zm6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        qf6.o(zo6.p("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(an6 an6Var) {
        this.b = an6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        an6 an6Var = (an6) this.e;
        if (an6Var != null) {
            an6Var.f = (an6) this.f;
        } else {
            an6 an6Var2 = (an6) this.b;
            if (an6Var2 != null) {
                an6Var2.c = (an6) this.f;
            }
        }
        an6 an6Var3 = (an6) this.f;
        if (an6Var3 != null) {
            an6Var3.e = an6Var;
        } else {
            an6 an6Var4 = (an6) this.b;
            if (an6Var4 != null) {
                an6Var4.d = an6Var;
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

    public an6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
