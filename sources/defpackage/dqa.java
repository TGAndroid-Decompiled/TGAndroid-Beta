package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class dqa extends FrameLayout {
    public final mf0 a;
    public final upa b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final k0c h;

    public dqa(Context context, k0c k0cVar) {
        super(context);
        this.f = znc.t0;
        this.h = k0cVar;
        setWillNotDraw(false);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        addView(mf0Var, n6f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        r1c.X(textView, p0c.d5, k0cVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, n6f.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new upa(this, k0cVar, (byte) 1);
        int i = p0c.c6;
        Drawable W = p0c.W(p0c.v0(null, i, false), bm.M(2.0f), bm.M(2.0f));
        n1c M = r1c.M(i);
        setBackground(W);
        r1c.j(this, W, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745019;
        } else {
            i = 2131745018;
        }
        this.c.setText(wi6.M0(i, null));
        mf0 mf0Var = this.a;
        mf0Var.setAnimatedEmojiDrawable(null);
        ms4 ms4Var = new ms4(ms4.k[0]);
        w96 w96Var = new w96(1, null);
        w96Var.a("");
        w96Var.i = 1.8f;
        jp2 jp2Var = new jp2(ms4Var, w96Var, 0, 0);
        jp2Var.x = true;
        mf0Var.setImageDrawable(jp2Var);
    }
}
