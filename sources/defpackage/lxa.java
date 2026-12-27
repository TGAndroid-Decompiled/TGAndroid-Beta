package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class lxa extends FrameLayout {
    public final vg0 a;
    public final cxa b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final krd h;

    public lxa(Context context, krd krdVar) {
        super(context);
        this.f = mfe.w0;
        this.h = krdVar;
        setWillNotDraw(false);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(28.0f));
        addView(vg0Var, tzg.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, tzg.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new cxa(this, krdVar, (byte) 1);
        int i = ord.c6;
        Drawable W = ord.W(ord.v0(null, i, false), an.M(2.0f), an.M(2.0f));
        msd M = qsd.M(i);
        setBackground(W);
        qsd.j(this, W, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131744991;
        } else {
            i = 2131744990;
        }
        this.c.setText(qo6.M0(i, null));
        vg0 vg0Var = this.a;
        vg0Var.setAnimatedEmojiDrawable(null);
        gx4 gx4Var = new gx4(gx4.k[0]);
        pf6 pf6Var = new pf6(1, null);
        pf6Var.a("");
        pf6Var.i = 1.8f;
        kr2 kr2Var = new kr2(gx4Var, pf6Var, 0, 0);
        kr2Var.x = true;
        vg0Var.setImageDrawable(kr2Var);
    }
}
