package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hu9 extends FrameLayout {
    public final TextView a;
    public final vj6 b;
    public final TextView c;

    public hu9(Context context, xt9 xt9Var, h8c h8cVar) {
        super(context);
        LinearLayout j = dg9.j(context, 1);
        addView(j, mgf.e(-1, -2, 23));
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageDrawable(new vj9(2131624332, cn.M(130.0f), cn.M(130.0f)));
        j.addView(yg0Var, mgf.r(130, 130, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        n9c.X(textView, l8c.A6, h8cVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131749878, null));
        j.addView(textView, mgf.t(-2, -2, 17, 32, 12, 32, 9));
        vj6 vj6Var = new vj6(context, null);
        this.b = vj6Var;
        n9c.X(vj6Var, l8c.u6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setGravity(17);
        vj6Var.setText(xo6.M0(2131749879, null));
        vj6Var.setMaxWidth(cn.M(200.0f));
        j.addView(vj6Var, mgf.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = l8c.xi;
        n9c.X(textView2, i, h8cVar);
        l4a W = l8c.W(l8c.q1(0.1f, l8c.u0(i, h8cVar)), 6, 6);
        j9c K = n9c.K(0.1f, i);
        textView2.setBackground(W);
        n9c.j(textView2, W, null, K, h8cVar);
        textView2.setGravity(17);
        textView2.setText(xo6.M0(2131749880, null));
        textView2.setPadding(cn.M(13.0f), 0, cn.M(13.0f), 0);
        anf.a(textView2);
        j.addView(textView2, mgf.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(xt9Var);
    }

    public void setUnlisted(CharSequence charSequence) {
        int i;
        CharSequence M0;
        float f;
        int i2;
        if (charSequence != null) {
            i = 2131749259;
        } else {
            i = 2131749878;
        }
        this.a.setText(xo6.M0(i, null));
        if (charSequence != null) {
            M0 = charSequence;
        } else {
            M0 = xo6.M0(2131749879, null);
        }
        vj6 vj6Var = this.b;
        vj6Var.setText(M0);
        if (charSequence != null) {
            f = 220.0f;
        } else {
            f = 200.0f;
        }
        vj6Var.setMaxWidth(cn.M(f));
        if (charSequence != null) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.c.setVisibility(i2);
    }
}
