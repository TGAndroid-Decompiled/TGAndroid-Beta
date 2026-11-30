package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class io2 extends oy0 {
    public final bh2 S1;
    public jdc T1;

    public io2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((trb) null, context, false);
        int i;
        int i2;
        this.E1 = hl.M(30.0f);
        ra9 ra9Var = this.n1;
        int i3 = this.u0;
        ra9Var.setPadding(i3, 0, i3, hl.M(130.0f) + hl.n);
        this.n1.setClipToPadding(false);
        d51 d51Var = new d51(this.J0, context, true);
        d51Var.setText(xd6.M0(2131752562, null));
        d51Var.e();
        d51Var.f();
        d51Var.setOnClickListener(new t81(this, (byte) 18));
        boolean V = gd2.V(chat);
        d51 d51Var2 = new d51(this.J0, context, true);
        if (V) {
            i = 2131751881;
        } else {
            i = 2131751879;
        }
        d51Var2.setText(xd6.M0(i, null));
        d51Var2.f();
        d51Var2.setOnClickListener(new ub1(this, runnable, (byte) 23));
        bh2 bh2Var = new bh2(context, (byte) 3);
        TextView textView = (TextView) bh2Var.d;
        TextView textView2 = (TextView) bh2Var.c;
        this.S1 = bh2Var;
        bh2Var.setPadding(hl.M(20.0f), 0, hl.M(20.0f), hl.M(17.0f));
        ((de0) bh2Var.b).g(chat, new rb0(chat));
        textView2.setText(ig3.l(chat));
        int i4 = xrb.G6;
        vsb.X(textView2, i4, this.J0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new gn2(2131231949, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751882;
        } else {
            i2 = 2131751880;
        }
        spannableStringBuilder.append((CharSequence) xd6.M0(i2, null));
        vsb.X(textView, i4, this.J0);
        textView.setText(spannableStringBuilder);
        this.b.addView(d51Var2, rwe.f(48.0f, -1, 80, hl.M(12.0f) + this.u0, 0, hl.M(12.0f) + this.u0, hl.M(70.0f) + hl.n));
        this.b.addView(d51Var, rwe.f(48.0f, -1, 80, hl.M(12.0f) + this.u0, 0, hl.M(12.0f) + this.u0, hl.M(12.0f) + hl.n));
        this.T1.O(false);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new u82(this, (byte) 8), this.J0);
        this.T1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return null;
    }
}
