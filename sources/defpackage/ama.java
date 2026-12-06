package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ama extends FrameLayout {
    public final gf0 a;
    public final rla b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final nvb h;

    public ama(Context context, nvb nvbVar) {
        super(context);
        this.f = uic.t0;
        this.h = nvbVar;
        setWillNotDraw(false);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(28.0f));
        addView(gf0Var, n0f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, n0f.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new rla(this, nvbVar, (byte) 1);
        int i = svb.i6;
        Drawable Y = svb.Y(svb.x0(null, i, false), ul.M(2.0f), ul.M(2.0f));
        mwb M = qwb.M(i);
        setBackground(Y);
        qwb.j(this, Y, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745108;
        } else {
            i = 2131745107;
        }
        this.c.setText(fg6.M0(i, null));
        gf0 gf0Var = this.a;
        gf0Var.setAnimatedEmojiDrawable(null);
        sr4 sr4Var = new sr4(sr4.k[0]);
        e76 e76Var = new e76(1, null);
        e76Var.a("");
        e76Var.i = 1.8f;
        uo2 uo2Var = new uo2(sr4Var, e76Var, 0, 0);
        uo2Var.x = true;
        gf0Var.setImageDrawable(uo2Var);
    }
}
