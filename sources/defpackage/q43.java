package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class q43 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        zub zubVar = (zub) view;
        zubVar.c(zhcVar.m, zhcVar.o, !zhcVar.j);
        hza hzaVar = zubVar.a;
        if (zhcVar.m instanceof SpannableStringBuilder) {
            hzaVar.setTextSize(1, 13.0f);
            hzaVar.setTranslationY(bm.M(2.0f));
            hzaVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        zub zubVar = new zub(rxbVar, context, true);
        xyb.h(vxb.X5, rxbVar, zubVar);
        Drawable mutate = context.getDrawable(2131232113).mutate();
        xyb.x(zubVar, mutate, vxb.F6, rxbVar, PorterDuff.Mode.MULTIPLY);
        zubVar.setImage(mutate);
        zubVar.setImageClickListener(new fd1(this, context, zubVar));
        return zubVar;
    }
}
