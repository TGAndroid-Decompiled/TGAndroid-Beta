package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class f99 extends FrameLayout {
    public final cn a;
    public final g99 b;

    public f99(g99 g99Var, Context context) {
        super(context);
        this.b = g99Var;
        TextView k = dd8.k(context, 1, 16.0f);
        bwe.X(k, ave.A6, g99Var.getResourceProvider());
        k.setText(rf6.M0(2131751273, null));
        addView(k, g2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new cn(pm.M(24.0f), this);
    }

    public final void a(boolean z) {
        g99 g99Var = this.b;
        String T = cw6.e0(g99.j0(g99Var)).T();
        cn cnVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                cnVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        blb blbVar = (blb) cw6.e0(g99.k0(g99Var)).r.get(T);
        if (blbVar != null) {
            cnVar.i(blbVar.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        cn cnVar = this.a;
        cnVar.setBounds((width - cnVar.s) - pm.M(21.0f), (getHeight() - cnVar.s) / 2, getWidth() - pm.M(21.0f), (getHeight() + cnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
    }
}
