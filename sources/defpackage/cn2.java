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
    public final stb c;

    public cn2(Context context, stb stbVar) {
        super(context);
        int i;
        this.c = stbVar;
        un unVar = new un(context, false, false, false);
        this.a = unVar;
        int i2 = xtb.G6;
        vub.U(unVar, i2, stbVar);
        unVar.setTextSize(ol.M(14.0f));
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        unVar.setGravity(i);
        unVar.setImportantForAccessibility(2);
        unVar.setOnWidthUpdatedListener(new be2(this, (byte) 9));
        addView(unVar, tye.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        vub.x(this, mutate, i2, stbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, tye.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + ol.M(1.0f);
        boolean z = pf6.a0;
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
        stb stbVar = this.c;
        int v0 = xtb.v0(i, stbVar);
        vub.U(this.a, i, stbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
