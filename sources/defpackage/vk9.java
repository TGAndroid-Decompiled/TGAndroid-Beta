package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class vk9 extends FrameLayout {
    public final TextView a;
    public final kd6 b;
    public final TextView c;

    public vk9(Context context, nk9 nk9Var, wie wieVar) {
        super(context);
        LinearLayout j = g59.j(context, 1);
        addView(j, nqh.e(-1, -2, 23));
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageDrawable(new pa9(2131624332, nm.M(130.0f), nm.M(130.0f)));
        j.addView(cg0Var, nqh.r(130, 130, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        cke.X(textView, aje.A6, wieVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(2131749877, null));
        j.addView(textView, nqh.t(-2, -2, 17, 32, 12, 32, 9));
        kd6 kd6Var = new kd6(context, null);
        this.b = kd6Var;
        cke.X(kd6Var, aje.u6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setGravity(17);
        kd6Var.setText(ki6.M0(2131749878, null));
        kd6Var.setMaxWidth(nm.M(200.0f));
        j.addView(kd6Var, nqh.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = aje.xi;
        cke.X(textView2, i, wieVar);
        wu9 W = aje.W(aje.q1(0.1f, aje.u0(i, wieVar)), 6, 6);
        yje K = cke.K(0.1f, i);
        textView2.setBackground(W);
        cke.j(textView2, W, null, K, wieVar);
        textView2.setGravity(17);
        textView2.setText(ki6.M0(2131749879, null));
        textView2.setPadding(nm.M(13.0f), 0, nm.M(13.0f), 0);
        cxh.a(textView2);
        j.addView(textView2, nqh.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(nk9Var);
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
        this.a.setText(ki6.M0(i, null));
        if (charSequence != null) {
            M0 = charSequence;
        } else {
            M0 = ki6.M0(2131749878, null);
        }
        kd6 kd6Var = this.b;
        kd6Var.setText(M0);
        if (charSequence != null) {
            f = 220.0f;
        } else {
            f = 200.0f;
        }
        kd6Var.setMaxWidth(nm.M(f));
        if (charSequence != null) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.c.setVisibility(i2);
    }
}
