package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class fl9 extends FrameLayout {
    public final pn a;
    public final gl9 b;

    public fl9(gl9 gl9Var, Context context) {
        super(context);
        this.b = gl9Var;
        TextView k = hd9.k(context, 1, 16.0f);
        f8c.X(k, d7c.A6, gl9Var.getResourceProvider());
        k.setText(uo6.M0(2131751273, null));
        addView(k, eff.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new pn(cn.M(24.0f), this);
    }

    public final void a(boolean z) {
        gl9 gl9Var = this.b;
        String T = i57.e0(gl9.j0(gl9Var)).T();
        pn pnVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                pnVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(gl9.k0(gl9Var)).r.get(T);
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
