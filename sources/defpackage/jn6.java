package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class jn6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jn6(h61 h61Var, jn6 jn6Var, String str) {
        this.a = (byte) 0;
        this.b = h61Var;
        this.c = jn6Var;
        this.d = str;
        this.e = new DataInputStream(h61Var);
    }

    public void a(qyd qydVar) {
        qydVar.v(this);
    }

    public final void b(jn6 jn6Var) {
        jn6Var.g();
        jn6Var.e(this);
        jn6 jn6Var2 = (jn6) this.d;
        if (jn6Var2 != null) {
            jn6Var2.f = jn6Var;
            jn6Var.e = jn6Var2;
            this.d = jn6Var;
            return;
        }
        this.c = jn6Var;
        this.d = jn6Var;
    }

    public final in6 c() {
        f99 f99Var;
        h61 h61Var = (h61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        in6 in6Var = (in6) this.f;
        if (in6Var != null) {
            while (in6Var.i() > 0) {
                if (((f99) ((h61) in6Var.b)).skip(in6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            f99Var = new f99(h61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            f99Var = new f99(h61Var, 8L, readInt - 8);
        }
        in6 in6Var2 = new in6(f99Var, this, str, (byte) 0);
        this.f = in6Var2;
        return in6Var2;
    }

    public final in6 d(String str) {
        in6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        zt3.d(tg4.r("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(jn6 jn6Var) {
        this.b = jn6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        jn6 jn6Var = (jn6) this.e;
        if (jn6Var != null) {
            jn6Var.f = (jn6) this.f;
        } else {
            jn6 jn6Var2 = (jn6) this.b;
            if (jn6Var2 != null) {
                jn6Var2.c = (jn6) this.f;
            }
        }
        jn6 jn6Var3 = (jn6) this.f;
        if (jn6Var3 != null) {
            jn6Var3.e = jn6Var;
        } else {
            jn6 jn6Var4 = (jn6) this.b;
            if (jn6Var4 != null) {
                jn6Var4.d = jn6Var;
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

    public jn6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
