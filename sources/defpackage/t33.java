package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class t33 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        zie zieVar = (zie) view;
        zieVar.c(v6fVar.m, v6fVar.o, !v6fVar.j);
        qza qzaVar = zieVar.a;
        if (v6fVar.m instanceof SpannableStringBuilder) {
            qzaVar.setTextSize(1, 13.0f);
            qzaVar.setTranslationY(nm.M(2.0f));
            qzaVar.setTypeface(nm.r1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        zie zieVar = new zie(uleVar, context, true);
        ane.h(yle.X5, uleVar, zieVar);
        Drawable mutate = context.getDrawable(2131232118).mutate();
        ane.x(zieVar, mutate, yle.F6, uleVar, PorterDuff.Mode.MULTIPLY);
        zieVar.setImage(mutate);
        zieVar.setImageClickListener(new hd1(this, context, zieVar));
        return zieVar;
    }
}
