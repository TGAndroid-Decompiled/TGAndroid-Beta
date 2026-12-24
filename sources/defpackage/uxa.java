package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class uxa extends FrameLayout {
    public final yg0 a;
    public final kxa b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final h8c h;

    public uxa(Context context, h8c h8cVar) {
        super(context);
        this.f = hwc.w0;
        this.h = h8cVar;
        setWillNotDraw(false);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(28.0f));
        addView(yg0Var, mgf.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        n9c.X(textView, l8c.d5, h8cVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, mgf.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new kxa(this, h8cVar, (byte) 1);
        int i = l8c.c6;
        Drawable W = l8c.W(l8c.v0(null, i, false), cn.M(2.0f), cn.M(2.0f));
        j9c M = n9c.M(i);
        setBackground(W);
        n9c.j(this, W, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131744988;
        } else {
            i = 2131744987;
        }
        this.c.setText(xo6.M0(i, null));
        yg0 yg0Var = this.a;
        yg0Var.setAnimatedEmojiDrawable(null);
        mx4 mx4Var = new mx4(mx4.k[0]);
        xf6 xf6Var = new xf6(1, null);
        xf6Var.a("");
        xf6Var.i = 1.8f;
        sr2 sr2Var = new sr2(mx4Var, xf6Var, 0, 0);
        sr2Var.x = true;
        yg0Var.setImageDrawable(sr2Var);
    }
}
