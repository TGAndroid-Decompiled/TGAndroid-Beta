package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class hl6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public hl6(j51 j51Var, hl6 hl6Var, String str) {
        this.a = (byte) 0;
        this.b = j51Var;
        this.c = hl6Var;
        this.d = str;
        this.e = new DataInputStream(j51Var);
    }

    public void a(yud yudVar) {
        yudVar.v(this);
    }

    public final void b(hl6 hl6Var) {
        hl6Var.g();
        hl6Var.e(this);
        hl6 hl6Var2 = (hl6) this.d;
        if (hl6Var2 != null) {
            hl6Var2.f = hl6Var;
            hl6Var.e = hl6Var2;
            this.d = hl6Var;
            return;
        }
        this.c = hl6Var;
        this.d = hl6Var;
    }

    public final gl6 c() {
        a69 a69Var;
        j51 j51Var = (j51) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        gl6 gl6Var = (gl6) this.f;
        if (gl6Var != null) {
            while (gl6Var.i() > 0) {
                if (((a69) ((j51) gl6Var.b)).skip(gl6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            a69Var = new a69(j51Var, 16L, dataInputStream.readLong() - 16);
        } else {
            a69Var = new a69(j51Var, 8L, readInt - 8);
        }
        gl6 gl6Var2 = new gl6(a69Var, this, str, (byte) 0);
        this.f = gl6Var2;
        return gl6Var2;
    }

    public final gl6 d(String str) {
        gl6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        js3.e(se4.r("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(hl6 hl6Var) {
        this.b = hl6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        hl6 hl6Var = (hl6) this.e;
        if (hl6Var != null) {
            hl6Var.f = (hl6) this.f;
        } else {
            hl6 hl6Var2 = (hl6) this.b;
            if (hl6Var2 != null) {
                hl6Var2.c = (hl6) this.f;
            }
        }
        hl6 hl6Var3 = (hl6) this.f;
        if (hl6Var3 != null) {
            hl6Var3.e = hl6Var;
        } else {
            hl6 hl6Var4 = (hl6) this.b;
            if (hl6Var4 != null) {
                hl6Var4.d = hl6Var;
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

    public hl6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
