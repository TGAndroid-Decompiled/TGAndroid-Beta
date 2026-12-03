package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class cn2 extends FrameLayout {
    public final un a;
    public final View b;
    public final rtb c;

    public cn2(Context context, rtb rtbVar) {
        super(context);
        int i;
        this.c = rtbVar;
        un unVar = new un(context, false, false, false);
        this.a = unVar;
        int i2 = wtb.G6;
        uub.U(unVar, i2, rtbVar);
        unVar.setTextSize(ol.M(14.0f));
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        unVar.setGravity(i);
        unVar.setImportantForAccessibility(2);
        unVar.setOnWidthUpdatedListener(new be2(this, (byte) 9));
        addView(unVar, sye.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        uub.x(this, mutate, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, sye.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + ol.M(1.0f);
        boolean z = of6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        rtb rtbVar = this.c;
        int v0 = wtb.v0(i, rtbVar);
        uub.U(this.a, i, rtbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
