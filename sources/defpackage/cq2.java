package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class cq2 extends FrameLayout {
    public final kp a;
    public final View b;
    public final h8c c;

    public cq2(Context context, h8c h8cVar) {
        super(context);
        int i;
        this.c = h8cVar;
        kp kpVar = new kp(context, false, false, false);
        this.a = kpVar;
        int i2 = l8c.A6;
        n9c.U(kpVar, i2, h8cVar);
        kpVar.setTextSize(cn.M(14.0f));
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpVar.setGravity(i);
        kpVar.setImportantForAccessibility(2);
        kpVar.setOnWidthUpdatedListener(new mg2(this, (byte) 10));
        addView(kpVar, mgf.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        n9c.x(this, mutate, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, mgf.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + cn.M(1.0f);
        boolean z = xo6.a0;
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
        h8c h8cVar = this.c;
        int u0 = l8c.u0(i, h8cVar);
        n9c.U(this.a, i, h8cVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
