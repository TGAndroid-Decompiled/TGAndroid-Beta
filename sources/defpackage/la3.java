package defpackage;

import java.io.File;
public final class la3 extends y26 implements nu4 {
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
                    oa3Var.h.J(new nk4(th));
                }
                if (oa3Var.j.b != lj5.d) {
                    ((yf4) oa3Var.j.getValue()).close();
                }
                return gfc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new cn7(((vy2) this.c).a, file);
        }
    }
}
