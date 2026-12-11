package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class uo6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public uo6(r61 r61Var, uo6 uo6Var, String str) {
        this.a = (byte) 0;
        this.b = r61Var;
        this.c = uo6Var;
        this.d = str;
        this.e = new DataInputStream(r61Var);
    }

    public void a(hzd hzdVar) {
        hzdVar.v(this);
    }

    public final void b(uo6 uo6Var) {
        uo6Var.g();
        uo6Var.e(this);
        uo6 uo6Var2 = (uo6) this.d;
        if (uo6Var2 != null) {
            uo6Var2.f = uo6Var;
            uo6Var.e = uo6Var2;
            this.d = uo6Var;
            return;
        }
        this.c = uo6Var;
        this.d = uo6Var;
    }

    public final to6 c() {
        ka9 ka9Var;
        r61 r61Var = (r61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        to6 to6Var = (to6) this.f;
        if (to6Var != null) {
            while (to6Var.i() > 0) {
                if (((ka9) ((r61) to6Var.b)).skip(to6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            ka9Var = new ka9(r61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            ka9Var = new ka9(r61Var, 8L, readInt - 8);
        }
        to6 to6Var2 = new to6(ka9Var, this, str, (byte) 0);
        this.f = to6Var2;
        return to6Var2;
    }

    public final to6 d(String str) {
        to6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        fu3.d(ah4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(uo6 uo6Var) {
        this.b = uo6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        uo6 uo6Var = (uo6) this.e;
        if (uo6Var != null) {
            uo6Var.f = (uo6) this.f;
        } else {
            uo6 uo6Var2 = (uo6) this.b;
            if (uo6Var2 != null) {
                uo6Var2.c = (uo6) this.f;
            }
        }
        uo6 uo6Var3 = (uo6) this.f;
        if (uo6Var3 != null) {
            uo6Var3.e = uo6Var;
        } else {
            uo6 uo6Var4 = (uo6) this.b;
            if (uo6Var4 != null) {
                uo6Var4.d = uo6Var;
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

    public uo6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
