package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class aq2 extends FrameLayout {
    public final kp a;
    public final View b;
    public final z6c c;

    public aq2(Context context, z6c z6cVar) {
        super(context);
        int i;
        this.c = z6cVar;
        kp kpVar = new kp(context, false, false, false);
        this.a = kpVar;
        int i2 = d7c.A6;
        f8c.U(kpVar, i2, z6cVar);
        kpVar.setTextSize(cn.M(14.0f));
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpVar.setGravity(i);
        kpVar.setImportantForAccessibility(2);
        kpVar.setOnWidthUpdatedListener(new dd2(this, (byte) 11));
        addView(kpVar, eff.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        f8c.x(this, mutate, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, eff.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + cn.M(1.0f);
        boolean z = uo6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        z6c z6cVar = this.c;
        int u0 = d7c.u0(i, z6cVar);
        f8c.U(this.a, i, z6cVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
