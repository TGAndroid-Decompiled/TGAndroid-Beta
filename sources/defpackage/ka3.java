package defpackage;

import java.io.File;
public final class ka3 extends h36 implements vu4 {
    public final byte b;
    public final Object c;

    public ka3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                na3 na3Var = (na3) this.c;
                if (th != null) {
                    na3Var.h.J(new yk4(th));
                }
                if (na3Var.j.b != tj5.d) {
                    ((hg4) na3Var.j.getValue()).close();
                }
                return vgc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new nn7(((uy2) this.c).a, file);
        }
    }
}
