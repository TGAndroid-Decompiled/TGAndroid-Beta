package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class u99 extends FrameLayout {
    public final bm a;
    public final v99 b;

    public u99(v99 v99Var, Context context) {
        super(context);
        this.b = v99Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.G6, v99Var.getResourceProvider());
        textView.setText(of6.M0(2131751307, null));
        addView(textView, sye.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new bm(ol.M(24.0f), this);
    }

    public final void a(boolean z) {
        v99 v99Var = this.b;
        String S = gw6.d0(v99.c0(v99Var)).S();
        bm bmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                bmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(v99.d0(v99Var)).r.get(S);
        if (tL_availableReaction != null) {
            bmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        bm bmVar = this.a;
        bmVar.setBounds((width - bmVar.s) - ol.M(21.0f), (getHeight() - bmVar.s) / 2, getWidth() - ol.M(21.0f), (getHeight() + bmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
    }
}
