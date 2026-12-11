package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class pma extends FrameLayout {
    public final lf0 a;
    public final hma b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final ewb h;

    public pma(Context context, ewb ewbVar) {
        super(context);
        this.f = djc.t0;
        this.h = ewbVar;
        setWillNotDraw(false);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(28.0f));
        addView(lf0Var, b1f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        hxb.X(textView, jwb.j5, ewbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, b1f.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new hma(this, ewbVar, (byte) 1);
        int i = jwb.i6;
        Drawable Y = jwb.Y(jwb.x0(null, i, false), am.M(2.0f), am.M(2.0f));
        dxb M = hxb.M(i);
        setBackground(Y);
        hxb.j(this, Y, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745085;
        } else {
            i = 2131745084;
        }
        this.c.setText(jh6.M0(i, null));
        lf0 lf0Var = this.a;
        lf0Var.setAnimatedEmojiDrawable(null);
        wr4 wr4Var = new wr4(wr4.k[0]);
        j86 j86Var = new j86(1, null);
        j86Var.a("");
        j86Var.i = 1.8f;
        zo2 zo2Var = new zo2(wr4Var, j86Var, 0, 0);
        zo2Var.x = true;
        lf0Var.setImageDrawable(zo2Var);
    }
}
