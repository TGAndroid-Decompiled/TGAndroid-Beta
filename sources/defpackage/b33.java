package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class b33 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        hqb hqbVar = (hqb) view;
        hqbVar.c(hdcVar.m, hdcVar.o, !hdcVar.j);
        sua suaVar = hqbVar.a;
        if (hdcVar.m instanceof SpannableStringBuilder) {
            suaVar.setTextSize(1, 13.0f);
            suaVar.setTranslationY(gl.M(2.0f));
            suaVar.setTypeface(gl.o1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        hqb hqbVar = new hqb(atbVar, context, true);
        cub.h(etb.d6, atbVar, hqbVar);
        Drawable mutate = context.getDrawable(2131232111).mutate();
        cub.x(hqbVar, mutate, etb.L6, atbVar, PorterDuff.Mode.MULTIPLY);
        hqbVar.setImage(mutate);
        hqbVar.setImageClickListener(new fc1(this, context, hqbVar));
        return hqbVar;
    }
}
