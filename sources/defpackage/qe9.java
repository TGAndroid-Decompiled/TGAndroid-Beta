package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class qe9 extends FrameLayout {
    public final an a;
    public final re9 b;

    public qe9(re9 re9Var, Context context) {
        super(context);
        this.b = re9Var;
        TextView k = y69.k(context, 1, 16.0f);
        ane.X(k, yle.A6, re9Var.getResourceProvider());
        k.setText(fj6.M0(2131751273, null));
        addView(k, euh.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new an(nm.M(24.0f), this);
    }

    public final void a(boolean z) {
        re9 re9Var = this.b;
        String T = zz6.e0(re9.k0(re9Var)).T();
        an anVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                anVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        lsb lsbVar = (lsb) zz6.e0(re9.l0(re9Var)).r.get(T);
        if (lsbVar != null) {
            anVar.i(lsbVar.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        an anVar = this.a;
        anVar.setBounds((width - anVar.s) - nm.M(21.0f), (getHeight() - anVar.s) / 2, getWidth() - nm.M(21.0f), (getHeight() + anVar.s) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        b();
        this.a.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
    }
}
