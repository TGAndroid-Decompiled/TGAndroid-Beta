package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class vl2 extends FrameLayout {
    public final in a;
    public final View b;
    public final trb c;

    public vl2(Context context, trb trbVar) {
        super(context);
        int i;
        this.c = trbVar;
        in inVar = new in(context, false, false, false);
        this.a = inVar;
        int i2 = xrb.G6;
        vsb.U(inVar, i2, trbVar);
        inVar.setTextSize(hl.M(14.0f));
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        inVar.setGravity(i);
        inVar.setImportantForAccessibility(2);
        inVar.setOnWidthUpdatedListener(new fe2(this, (byte) 7));
        addView(inVar, rwe.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        vsb.x(this, mutate, i2, trbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, rwe.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + hl.M(1.0f);
        boolean z = xd6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        trb trbVar = this.c;
        int v0 = xrb.v0(i, trbVar);
        vsb.U(this.a, i, trbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
