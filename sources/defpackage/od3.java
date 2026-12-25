package defpackage;

import java.io.File;
public final class od3 extends ac6 implements a15 {
    public final byte b;
    public final Object c;

    public od3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                rd3 rd3Var = (rd3) this.c;
                if (th != null) {
                    rd3Var.h.h0(new oq4(th));
                }
                if (rd3Var.j.b != jxe.c) {
                    ((wl4) rd3Var.j.getValue()).close();
                }
                return etc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new hw7(((t13) this.c).a, file);
        }
    }
}
