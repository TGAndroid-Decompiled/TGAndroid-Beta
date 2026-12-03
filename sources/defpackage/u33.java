package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class u33 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        zqb zqbVar = (zqb) view;
        zqbVar.c(becVar.m, becVar.o, !becVar.j);
        kva kvaVar = zqbVar.a;
        if (becVar.m instanceof SpannableStringBuilder) {
            kvaVar.setTextSize(1, 13.0f);
            kvaVar.setTranslationY(ol.M(2.0f));
            kvaVar.setTypeface(ol.o1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        zqb zqbVar = new zqb(rtbVar, context, true);
        uub.h(wtb.d6, rtbVar, zqbVar);
        Drawable mutate = context.getDrawable(2131232111).mutate();
        uub.x(zqbVar, mutate, wtb.L6, rtbVar, PorterDuff.Mode.MULTIPLY);
        zqbVar.setImage(mutate);
        zqbVar.setImageClickListener(new rc1(this, context, zqbVar));
        return zqbVar;
    }
}
