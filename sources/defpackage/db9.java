package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class db9 extends FrameLayout {
    public final cm a;
    public final eb9 b;

    public db9(eb9 eb9Var, Context context) {
        super(context);
        this.b = eb9Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.G6, eb9Var.getResourceProvider());
        textView.setText(ag6.M0(2131751307, null));
        addView(textView, j0f.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new cm(pl.M(24.0f), this);
    }

    public final void a(boolean z) {
        eb9 eb9Var = this.b;
        String S = sw6.d0(eb9.c0(eb9Var)).S();
        cm cmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                cmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(eb9.d0(eb9Var)).r.get(S);
        if (tL_availableReaction != null) {
            cmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        cm cmVar = this.a;
        cmVar.setBounds((width - cmVar.s) - pl.M(21.0f), (getHeight() - cmVar.s) / 2, getWidth() - pl.M(21.0f), (getHeight() + cmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }
}
