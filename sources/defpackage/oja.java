package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class oja extends FrameLayout {
    public final ne0 a;
    public final gja b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final vsb h;

    public oja(Context context, vsb vsbVar) {
        super(context);
        this.f = yfc.t0;
        this.h = vsbVar;
        setWillNotDraw(false);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(28.0f));
        addView(ne0Var, rxe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        xtb.X(textView, zsb.j5, vsbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, rxe.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new gja(this, vsbVar, (byte) 1);
        int i = zsb.i6;
        Drawable Y = zsb.Y(zsb.w0(null, i, false), gl.M(2.0f), gl.M(2.0f));
        ttb M = xtb.M(i);
        setBackground(Y);
        xtb.j(this, Y, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745155;
        } else {
            i = 2131745154;
        }
        this.c.setText(ue6.M0(i, null));
        ne0 ne0Var = this.a;
        ne0Var.setAnimatedEmojiDrawable(null);
        nq4 nq4Var = new nq4(nq4.k[0]);
        u56 u56Var = new u56(1, null);
        u56Var.a("");
        u56Var.i = 1.8f;
        co2 co2Var = new co2(nq4Var, u56Var, 0, 0);
        co2Var.x = true;
        ne0Var.setImageDrawable(co2Var);
    }
}
