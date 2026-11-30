package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class a89 extends FrameLayout {
    public final ul a;
    public final b89 b;

    public a89(b89 b89Var, Context context) {
        super(context);
        this.b = b89Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        vsb.X(textView, xrb.G6, b89Var.getResourceProvider());
        textView.setText(xd6.M0(2131751307, null));
        addView(textView, rwe.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new ul(hl.M(24.0f), this);
    }

    public final void a(boolean z) {
        b89 b89Var = this.b;
        String S = qu6.d0(b89.b0(b89Var)).S();
        ul ulVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                ulVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(b89.c0(b89Var)).r.get(S);
        if (tL_availableReaction != null) {
            ulVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        ul ulVar = this.a;
        ulVar.setBounds((width - ulVar.s) - hl.M(21.0f), (getHeight() - ulVar.s) / 2, getWidth() - hl.M(21.0f), (getHeight() + ulVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), 1073741824));
    }
}
