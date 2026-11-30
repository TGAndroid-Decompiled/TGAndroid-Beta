package defpackage;

import android.content.Context;
public final class h54 implements zy8 {
    public final byte a;
    public final jj3 b;

    public h54(jj3 jj3Var, byte b) {
        this.a = b;
        this.b = jj3Var;
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        jj3 jj3Var = this.b;
        switch (b) {
            case 0:
                return new g54((bz8) jj3Var.b);
            default:
                return new ec6((Context) jj3Var.b);
        }
    }
}
