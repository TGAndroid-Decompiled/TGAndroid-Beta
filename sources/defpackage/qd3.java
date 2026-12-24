package defpackage;

import java.io.File;
public final class qd3 extends dc6 implements c15 {
    public final byte b;
    public final Object c;

    public qd3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                td3 td3Var = (td3) this.c;
                if (th != null) {
                    td3Var.h.h0(new qq4(th));
                }
                if (td3Var.j.b != sye.c) {
                    ((yl4) td3Var.j.getValue()).close();
                }
                return nuc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new vw7(((v13) this.c).a, file);
        }
    }
}
