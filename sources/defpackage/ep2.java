package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ep2 extends nz0 {
    public final zh2 S1;
    public ncc T1;

    public ep2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((wqb) null, context, false);
        int i;
        int i2;
        this.E1 = hm.L(30.0f);
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, hm.L(130.0f) + hm.n);
        this.n1.setClipToPadding(false);
        c61 c61Var = new c61(this.J0, context, true);
        c61Var.setText(nd6.M0(2131752538, null));
        c61Var.e();
        c61Var.f();
        c61Var.setOnClickListener(new l81(this, (byte) 19));
        boolean V = de2.V(chat);
        c61 c61Var2 = new c61(this.J0, context, true);
        if (V) {
            i = 2131751857;
        } else {
            i = 2131751855;
        }
        c61Var2.setText(nd6.M0(i, null));
        c61Var2.f();
        c61Var2.setOnClickListener(new tc1(this, runnable, (byte) 23));
        zh2 zh2Var = new zh2(context, (byte) 3);
        TextView textView = (TextView) zh2Var.d;
        TextView textView2 = (TextView) zh2Var.c;
        this.S1 = zh2Var;
        zh2Var.setPadding(hm.L(20.0f), 0, hm.L(20.0f), hm.L(17.0f));
        ((df0) zh2Var.b).g(chat, new rc0(chat));
        textView2.setText(fh3.l(chat));
        int i4 = brb.G6;
        asb.X(textView2, i4, this.J0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new do2(2131231947, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751858;
        } else {
            i2 = 2131751856;
        }
        spannableStringBuilder.append((CharSequence) nd6.M0(i2, null));
        asb.X(textView, i4, this.J0);
        textView.setText(spannableStringBuilder);
        this.b.addView(c61Var2, dve.f(48.0f, -1, 80, hm.L(12.0f) + this.u0, 0, hm.L(12.0f) + this.u0, hm.L(70.0f) + hm.n));
        this.b.addView(c61Var, dve.f(48.0f, -1, 80, hm.L(12.0f) + this.u0, 0, hm.L(12.0f) + this.u0, hm.L(12.0f) + hm.n));
        this.T1.O(false);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new q92(this, (byte) 8), this.J0);
        this.T1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return null;
    }
}
