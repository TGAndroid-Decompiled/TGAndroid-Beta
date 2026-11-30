package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gha extends FrameLayout {
    public final de0 a;
    public final yga b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final kqb h;

    public gha(Context context, kqb kqbVar) {
        super(context);
        this.f = pdc.t0;
        this.h = kqbVar;
        setWillNotDraw(false);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(28.0f));
        addView(de0Var, que.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, que.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new yga(this, kqbVar, (byte) 1);
        int i = pqb.i6;
        Drawable Y = pqb.Y(pqb.w0(null, i, false), gl.M(2.0f), gl.M(2.0f));
        jrb M = nrb.M(i);
        setBackground(Y);
        nrb.j(this, Y, null, M, null);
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
        this.c.setText(sc6.M0(i, null));
        de0 de0Var = this.a;
        de0Var.setAnimatedEmojiDrawable(null);
        mp4 mp4Var = new mp4(mp4.k[0]);
        u36 u36Var = new u36(1, null);
        u36Var.a("");
        u36Var.i = 1.8f;
        in2 in2Var = new in2(mp4Var, u36Var, 0, 0);
        in2Var.x = true;
        de0Var.setImageDrawable(in2Var);
    }
}
