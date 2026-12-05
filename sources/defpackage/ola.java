package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ola extends FrameLayout {
    public final bf0 a;
    public final gla b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final hvb h;

    public ola(Context context, hvb hvbVar) {
        super(context);
        this.f = nic.t0;
        this.h = hvbVar;
        setWillNotDraw(false);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(28.0f));
        addView(bf0Var, j0f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        jwb.X(textView, lvb.j5, hvbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, j0f.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new gla(this, hvbVar, (byte) 1);
        int i = lvb.i6;
        Drawable Y = lvb.Y(lvb.w0(null, i, false), pl.M(2.0f), pl.M(2.0f));
        fwb M = jwb.M(i);
        setBackground(Y);
        jwb.j(this, Y, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745107;
        } else {
            i = 2131745106;
        }
        this.c.setText(ag6.M0(i, null));
        bf0 bf0Var = this.a;
        bf0Var.setAnimatedEmojiDrawable(null);
        qr4 qr4Var = new qr4(qr4.k[0]);
        z66 z66Var = new z66(1, null);
        z66Var.a("");
        z66Var.i = 1.8f;
        qo2 qo2Var = new qo2(qr4Var, z66Var, 0, 0);
        qo2Var.x = true;
        bf0Var.setImageDrawable(qo2Var);
    }
}
