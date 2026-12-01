package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class b33 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        cqb cqbVar = (cqb) view;
        cqbVar.c(cdcVar.m, cdcVar.o, !cdcVar.j);
        oua ouaVar = cqbVar.a;
        if (cdcVar.m instanceof SpannableStringBuilder) {
            ouaVar.setTextSize(1, 13.0f);
            ouaVar.setTranslationY(gl.M(2.0f));
            ouaVar.setTypeface(gl.o1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        cqb cqbVar = new cqb(vsbVar, context, true);
        xtb.h(zsb.d6, vsbVar, cqbVar);
        Drawable mutate = context.getDrawable(2131232111).mutate();
        xtb.x(cqbVar, mutate, zsb.L6, vsbVar, PorterDuff.Mode.MULTIPLY);
        cqbVar.setImage(mutate);
        cqbVar.setImageClickListener(new fc1(this, context, cqbVar));
        return cqbVar;
    }
}
