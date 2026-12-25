package defpackage;

import android.content.Context;
public final class bwc extends vuc {
    public final z6c f0;
    public qr2 g0;
    public boolean h0;

    public bwc(Context context, z6c z6cVar) {
        super(6, 0, z6cVar, context, false, false);
        this.f0 = z6cVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-cn.O(0.33f));
        this.c.setTranslationY(-cn.O(0.67f));
    }

    @Override
    public final void i(int i) {
        qr2 qr2Var;
        super.i(i);
        if (this.h0 && (qr2Var = this.g0) != null) {
            this.a.setImageDrawable(qr2Var);
        }
    }
}
