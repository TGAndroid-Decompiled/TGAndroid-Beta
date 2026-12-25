package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class gt9 extends FrameLayout {
    public final TextView a;
    public final tj6 b;
    public final TextView c;

    public gt9(Context context, xs9 xs9Var, z6c z6cVar) {
        super(context);
        LinearLayout j = hd9.j(context, 1);
        addView(j, eff.e(-1, -2, 23));
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageDrawable(new vi9(2131624332, cn.M(130.0f), cn.M(130.0f)));
        j.addView(yg0Var, eff.r(130, 130, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        f8c.X(textView, d7c.A6, z6cVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(2131749877, null));
        j.addView(textView, eff.t(-2, -2, 17, 32, 12, 32, 9));
        tj6 tj6Var = new tj6(context, null);
        this.b = tj6Var;
        f8c.X(tj6Var, d7c.u6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setGravity(17);
        tj6Var.setText(uo6.M0(2131749878, null));
        tj6Var.setMaxWidth(cn.M(200.0f));
        j.addView(tj6Var, eff.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = d7c.xi;
        f8c.X(textView2, i, z6cVar);
        k3a W = d7c.W(d7c.q1(0.1f, d7c.u0(i, z6cVar)), 6, 6);
        b8c K = f8c.K(0.1f, i);
        textView2.setBackground(W);
        f8c.j(textView2, W, null, K, z6cVar);
        textView2.setGravity(17);
        textView2.setText(uo6.M0(2131749879, null));
        textView2.setPadding(cn.M(13.0f), 0, cn.M(13.0f), 0);
        slf.a(textView2);
        j.addView(textView2, eff.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(xs9Var);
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
        this.a.setText(uo6.M0(i, null));
        if (charSequence != null) {
            M0 = charSequence;
        } else {
            M0 = uo6.M0(2131749878, null);
        }
        tj6 tj6Var = this.b;
        tj6Var.setText(M0);
        if (charSequence != null) {
            f = 220.0f;
        } else {
            f = 200.0f;
        }
        tj6Var.setMaxWidth(cn.M(f));
        if (charSequence != null) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.c.setVisibility(i2);
    }
}
