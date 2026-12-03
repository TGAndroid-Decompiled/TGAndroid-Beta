package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ika extends FrameLayout {
    public final bf0 a;
    public final aka b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final stb h;

    public ika(Context context, stb stbVar) {
        super(context);
        this.f = ygc.t0;
        this.h = stbVar;
        setWillNotDraw(false);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(28.0f));
        addView(bf0Var, sye.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        uub.X(textView, wtb.j5, stbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, sye.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new aka(this, stbVar, (byte) 1);
        int i = wtb.i6;
        Drawable Y = wtb.Y(wtb.w0(null, i, false), pl.M(2.0f), pl.M(2.0f));
        qub M = uub.M(i);
        setBackground(Y);
        uub.j(this, Y, null, M, null);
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
            i = 2131745147;
        } else {
            i = 2131745146;
        }
        this.c.setText(qf6.M0(i, null));
        bf0 bf0Var = this.a;
        bf0Var.setAnimatedEmojiDrawable(null);
        ir4 ir4Var = new ir4(ir4.k[0]);
        q66 q66Var = new q66(1, null);
        q66Var.a("");
        q66Var.i = 1.8f;
        qo2 qo2Var = new qo2(ir4Var, q66Var, 0, 0);
        qo2Var.x = true;
        bf0Var.setImageDrawable(qo2Var);
    }
}
