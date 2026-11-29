package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class b79 extends FrameLayout {
    public final um a;
    public final c79 b;

    public b79(c79 c79Var, Context context) {
        super(context);
        this.b = c79Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.G6, c79Var.getResourceProvider());
        textView.setText(nd6.M0(2131751283, null));
        addView(textView, dve.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new um(hm.L(24.0f), this);
    }

    public final void a(boolean z) {
        c79 c79Var = this.b;
        String S = iu6.d0(c79.c0(c79Var)).S();
        um umVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                umVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(c79.d0(c79Var)).r.get(S);
        if (tL_availableReaction != null) {
            umVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        um umVar = this.a;
        umVar.setBounds((width - umVar.s) - hm.L(21.0f), (getHeight() - umVar.s) / 2, getWidth() - hm.L(21.0f), (getHeight() + umVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
    }
}
