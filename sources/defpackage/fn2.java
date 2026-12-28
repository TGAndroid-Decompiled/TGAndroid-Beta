package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class fn2 extends FrameLayout {
    public final vo a;
    public final View b;
    public final wie c;

    public fn2(Context context, wie wieVar) {
        super(context);
        int i;
        this.c = wieVar;
        vo voVar = new vo(context, false, false, false);
        this.a = voVar;
        int i2 = aje.A6;
        cke.U(voVar, i2, wieVar);
        voVar.setTextSize(nm.M(14.0f));
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        voVar.setGravity(i);
        voVar.setImportantForAccessibility(2);
        voVar.setOnWidthUpdatedListener(new va2(this, (byte) 11));
        addView(voVar, nqh.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        cke.x(this, mutate, i2, wieVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, nqh.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + nm.M(1.0f);
        boolean z = ki6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        wie wieVar = this.c;
        int u0 = aje.u0(i, wieVar);
        cke.U(this.a, i, wieVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
