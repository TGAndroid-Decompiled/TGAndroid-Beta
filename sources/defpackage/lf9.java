package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class lf9 extends FrameLayout {
    public final om a;
    public final mf9 b;

    public lf9(mf9 mf9Var, Context context) {
        super(context);
        this.b = mf9Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        r1c.X(textView, p0c.A6, mf9Var.getResourceProvider());
        textView.setText(wi6.M0(2131751306, null));
        addView(textView, o6f.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new om(bm.M(24.0f), this);
    }

    public final void a(boolean z) {
        mf9 mf9Var = this.b;
        String T = uz6.e0(mf9.c0(mf9Var)).T();
        om omVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                omVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(mf9.d0(mf9Var)).r.get(T);
        if (tL_availableReaction != null) {
            omVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        om omVar = this.a;
        omVar.setBounds((width - omVar.s) - bm.M(21.0f), (getHeight() - omVar.s) / 2, getWidth() - bm.M(21.0f), (getHeight() + omVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }
}
