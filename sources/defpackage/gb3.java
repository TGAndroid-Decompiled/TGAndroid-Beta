package defpackage;

import java.io.File;
public final class gb3 extends q56 implements vv4 {
    public final byte b;
    public final Object c;

    public gb3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                jb3 jb3Var = (jb3) this.c;
                if (th != null) {
                    jb3Var.h.W(new tl4(th));
                }
                if (jb3Var.j.b != cm5.d) {
                    ((fh4) jb3Var.j.getValue()).close();
                }
                return qjc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new pp7(((oz2) this.c).a, file);
        }
    }
}
