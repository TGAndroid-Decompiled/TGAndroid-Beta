package defpackage;

import java.io.File;
public final class sa3 extends p46 implements dv4 {
    public final byte b;
    public final Object c;

    public sa3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                va3 va3Var = (va3) this.c;
                if (th != null) {
                    va3Var.h.I(new el4(th));
                }
                if (va3Var.j.b != cl5.d) {
                    ((og4) va3Var.j.getValue()).close();
                }
                return mhc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new no7(((bz2) this.c).a, file);
        }
    }
}
