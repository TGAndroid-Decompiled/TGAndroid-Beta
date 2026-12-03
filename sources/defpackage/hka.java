package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class hka extends FrameLayout {
    public final af0 a;
    public final zja b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final rtb h;

    public hka(Context context, rtb rtbVar) {
        super(context);
        this.f = xgc.t0;
        this.h = rtbVar;
        setWillNotDraw(false);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(28.0f));
        addView(af0Var, sye.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        uub.X(textView, wtb.j5, rtbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, sye.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new zja(this, rtbVar, (byte) 1);
        int i = wtb.i6;
        Drawable Y = wtb.Y(wtb.w0(null, i, false), ol.M(2.0f), ol.M(2.0f));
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745150;
        } else {
            i = 2131745149;
        }
        this.c.setText(of6.M0(i, null));
        af0 af0Var = this.a;
        af0Var.setAnimatedEmojiDrawable(null);
        gr4 gr4Var = new gr4(gr4.k[0]);
        o66 o66Var = new o66(1, null);
        o66Var.a("");
        o66Var.i = 1.8f;
        po2 po2Var = new po2(gr4Var, o66Var, 0, 0);
        po2Var.x = true;
        af0Var.setImageDrawable(po2Var);
    }
}
