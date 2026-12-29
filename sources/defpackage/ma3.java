package defpackage;

import java.io.File;
public final class ma3 extends y56 implements xw4 {
    public final byte b;
    public final Object c;

    public ma3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                pa3 pa3Var = (pa3) this.c;
                if (th != null) {
                    pa3Var.h.G(new om4(th));
                }
                if (pa3Var.j.b != ach.c) {
                    ((zh4) pa3Var.j.getValue()).close();
                }
                return a8f.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new sq7(((uy2) this.c).a, file);
        }
    }
}
