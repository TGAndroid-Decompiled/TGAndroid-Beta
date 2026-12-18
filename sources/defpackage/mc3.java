package defpackage;

import java.io.File;
public final class mc3 extends va6 implements xz4 {
    public final byte b;
    public final Object c;

    public mc3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                pc3 pc3Var = (pc3) this.c;
                if (th != null) {
                    pc3Var.h.i0(new kp4(th));
                }
                if (pc3Var.j.b != ewe.c) {
                    ((uk4) pc3Var.j.getValue()).close();
                }
                return fsc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new kv7(((t03) this.c).a, file);
        }
    }
}
