package defpackage;

import java.io.File;
public final class r93 extends c26 implements st4 {
    public final byte b;
    public final Object c;

    public r93(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                u93 u93Var = (u93) this.c;
                if (th != null) {
                    u93Var.h.F(new tj4(th));
                }
                if (u93Var.j.b != pi5.d) {
                    ((bf4) u93Var.j.getValue()).close();
                }
                return gec.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new lm7(((by2) this.c).a, file);
        }
    }
}
