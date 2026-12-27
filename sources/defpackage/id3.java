package defpackage;

import java.io.File;
public final class id3 extends vb6 implements w05 {
    public final byte b;
    public final Object c;

    public id3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                ld3 ld3Var = (ld3) this.c;
                if (th != null) {
                    ld3Var.h.d1(new hq4(th));
                }
                if (ld3Var.j.b != yhg.c) {
                    ((rl4) ld3Var.j.getValue()).close();
                }
                return rde.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new rw7(((n13) this.c).a, file);
        }
    }
}
