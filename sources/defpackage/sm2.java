package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class sm2 extends FrameLayout {
    public final jo a;
    public final View b;
    public final wqb c;

    public sm2(Context context, wqb wqbVar) {
        super(context);
        int i;
        this.c = wqbVar;
        jo joVar = new jo(context, false, false, false);
        this.a = joVar;
        int i2 = brb.G6;
        asb.U(joVar, i2, wqbVar);
        joVar.setTextSize(hm.L(14.0f));
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        joVar.setGravity(i);
        joVar.setImportantForAccessibility(2);
        joVar.setOnWidthUpdatedListener(new rd2(this, (byte) 9));
        addView(joVar, dve.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230872).mutate();
        asb.x(this, mutate, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, dve.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + hm.L(1.0f);
        boolean z = nd6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        wqb wqbVar = this.c;
        int v0 = brb.v0(i, wqbVar);
        asb.U(this.a, i, wqbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
