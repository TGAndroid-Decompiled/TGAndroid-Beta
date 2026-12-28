package defpackage;

import java.io.File;
public final class la3 extends x56 implements ww4 {
    public final byte b;
    public final Object c;

    public la3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                oa3 oa3Var = (oa3) this.c;
                if (th != null) {
                    oa3Var.h.G(new nm4(th));
                }
                if (oa3Var.j.b != g8h.c) {
                    ((yh4) oa3Var.j.getValue()).close();
                }
                return j4f.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new np7(((sy2) this.c).a, file);
        }
    }
}
