package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class d33 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        dob dobVar = (dob) view;
        dobVar.c(ebcVar.m, ebcVar.o, !ebcVar.j);
        osa osaVar = dobVar.a;
        if (ebcVar.m instanceof SpannableStringBuilder) {
            osaVar.setTextSize(1, 13.0f);
            osaVar.setTranslationY(hm.L(2.0f));
            osaVar.setTypeface(hm.n1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        dob dobVar = new dob(wqbVar, context, true);
        asb.h(brb.d6, wqbVar, dobVar);
        Drawable mutate = context.getDrawable(2131232109).mutate();
        asb.x(dobVar, mutate, brb.L6, wqbVar, PorterDuff.Mode.MULTIPLY);
        dobVar.setImage(mutate);
        dobVar.setImageClickListener(new tc1(this, context, dobVar));
        return dobVar;
    }
}
