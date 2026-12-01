package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class om2 extends FrameLayout {
    public final hn a;
    public final View b;
    public final ysb c;

    public om2(Context context, ysb ysbVar) {
        super(context);
        int i;
        this.c = ysbVar;
        hn hnVar = new hn(context, false, false, false);
        this.a = hnVar;
        int i2 = ctb.G6;
        aub.U(hnVar, i2, ysbVar);
        hnVar.setTextSize(gl.M(14.0f));
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        hnVar.setGravity(i);
        hnVar.setImportantForAccessibility(2);
        hnVar.setOnWidthUpdatedListener(new od2(this, (byte) 9));
        addView(hnVar, uxe.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        aub.x(this, mutate, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, uxe.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + gl.M(1.0f);
        boolean z = ve6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        ysb ysbVar = this.c;
        int v0 = ctb.v0(i, ysbVar);
        aub.U(this.a, i, ysbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
