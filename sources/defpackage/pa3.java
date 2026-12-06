package defpackage;

import java.io.File;
public final class pa3 extends m36 implements av4 {
    public final byte b;
    public final Object c;

    public pa3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                sa3 sa3Var = (sa3) this.c;
                if (th != null) {
                    sa3Var.h.K(new al4(th));
                }
                if (sa3Var.j.b != zj5.d) {
                    ((lg4) sa3Var.j.getValue()).close();
                }
                return chc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new tn7(((zy2) this.c).a, file);
        }
    }
}
