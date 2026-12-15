package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class q43 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ivb ivbVar = (ivb) view;
        ivbVar.c(iicVar.m, iicVar.o, !iicVar.j);
        lza lzaVar = ivbVar.a;
        if (iicVar.m instanceof SpannableStringBuilder) {
            lzaVar.setTextSize(1, 13.0f);
            lzaVar.setTranslationY(bm.M(2.0f));
            lzaVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        ivb ivbVar = new ivb(aybVar, context, true);
        gzb.h(eyb.X5, aybVar, ivbVar);
        Drawable mutate = context.getDrawable(2131232113).mutate();
        gzb.x(ivbVar, mutate, eyb.F6, aybVar, PorterDuff.Mode.MULTIPLY);
        ivbVar.setImage(mutate);
        ivbVar.setImageClickListener(new fd1(this, context, ivbVar));
        return ivbVar;
    }
}
