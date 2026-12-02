package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class u33 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        arb arbVar = (arb) view;
        arbVar.c(cecVar.m, cecVar.o, !cecVar.j);
        lva lvaVar = arbVar.a;
        if (cecVar.m instanceof SpannableStringBuilder) {
            lvaVar.setTextSize(1, 13.0f);
            lvaVar.setTranslationY(ol.M(2.0f));
            lvaVar.setTypeface(ol.o1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        arb arbVar = new arb(stbVar, context, true);
        vub.h(xtb.d6, stbVar, arbVar);
        Drawable mutate = context.getDrawable(2131232111).mutate();
        vub.x(arbVar, mutate, xtb.L6, stbVar, PorterDuff.Mode.MULTIPLY);
        arbVar.setImage(mutate);
        arbVar.setImageClickListener(new rc1(this, context, arbVar));
        return arbVar;
    }
}
