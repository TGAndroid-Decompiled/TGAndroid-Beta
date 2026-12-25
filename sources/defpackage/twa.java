package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class twa extends FrameLayout {
    public final yg0 a;
    public final kwa b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final z6c h;

    public twa(Context context, z6c z6cVar) {
        super(context);
        this.f = yuc.w0;
        this.h = z6cVar;
        setWillNotDraw(false);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(28.0f));
        addView(yg0Var, eff.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, eff.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new kwa(this, z6cVar, (byte) 1);
        int i = d7c.c6;
        Drawable W = d7c.W(d7c.v0(null, i, false), cn.M(2.0f), cn.M(2.0f));
        b8c M = f8c.M(i);
        setBackground(W);
        f8c.j(this, W, null, M, null);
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
            i = 2131744991;
        } else {
            i = 2131744990;
        }
        this.c.setText(uo6.M0(i, null));
        yg0 yg0Var = this.a;
        yg0Var.setAnimatedEmojiDrawable(null);
        kx4 kx4Var = new kx4(kx4.k[0]);
        uf6 uf6Var = new uf6(1, null);
        uf6Var.a("");
        uf6Var.i = 1.8f;
        qr2 qr2Var = new qr2(kx4Var, uf6Var, 0, 0);
        qr2Var.x = true;
        yg0Var.setImageDrawable(qr2Var);
    }
}
