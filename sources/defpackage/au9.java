package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class au9 extends FrameLayout {
    public final TextView a;
    public final pj6 b;
    public final TextView c;

    public au9(Context context, rt9 rt9Var, krd krdVar) {
        super(context);
        LinearLayout j = de9.j(context, 1);
        addView(j, tzg.e(-1, -2, 23));
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageDrawable(new qj9(2131624332, an.M(130.0f), an.M(130.0f)));
        j.addView(vg0Var, tzg.r(130, 130, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        qsd.X(textView, ord.A6, krdVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131749877, null));
        j.addView(textView, tzg.t(-2, -2, 17, 32, 12, 32, 9));
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        qsd.X(pj6Var, ord.u6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setGravity(17);
        pj6Var.setText(qo6.M0(2131749878, null));
        pj6Var.setMaxWidth(an.M(200.0f));
        j.addView(pj6Var, tzg.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = ord.xi;
        qsd.X(textView2, i, krdVar);
        e4a W = ord.W(ord.q1(0.1f, ord.u0(i, krdVar)), 6, 6);
        msd K = qsd.K(0.1f, i);
        textView2.setBackground(W);
        qsd.j(textView2, W, null, K, krdVar);
        textView2.setGravity(17);
        textView2.setText(qo6.M0(2131749879, null));
        textView2.setPadding(an.M(13.0f), 0, an.M(13.0f), 0);
        m6h.a(textView2);
        j.addView(textView2, tzg.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(rt9Var);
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
        this.a.setText(qo6.M0(i, null));
        if (charSequence != null) {
            M0 = charSequence;
        } else {
            M0 = qo6.M0(2131749878, null);
        }
        pj6 pj6Var = this.b;
        pj6Var.setText(M0);
        if (charSequence != null) {
            f = 220.0f;
        } else {
            f = 200.0f;
        }
        pj6Var.setMaxWidth(an.M(f));
        if (charSequence != null) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.c.setVisibility(i2);
    }
}
