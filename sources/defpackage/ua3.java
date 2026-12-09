package defpackage;

import java.io.File;
public final class ua3 extends s46 implements fv4 {
    public final byte b;
    public final Object c;

    public ua3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                xa3 xa3Var = (xa3) this.c;
                if (th != null) {
                    xa3Var.h.G(new el4(th));
                }
                if (xa3Var.j.b != dl5.d) {
                    ((pg4) xa3Var.j.getValue()).close();
                }
                return whc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new ap7(((ez2) this.c).a, file);
        }
    }
}
