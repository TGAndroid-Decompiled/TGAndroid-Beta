package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class nn9 extends FrameLayout {
    public final TextView a;
    public final ud6 b;
    public final TextView c;

    public nn9(Context context, dn9 dn9Var, k0c k0cVar) {
        super(context);
        LinearLayout i = nu9.i(context, 1);
        addView(i, n6f.e(-1, -2, 23));
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new cd9(2131624319, bm.M(130.0f), bm.M(130.0f)));
        i.addView(mf0Var, n6f.r(130, 130, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setText(wi6.M0(2131749911, null));
        i.addView(textView, n6f.t(-2, -2, 17, 32, 12, 32, 9));
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        r1c.X(ud6Var, p0c.u6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setGravity(17);
        ud6Var.setText(wi6.M0(2131749912, null));
        ud6Var.setMaxWidth(bm.M(200.0f));
        i.addView(ud6Var, n6f.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i2 = p0c.xi;
        r1c.X(textView2, i2, k0cVar);
        tx9 W = p0c.W(p0c.p1(0.1f, p0c.u0(i2, k0cVar)), 6, 6);
        n1c K = r1c.K(0.1f, i2);
        textView2.setBackground(W);
        r1c.j(textView2, W, null, K, k0cVar);
        textView2.setGravity(17);
        textView2.setText(wi6.M0(2131749913, null));
        textView2.setPadding(bm.M(13.0f), 0, bm.M(13.0f), 0);
        bdf.a(textView2);
        i.addView(textView2, n6f.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(dn9Var);
    }

    public void setUnlisted(CharSequence charSequence) {
        int i;
        CharSequence M0;
        float f;
        int i2;
        if (charSequence != null) {
            i = 2131749292;
        } else {
            i = 2131749911;
        }
        this.a.setText(wi6.M0(i, null));
        if (charSequence != null) {
            M0 = charSequence;
        } else {
            M0 = wi6.M0(2131749912, null);
        }
        ud6 ud6Var = this.b;
        ud6Var.setText(M0);
        if (charSequence != null) {
            f = 220.0f;
        } else {
            f = 200.0f;
        }
        ud6Var.setMaxWidth(bm.M(f));
        if (charSequence != null) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.c.setVisibility(i2);
    }
}
