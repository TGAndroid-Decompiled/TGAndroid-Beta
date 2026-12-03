package defpackage;

import android.view.View;
public final class mk1 extends u51 {
    public final byte k;
    public final Object l;

    public mk1(rx8 rx8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = rx8Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((md2) obj).r2();
                return;
            case 1:
                ((md2) obj).r2();
                return;
            default:
                ((rx8) obj).invalidateSelf();
                return;
        }
    }

    public mk1(md2 md2Var, md2 md2Var2, byte b) {
        super(md2Var);
        this.k = b;
        this.l = md2Var2;
    }
}
