package defpackage;

import java.io.File;
public final class bb3 extends c66 implements aw4 {
    public final byte b;
    public final Object c;

    public bb3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                eb3 eb3Var = (eb3) this.c;
                if (th != null) {
                    eb3Var.h.W(new pl4(th));
                }
                if (eb3Var.j.b != nm5.d) {
                    ((ch4) eb3Var.j.getValue()).close();
                }
                return emc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new rq7(((lz2) this.c).a, file);
        }
    }
}
