package defpackage;

import android.content.Context;
public final class rq8 implements zy8 {
    public final byte a = 0;
    public final zy8 b;
    public final jj3 c;

    public rq8(jj3 jj3Var, zy8 zy8Var) {
        this.c = jj3Var;
        this.b = zy8Var;
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        jj3 jj3Var = this.c;
        zy8 zy8Var = this.b;
        switch (b) {
            case 0:
                return new qq8((Context) jj3Var.b, (mfc) zy8Var.mo24get());
            default:
                return new kc9((sr) zy8Var.mo24get(), (vx2) jj3Var.b);
        }
    }

    public rq8(zy8 zy8Var, jj3 jj3Var) {
        this.b = zy8Var;
        this.c = jj3Var;
    }
}
