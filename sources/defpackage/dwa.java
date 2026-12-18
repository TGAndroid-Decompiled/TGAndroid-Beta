package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class dwa extends FrameLayout {
    public final xf0 a;
    public final vva b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final f6c h;

    public dwa(Context context, f6c f6cVar) {
        super(context);
        this.f = ztc.w0;
        this.h = f6cVar;
        setWillNotDraw(false);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(28.0f));
        addView(xf0Var, zdf.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, zdf.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new vva(this, f6cVar, (byte) 1);
        int i = j6c.c6;
        Drawable V = j6c.V(j6c.v0(null, i, false), cm.M(2.0f), cm.M(2.0f));
        i7c M = m7c.M(i);
        setBackground(V);
        m7c.j(this, V, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745033;
        } else {
            i = 2131745032;
        }
        this.c.setText(on6.M0(i, null));
        xf0 xf0Var = this.a;
        xf0Var.setAnimatedEmojiDrawable(null);
        iw4 iw4Var = new iw4(iw4.k[0]);
        oe6 oe6Var = new oe6(1, null);
        oe6Var.a("");
        oe6Var.i = 1.8f;
        pq2 pq2Var = new pq2(iw4Var, oe6Var, 0, 0);
        pq2Var.x = true;
        xf0Var.setImageDrawable(pq2Var);
    }
}
