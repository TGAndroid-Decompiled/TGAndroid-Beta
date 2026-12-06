package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class mb9 extends FrameLayout {
    public final hm a;
    public final nb9 b;

    public mb9(nb9 nb9Var, Context context) {
        super(context);
        this.b = nb9Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.G6, nb9Var.getResourceProvider());
        textView.setText(fg6.M0(2131751308, null));
        addView(textView, n0f.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new hm(ul.M(24.0f), this);
    }

    public final void a(boolean z) {
        nb9 nb9Var = this.b;
        String S = yw6.d0(nb9.c0(nb9Var)).S();
        hm hmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                hmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(nb9.d0(nb9Var)).r.get(S);
        if (tL_availableReaction != null) {
            hmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        hm hmVar = this.a;
        hmVar.setBounds((width - hmVar.s) - ul.M(21.0f), (getHeight() - hmVar.s) / 2, getWidth() - ul.M(21.0f), (getHeight() + hmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
    }
}
