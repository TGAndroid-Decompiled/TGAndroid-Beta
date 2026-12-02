package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class op2 extends lz0 {
    public final hi2 O1;
    public lfc P1;

    public op2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((stb) null, context, false);
        int i;
        int i2;
        this.A1 = ol.M(30.0f);
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, ol.M(130.0f) + ol.n);
        this.j1.setClipToPadding(false);
        a61 a61Var = new a61(this.H0, context, true);
        a61Var.setText(pf6.M0(2131752562, null));
        a61Var.e();
        a61Var.f();
        a61Var.setOnClickListener(new r91(this, (byte) 18));
        boolean V = ne2.V(chat);
        a61 a61Var2 = new a61(this.H0, context, true);
        if (V) {
            i = 2131751881;
        } else {
            i = 2131751879;
        }
        a61Var2.setText(pf6.M0(i, null));
        a61Var2.f();
        a61Var2.setOnClickListener(new rc1(this, runnable, (byte) 23));
        hi2 hi2Var = new hi2(context, (byte) 3);
        TextView textView = (TextView) hi2Var.d;
        TextView textView2 = (TextView) hi2Var.c;
        this.O1 = hi2Var;
        hi2Var.setPadding(ol.M(20.0f), 0, ol.M(20.0f), ol.M(17.0f));
        ((af0) hi2Var.b).g(chat, new oc0(chat));
        textView2.setText(uh3.l(chat));
        int i4 = xtb.G6;
        vub.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new mo2(2131231949, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751882;
        } else {
            i2 = 2131751880;
        }
        spannableStringBuilder.append((CharSequence) pf6.M0(i2, null));
        vub.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(a61Var2, tye.f(48.0f, -1, 80, ol.M(12.0f) + this.s0, 0, ol.M(12.0f) + this.s0, ol.M(70.0f) + ol.n));
        this.b.addView(a61Var, tye.f(48.0f, -1, 80, ol.M(12.0f) + this.s0, 0, ol.M(12.0f) + this.s0, ol.M(12.0f) + ol.n));
        this.P1.O(false);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new ba2(this, (byte) 8), this.H0);
        this.P1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }
}
