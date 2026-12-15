package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class up6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public up6(u61 u61Var, up6 up6Var, String str) {
        this.a = (byte) 0;
        this.b = u61Var;
        this.c = up6Var;
        this.d = str;
        this.e = new DataInputStream(u61Var);
    }

    public void a(n1e n1eVar) {
        n1eVar.v(this);
    }

    public final void b(up6 up6Var) {
        up6Var.g();
        up6Var.e(this);
        up6 up6Var2 = (up6) this.d;
        if (up6Var2 != null) {
            up6Var2.f = up6Var;
            up6Var.e = up6Var2;
            this.d = up6Var;
            return;
        }
        this.c = up6Var;
        this.d = up6Var;
    }

    public final tp6 c() {
        rb9 rb9Var;
        u61 u61Var = (u61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        tp6 tp6Var = (tp6) this.f;
        if (tp6Var != null) {
            while (tp6Var.i() > 0) {
                if (((rb9) ((u61) tp6Var.b)).skip(tp6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            rb9Var = new rb9(u61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            rb9Var = new rb9(u61Var, 8L, readInt - 8);
        }
        tp6 tp6Var2 = new tp6(rb9Var, this, str, (byte) 0);
        this.f = tp6Var2;
        return tp6Var2;
    }

    public final tp6 d(String str) {
        tp6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        wu3.d(jo4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(up6 up6Var) {
        this.b = up6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        up6 up6Var = (up6) this.e;
        if (up6Var != null) {
            up6Var.f = (up6) this.f;
        } else {
            up6 up6Var2 = (up6) this.b;
            if (up6Var2 != null) {
                up6Var2.c = (up6) this.f;
            }
        }
        up6 up6Var3 = (up6) this.f;
        if (up6Var3 != null) {
            up6Var3.e = up6Var;
        } else {
            up6 up6Var4 = (up6) this.b;
            if (up6Var4 != null) {
                up6Var4.d = up6Var;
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

    public up6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
