package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class f23 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        bse bseVar = (bse) view;
        bseVar.c(affVar.m, affVar.o, !affVar.j);
        ysa ysaVar = bseVar.a;
        if (affVar.m instanceof SpannableStringBuilder) {
            ysaVar.setTextSize(1, 13.0f);
            ysaVar.setTranslationY(pm.M(2.0f));
            ysaVar.setTypeface(pm.r1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        bse bseVar = new bse(wueVar, context, true);
        bwe.h(ave.X5, wueVar, bseVar);
        Drawable mutate = context.getDrawable(2131232118).mutate();
        bwe.x(bseVar, mutate, ave.F6, wueVar, PorterDuff.Mode.MULTIPLY);
        bseVar.setImage(mutate);
        bseVar.setImageClickListener(new sc1(this, context, bseVar));
        return bseVar;
    }
}
