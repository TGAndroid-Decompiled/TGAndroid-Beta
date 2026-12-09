package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class f43 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        qtb qtbVar = (qtb) view;
        qtbVar.c(sgcVar.m, sgcVar.o, !sgcVar.j);
        dya dyaVar = qtbVar.a;
        if (sgcVar.m instanceof SpannableStringBuilder) {
            dyaVar.setTextSize(1, 13.0f);
            dyaVar.setTranslationY(bm.M(2.0f));
            dyaVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        qtb qtbVar = new qtb(iwbVar, context, true);
        lxb.h(nwb.d6, iwbVar, qtbVar);
        Drawable mutate = context.getDrawable(2131232113).mutate();
        lxb.x(qtbVar, mutate, nwb.L6, iwbVar, PorterDuff.Mode.MULTIPLY);
        qtbVar.setImage(mutate);
        qtbVar.setImageClickListener(new cd1(this, context, qtbVar));
        return qtbVar;
    }
}
