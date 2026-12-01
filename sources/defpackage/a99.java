package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class a99 extends FrameLayout {
    public final tl a;
    public final b99 b;

    public a99(b99 b99Var, Context context) {
        super(context);
        this.b = b99Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        xtb.X(textView, zsb.G6, b99Var.getResourceProvider());
        textView.setText(ue6.M0(2131751307, null));
        addView(textView, rxe.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new tl(gl.M(24.0f), this);
    }

    public final void a(boolean z) {
        b99 b99Var = this.b;
        String S = nv6.d0(b99.b0(b99Var)).S();
        tl tlVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                tlVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(b99.c0(b99Var)).r.get(S);
        if (tL_availableReaction != null) {
            tlVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        tl tlVar = this.a;
        tlVar.setBounds((width - tlVar.s) - gl.M(21.0f), (getHeight() - tlVar.s) / 2, getWidth() - gl.M(21.0f), (getHeight() + tlVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }
}
