package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class p63 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        rod rodVar = (rod) view;
        rodVar.c(lceVar.m, lceVar.o, !lceVar.j);
        x8b x8bVar = rodVar.a;
        if (lceVar.m instanceof SpannableStringBuilder) {
            x8bVar.setTextSize(1, 13.0f);
            x8bVar.setTranslationY(an.M(2.0f));
            x8bVar.setTypeface(an.r1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        rod rodVar = new rod(krdVar, context, true);
        qsd.h(ord.X5, krdVar, rodVar);
        Drawable mutate = context.getDrawable(2131232118).mutate();
        qsd.x(rodVar, mutate, ord.F6, krdVar, PorterDuff.Mode.MULTIPLY);
        rodVar.setImage(mutate);
        rodVar.setImageClickListener(new pe1(this, context, rodVar));
        return rodVar;
    }
}
