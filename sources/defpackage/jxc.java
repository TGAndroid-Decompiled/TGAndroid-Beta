package defpackage;

import android.content.Context;
public final class jxc extends ewc {
    public final h8c f0;
    public sr2 g0;
    public boolean h0;

    public jxc(Context context, h8c h8cVar) {
        super(6, 0, h8cVar, context, false, false);
        this.f0 = h8cVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-cn.O(0.33f));
        this.c.setTranslationY(-cn.O(0.67f));
    }

    @Override
    public final void i(int i) {
        sr2 sr2Var;
        super.i(i);
        if (this.h0 && (sr2Var = this.g0) != null) {
            this.a.setImageDrawable(sr2Var);
        }
    }
}
