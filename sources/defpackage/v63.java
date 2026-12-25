package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class v63 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        g4c g4cVar = (g4c) view;
        g4cVar.c(yrcVar.m, yrcVar.o, !yrcVar.j);
        f8b f8bVar = g4cVar.a;
        if (yrcVar.m instanceof SpannableStringBuilder) {
            f8bVar.setTextSize(1, 13.0f);
            f8bVar.setTranslationY(cn.M(2.0f));
            f8bVar.setTypeface(cn.r1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        g4c g4cVar = new g4c(z6cVar, context, true);
        f8c.h(d7c.X5, z6cVar, g4cVar);
        Drawable mutate = context.getDrawable(2131232118).mutate();
        f8c.x(g4cVar, mutate, d7c.F6, z6cVar, PorterDuff.Mode.MULTIPLY);
        g4cVar.setImage(mutate);
        g4cVar.setImageClickListener(new te1(this, context, g4cVar));
        return g4cVar;
    }
}
