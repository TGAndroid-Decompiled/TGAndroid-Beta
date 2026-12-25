package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class iw6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public iw6(j81 j81Var, iw6 iw6Var, String str) {
        this.a = (byte) 0;
        this.b = j81Var;
        this.c = iw6Var;
        this.d = str;
        this.e = new DataInputStream(j81Var);
    }

    public void a(hde hdeVar) {
        hdeVar.v(this);
    }

    public final void b(iw6 iw6Var) {
        iw6Var.g();
        iw6Var.e(this);
        iw6 iw6Var2 = (iw6) this.d;
        if (iw6Var2 != null) {
            iw6Var2.f = iw6Var;
            iw6Var.e = iw6Var2;
            this.d = iw6Var;
            return;
        }
        this.c = iw6Var;
        this.d = iw6Var;
    }

    public final hw6 c() {
        hj9 hj9Var;
        j81 j81Var = (j81) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        hw6 hw6Var = (hw6) this.f;
        if (hw6Var != null) {
            while (hw6Var.i() > 0) {
                if (((hj9) ((j81) hw6Var.b)).skip(hw6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            hj9Var = new hj9(j81Var, 16L, dataInputStream.readLong() - 16);
        } else {
            hj9Var = new hj9(j81Var, 8L, readInt - 8);
        }
        hw6 hw6Var2 = new hw6(hj9Var, this, str, (byte) 0);
        this.f = hw6Var2;
        return hw6Var2;
    }

    public final hw6 d(String str) {
        hw6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        fv3.e(jz6.o("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(iw6 iw6Var) {
        this.b = iw6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        iw6 iw6Var = (iw6) this.e;
        if (iw6Var != null) {
            iw6Var.f = (iw6) this.f;
        } else {
            iw6 iw6Var2 = (iw6) this.b;
            if (iw6Var2 != null) {
                iw6Var2.c = (iw6) this.f;
            }
        }
        iw6 iw6Var3 = (iw6) this.f;
        if (iw6Var3 != null) {
            iw6Var3.e = iw6Var;
        } else {
            iw6 iw6Var4 = (iw6) this.b;
            if (iw6Var4 != null) {
                iw6Var4.d = iw6Var;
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

    public iw6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
