package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class nha extends FrameLayout {
    public final df0 a;
    public final fha b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final wqb h;

    public nha(Context context, wqb wqbVar) {
        super(context);
        this.f = aec.t0;
        this.h = wqbVar;
        setWillNotDraw(false);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(28.0f));
        addView(df0Var, dve.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        asb.X(textView, brb.j5, wqbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, dve.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new fha(this, wqbVar, (byte) 1);
        int i = brb.i6;
        Drawable Y = brb.Y(brb.w0(null, i, false), hm.L(2.0f), hm.L(2.0f));
        wrb M = asb.M(i);
        setBackground(Y);
        asb.j(this, Y, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745131;
        } else {
            i = 2131745130;
        }
        this.c.setText(nd6.M0(i, null));
        df0 df0Var = this.a;
        df0Var.setAnimatedEmojiDrawable(null);
        rp4 rp4Var = new rp4(rp4.k[0]);
        p46 p46Var = new p46(1, null);
        p46Var.a("");
        p46Var.i = 1.8f;
        go2 go2Var = new go2(rp4Var, p46Var, 0, 0);
        go2Var.x = true;
        df0Var.setImageDrawable(go2Var);
    }
}
