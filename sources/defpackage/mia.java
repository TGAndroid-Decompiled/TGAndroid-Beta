package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class mia extends FrameLayout {
    public final de0 a;
    public final eia b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final trb h;

    public mia(Context context, trb trbVar) {
        super(context);
        this.f = wec.t0;
        this.h = trbVar;
        setWillNotDraw(false);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(28.0f));
        addView(de0Var, rwe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        vsb.X(textView, xrb.j5, trbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, rwe.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new eia(this, trbVar, (byte) 1);
        int i = xrb.i6;
        Drawable Y = xrb.Y(xrb.w0(null, i, false), hl.M(2.0f), hl.M(2.0f));
        rsb M = vsb.M(i);
        setBackground(Y);
        vsb.j(this, Y, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745155;
        } else {
            i = 2131745154;
        }
        this.c.setText(xd6.M0(i, null));
        de0 de0Var = this.a;
        de0Var.setAnimatedEmojiDrawable(null);
        rp4 rp4Var = new rp4(rp4.k[0]);
        x46 x46Var = new x46(1, null);
        x46Var.a("");
        x46Var.i = 1.8f;
        jn2 jn2Var = new jn2(rp4Var, x46Var, 0, 0);
        jn2Var.x = true;
        de0Var.setImageDrawable(jn2Var);
    }
}
