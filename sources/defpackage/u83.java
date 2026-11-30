package defpackage;

import java.io.File;
public final class u83 extends c06 implements rs4 {
    public final byte b;
    public final Object c;

    public u83(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                x83 x83Var = (x83) this.c;
                if (th != null) {
                    x83Var.h.H(new pi4(th));
                }
                if (x83Var.j.b != og5.d) {
                    ((ae4) x83Var.j.getValue()).close();
                }
                return xbc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new kk7(((gx2) this.c).a, file);
        }
    }
}
