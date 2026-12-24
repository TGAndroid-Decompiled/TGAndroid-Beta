package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class fm9 extends FrameLayout {
    public final pn a;
    public final gm9 b;

    public fm9(gm9 gm9Var, Context context) {
        super(context);
        this.b = gm9Var;
        TextView k = dg9.k(context, 1, 16.0f);
        n9c.X(k, l8c.A6, gm9Var.getResourceProvider());
        k.setText(xo6.M0(2131751273, null));
        addView(k, mgf.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new pn(cn.M(24.0f), this);
    }

    public final void a(boolean z) {
        gm9 gm9Var = this.b;
        String T = x57.e0(gm9.j0(gm9Var)).T();
        pn pnVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                pnVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(gm9.k0(gm9Var)).r.get(T);
        if (tL_availableReaction != null) {
            pnVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        pn pnVar = this.a;
        pnVar.setBounds((width - pnVar.s) - cn.M(21.0f), (getHeight() - pnVar.s) / 2, getWidth() - cn.M(21.0f), (getHeight() + pnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
    }
}
