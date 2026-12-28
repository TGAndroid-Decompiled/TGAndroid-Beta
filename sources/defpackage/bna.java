package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class bna extends FrameLayout {
    public final cg0 a;
    public final sma b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final wie h;

    public bna(Context context, wie wieVar) {
        super(context);
        this.f = b6f.w0;
        this.h = wieVar;
        setWillNotDraw(false);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(28.0f));
        addView(cg0Var, nqh.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        cke.X(textView, aje.d5, wieVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, nqh.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new sma(this, wieVar, (byte) 1);
        int i = aje.c6;
        Drawable W = aje.W(aje.v0(null, i, false), nm.M(2.0f), nm.M(2.0f));
        yje M = cke.M(i);
        setBackground(W);
        cke.j(this, W, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131744991;
        } else {
            i = 2131744990;
        }
        this.c.setText(ki6.M0(i, null));
        cg0 cg0Var = this.a;
        cg0Var.setAnimatedEmojiDrawable(null);
        ht4 ht4Var = new ht4(ht4.k[0]);
        n96 n96Var = new n96(1, null);
        n96Var.a("");
        n96Var.i = 1.8f;
        vo2 vo2Var = new vo2(ht4Var, n96Var, 0, 0);
        vo2Var.x = true;
        cg0Var.setImageDrawable(vo2Var);
    }
}
