package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class kia extends FrameLayout {
    public final wf0 a;
    public final cia b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final wue h;

    public kia(Context context, wue wueVar) {
        super(context);
        this.f = zhf.w0;
        this.h = wueVar;
        setWillNotDraw(false);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(28.0f));
        addView(wf0Var, g2i.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        bwe.X(textView, ave.d5, wueVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, g2i.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new cia(this, wueVar, (byte) 1);
        int i = ave.c6;
        Drawable W = ave.W(ave.v0(null, i, false), pm.M(2.0f), pm.M(2.0f));
        xve M = bwe.M(i);
        setBackground(W);
        bwe.j(this, W, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131744958;
        } else {
            i = 2131744957;
        }
        this.c.setText(rf6.M0(i, null));
        wf0 wf0Var = this.a;
        wf0Var.setAnimatedEmojiDrawable(null);
        uq4 uq4Var = new uq4(uq4.k[0]);
        g66 g66Var = new g66(1, null);
        g66Var.a("");
        g66Var.i = 1.8f;
        in2 in2Var = new in2(uq4Var, g66Var, 0, 0);
        in2Var.x = true;
        wf0Var.setImageDrawable(in2Var);
    }
}
