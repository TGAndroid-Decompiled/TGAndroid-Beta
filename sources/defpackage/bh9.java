package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bh9 extends FrameLayout {
    public final TextView a;
    public final aa6 b;
    public final TextView c;

    public bh9(Context context, tg9 tg9Var, wue wueVar) {
        super(context);
        LinearLayout j = dd8.j(context, 1);
        addView(j, g2i.e(-1, -2, 23));
        wf0 wf0Var = new wf0(context);
        wf0Var.setImageDrawable(new a79(2131624332, pm.M(130.0f), pm.M(130.0f)));
        j.addView(wf0Var, g2i.r(130, 130, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        bwe.X(textView, ave.A6, wueVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131749877, null));
        j.addView(textView, g2i.t(-2, -2, 17, 32, 12, 32, 9));
        aa6 aa6Var = new aa6(context, null);
        this.b = aa6Var;
        bwe.X(aa6Var, ave.u6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setGravity(17);
        aa6Var.setText(rf6.M0(2131749878, null));
        aa6Var.setMaxWidth(pm.M(200.0f));
        j.addView(aa6Var, g2i.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = ave.xi;
        bwe.X(textView2, i, wueVar);
        rq9 W = ave.W(ave.q1(0.1f, ave.u0(i, wueVar)), 6, 6);
        xve K = bwe.K(0.1f, i);
        textView2.setBackground(W);
        bwe.j(textView2, W, null, K, wueVar);
        textView2.setGravity(17);
        textView2.setText(rf6.M0(2131749879, null));
        textView2.setPadding(pm.M(13.0f), 0, pm.M(13.0f), 0);
        u8i.a(textView2);
        j.addView(textView2, g2i.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(tg9Var);
    }

    public void setUnlisted(CharSequence charSequence) {
        int i;
        CharSequence M0;
        float f;
        int i2;
        if (charSequence != null) {
            i = 2131749262;
        } else {
            i = 2131749877;
        }
        this.a.setText(rf6.M0(i, null));
        if (charSequence != null) {
            M0 = charSequence;
        } else {
            M0 = rf6.M0(2131749878, null);
        }
        aa6 aa6Var = this.b;
        aa6Var.setText(M0);
        if (charSequence != null) {
            f = 220.0f;
        } else {
            f = 200.0f;
        }
        aa6Var.setMaxWidth(pm.M(f));
        if (charSequence != null) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.c.setVisibility(i2);
    }
}
