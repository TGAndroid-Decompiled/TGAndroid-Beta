package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class coa extends FrameLayout {
    public final mf0 a;
    public final una b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final yxb h;

    public coa(Context context, yxb yxbVar) {
        super(context);
        this.f = dlc.t0;
        this.h = yxbVar;
        setWillNotDraw(false);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        addView(mf0Var, h3f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        ezb.X(textView, cyb.d5, yxbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, h3f.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new una(this, yxbVar, (byte) 1);
        int i = cyb.c6;
        Drawable V = cyb.V(cyb.v0(null, i, false), bm.M(2.0f), bm.M(2.0f));
        azb M = ezb.M(i);
        setBackground(V);
        ezb.j(this, V, null, M, null);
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
            i = 2131745069;
        } else {
            i = 2131745068;
        }
        this.c.setText(hi6.M0(i, null));
        mf0 mf0Var = this.a;
        mf0Var.setAnimatedEmojiDrawable(null);
        ls4 ls4Var = new ls4(ls4.k[0]);
        h96 h96Var = new h96(1, null);
        h96Var.a("");
        h96Var.i = 1.8f;
        lp2 lp2Var = new lp2(ls4Var, h96Var, 0, 0);
        lp2Var.x = true;
        mf0Var.setImageDrawable(lp2Var);
    }
}
