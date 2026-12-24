package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class jq6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jq6(r61 r61Var, jq6 jq6Var, String str) {
        this.a = (byte) 0;
        this.b = r61Var;
        this.c = jq6Var;
        this.d = str;
        this.e = new DataInputStream(r61Var);
    }

    public void a(t4e t4eVar) {
        t4eVar.v(this);
    }

    public final void b(jq6 jq6Var) {
        jq6Var.g();
        jq6Var.e(this);
        jq6 jq6Var2 = (jq6) this.d;
        if (jq6Var2 != null) {
            jq6Var2.f = jq6Var;
            jq6Var.e = jq6Var2;
            this.d = jq6Var;
            return;
        }
        this.c = jq6Var;
        this.d = jq6Var;
    }

    public final iq6 c() {
        nd9 nd9Var;
        r61 r61Var = (r61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        iq6 iq6Var = (iq6) this.f;
        if (iq6Var != null) {
            while (iq6Var.i() > 0) {
                if (((nd9) ((r61) iq6Var.b)).skip(iq6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            nd9Var = new nd9(r61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            nd9Var = new nd9(r61Var, 8L, readInt - 8);
        }
        iq6 iq6Var2 = new iq6(nd9Var, this, str, (byte) 0);
        this.f = iq6Var2;
        return iq6Var2;
    }

    public final iq6 d(String str) {
        iq6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        vi6.l(ho4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(jq6 jq6Var) {
        this.b = jq6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        jq6 jq6Var = (jq6) this.e;
        if (jq6Var != null) {
            jq6Var.f = (jq6) this.f;
        } else {
            jq6 jq6Var2 = (jq6) this.b;
            if (jq6Var2 != null) {
                jq6Var2.c = (jq6) this.f;
            }
        }
        jq6 jq6Var3 = (jq6) this.f;
        if (jq6Var3 != null) {
            jq6Var3.e = jq6Var;
        } else {
            jq6 jq6Var4 = (jq6) this.b;
            if (jq6Var4 != null) {
                jq6Var4.d = jq6Var;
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

    public jq6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
