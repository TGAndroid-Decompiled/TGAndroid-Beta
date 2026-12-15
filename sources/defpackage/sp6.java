package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class sp6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sp6(u61 u61Var, sp6 sp6Var, String str) {
        this.a = (byte) 0;
        this.b = u61Var;
        this.c = sp6Var;
        this.d = str;
        this.e = new DataInputStream(u61Var);
    }

    public void a(l1e l1eVar) {
        l1eVar.v(this);
    }

    public final void b(sp6 sp6Var) {
        sp6Var.g();
        sp6Var.e(this);
        sp6 sp6Var2 = (sp6) this.d;
        if (sp6Var2 != null) {
            sp6Var2.f = sp6Var;
            sp6Var.e = sp6Var2;
            this.d = sp6Var;
            return;
        }
        this.c = sp6Var;
        this.d = sp6Var;
    }

    public final rp6 c() {
        pb9 pb9Var;
        u61 u61Var = (u61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        rp6 rp6Var = (rp6) this.f;
        if (rp6Var != null) {
            while (rp6Var.i() > 0) {
                if (((pb9) ((u61) rp6Var.b)).skip(rp6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            pb9Var = new pb9(u61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            pb9Var = new pb9(u61Var, 8L, readInt - 8);
        }
        rp6 rp6Var2 = new rp6(pb9Var, this, str, (byte) 0);
        this.f = rp6Var2;
        return rp6Var2;
    }

    public final rp6 d(String str) {
        rp6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        wu3.d(jo4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(sp6 sp6Var) {
        this.b = sp6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        sp6 sp6Var = (sp6) this.e;
        if (sp6Var != null) {
            sp6Var.f = (sp6) this.f;
        } else {
            sp6 sp6Var2 = (sp6) this.b;
            if (sp6Var2 != null) {
                sp6Var2.c = (sp6) this.f;
            }
        }
        sp6 sp6Var3 = (sp6) this.f;
        if (sp6Var3 != null) {
            sp6Var3.e = sp6Var;
        } else {
            sp6 sp6Var4 = (sp6) this.b;
            if (sp6Var4 != null) {
                sp6Var4.d = sp6Var;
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

    public sp6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
