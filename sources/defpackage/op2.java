package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class op2 extends lz0 {
    public final hi2 O1;
    public kfc P1;

    public op2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((rtb) null, context, false);
        int i;
        int i2;
        this.A1 = ol.M(30.0f);
        lc9 lc9Var = this.j1;
        int i3 = this.s0;
        lc9Var.setPadding(i3, 0, i3, ol.M(130.0f) + ol.n);
        this.j1.setClipToPadding(false);
        a61 a61Var = new a61(this.H0, context, true);
        a61Var.setText(of6.M0(2131752562, null));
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
        a61Var2.setText(of6.M0(i, null));
        a61Var2.f();
        a61Var2.setOnClickListener(new rc1(this, runnable, (byte) 23));
        hi2 hi2Var = new hi2(context, (byte) 3);
        TextView textView = (TextView) hi2Var.d;
        TextView textView2 = (TextView) hi2Var.c;
        this.O1 = hi2Var;
        hi2Var.setPadding(ol.M(20.0f), 0, ol.M(20.0f), ol.M(17.0f));
        ((af0) hi2Var.b).g(chat, new oc0(chat));
        textView2.setText(uh3.l(chat));
        int i4 = wtb.G6;
        uub.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new mo2(2131231949, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751882;
        } else {
            i2 = 2131751880;
        }
        spannableStringBuilder.append((CharSequence) of6.M0(i2, null));
        uub.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(a61Var2, sye.f(48.0f, -1, 80, ol.M(12.0f) + this.s0, 0, ol.M(12.0f) + this.s0, ol.M(70.0f) + ol.n));
        this.b.addView(a61Var, sye.f(48.0f, -1, 80, ol.M(12.0f) + this.s0, 0, ol.M(12.0f) + this.s0, ol.M(12.0f) + ol.n));
        this.P1.O(false);
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, true, new ba2(this, (byte) 8), this.H0);
        this.P1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }
}
