package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class gn2 extends FrameLayout {
    public final ao a;
    public final View b;
    public final nvb c;

    public gn2(Context context, nvb nvbVar) {
        super(context);
        int i;
        this.c = nvbVar;
        ao aoVar = new ao(context, false, false, false);
        this.a = aoVar;
        int i2 = svb.G6;
        qwb.U(aoVar, i2, nvbVar);
        aoVar.setTextSize(ul.M(14.0f));
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        aoVar.setGravity(i);
        aoVar.setImportantForAccessibility(2);
        aoVar.setOnWidthUpdatedListener(new ge2(this, (byte) 9));
        addView(aoVar, n0f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        qwb.x(this, mutate, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, n0f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + ul.M(1.0f);
        boolean z = fg6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        nvb nvbVar = this.c;
        int w0 = svb.w0(i, nvbVar);
        qwb.U(this.a, i, nvbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
    }
}
