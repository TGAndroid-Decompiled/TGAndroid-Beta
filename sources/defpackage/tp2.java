package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class tp2 extends rz0 {
    public final mi2 O1;
    public hhc P1;

    public tp2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((nvb) null, context, false);
        int i;
        int i2;
        this.A1 = ul.M(30.0f);
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, ul.M(130.0f) + ul.n);
        this.j1.setClipToPadding(false);
        g61 g61Var = new g61(this.H0, context, true);
        g61Var.setText(fg6.M0(2131752563, null));
        g61Var.e();
        g61Var.f();
        g61Var.setOnClickListener(new x91(this, (byte) 18));
        boolean V = se2.V(chat);
        g61 g61Var2 = new g61(this.H0, context, true);
        if (V) {
            i = 2131751882;
        } else {
            i = 2131751880;
        }
        g61Var2.setText(fg6.M0(i, null));
        g61Var2.f();
        g61Var2.setOnClickListener(new xc1(this, runnable, (byte) 23));
        mi2 mi2Var = new mi2(context, (byte) 3);
        TextView textView = (TextView) mi2Var.d;
        TextView textView2 = (TextView) mi2Var.c;
        this.O1 = mi2Var;
        mi2Var.setPadding(ul.M(20.0f), 0, ul.M(20.0f), ul.M(17.0f));
        ((gf0) mi2Var.b).g(chat, new uc0(chat));
        textView2.setText(ai3.l(chat));
        int i4 = svb.G6;
        qwb.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new ro2(2131231949, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751883;
        } else {
            i2 = 2131751881;
        }
        spannableStringBuilder.append((CharSequence) fg6.M0(i2, null));
        qwb.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(g61Var2, n0f.f(48.0f, -1, 80, ul.M(12.0f) + this.s0, 0, ul.M(12.0f) + this.s0, ul.M(70.0f) + ul.n));
        this.b.addView(g61Var, n0f.f(48.0f, -1, 80, ul.M(12.0f) + this.s0, 0, ul.M(12.0f) + this.s0, ul.M(12.0f) + ul.n));
        this.P1.O(false);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new ga2(this, (byte) 8), this.H0);
        this.P1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }
}
