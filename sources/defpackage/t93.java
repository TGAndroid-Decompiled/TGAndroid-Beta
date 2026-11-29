package defpackage;

import java.io.File;
public final class t93 extends x06 implements ws4 {
    public final byte b;
    public final Object c;

    public t93(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                w93 w93Var = (w93) this.c;
                if (th != null) {
                    w93Var.h.G(new yi4(th));
                }
                if (w93Var.j.b != jh5.d) {
                    ((he4) w93Var.j.getValue()).close();
                }
                return icc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new fl7(((dy2) this.c).a, file);
        }
    }
}
