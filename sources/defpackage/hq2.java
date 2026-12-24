package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class hq2 extends sz0 {
    public final cj2 O1;
    public jmc P1;

    public hq2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super(2, 0, (k0c) null, context, false);
        int i;
        int i2;
        this.A1 = bm.M(30.0f);
        bi9 bi9Var = this.j1;
        int i3 = this.s0;
        bi9Var.setPadding(i3, 0, i3, bm.M(130.0f) + bm.n);
        this.j1.setClipToPadding(false);
        l61 l61Var = new l61(this.H0, context, true);
        l61Var.setText(wi6.M0(2131752564, null));
        l61Var.e();
        l61Var.f();
        l61Var.setOnClickListener(new u81(this, (byte) 19));
        boolean V = bf2.V(chat);
        l61 l61Var2 = new l61(this.H0, context, true);
        if (V) {
            i = 2131751880;
        } else {
            i = 2131751878;
        }
        l61Var2.setText(wi6.M0(i, null));
        l61Var2.f();
        l61Var2.setOnClickListener(new cd1(this, runnable, (byte) 23));
        cj2 cj2Var = new cj2(context, (byte) 3);
        TextView textView = (TextView) cj2Var.d;
        TextView textView2 = (TextView) cj2Var.c;
        this.O1 = cj2Var;
        cj2Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(17.0f));
        ((mf0) cj2Var.b).g(chat, new ad0(chat));
        textView2.setText(qi3.l(chat));
        int i4 = p0c.A6;
        r1c.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new gp2(2131231954, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751881;
        } else {
            i2 = 2131751879;
        }
        spannableStringBuilder.append((CharSequence) wi6.M0(i2, null));
        r1c.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(l61Var2, o6f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(70.0f) + bm.n));
        this.b.addView(l61Var, o6f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
        this.P1.O(false);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new ka2(this, (byte) 8), this.H0);
        this.P1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }
}
