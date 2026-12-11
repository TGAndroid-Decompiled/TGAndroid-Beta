package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class d43 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ltb ltbVar = (ltb) view;
        ltbVar.c(ggcVar.m, ggcVar.o, !ggcVar.j);
        xxa xxaVar = ltbVar.a;
        if (ggcVar.m instanceof SpannableStringBuilder) {
            xxaVar.setTextSize(1, 13.0f);
            xxaVar.setTranslationY(am.M(2.0f));
            xxaVar.setTypeface(am.q1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        ltb ltbVar = new ltb(ewbVar, context, true);
        hxb.h(jwb.d6, ewbVar, ltbVar);
        Drawable mutate = context.getDrawable(2131232113).mutate();
        hxb.x(ltbVar, mutate, jwb.L6, ewbVar, PorterDuff.Mode.MULTIPLY);
        ltbVar.setImage(mutate);
        ltbVar.setImageClickListener(new cd1(this, context, ltbVar));
        return ltbVar;
    }
}
