package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class jq2 extends wz0 {
    public final cj2 O1;
    public vjc P1;

    public jq2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((cyb) null, context, false);
        int i;
        int i2;
        this.A1 = bm.M(30.0f);
        gg9 gg9Var = this.j1;
        int i3 = this.s0;
        gg9Var.setPadding(i3, 0, i3, bm.M(130.0f) + bm.n);
        this.j1.setClipToPadding(false);
        o61 o61Var = new o61(this.H0, context, true);
        o61Var.setText(ki6.M0(2131752564, null));
        o61Var.e();
        o61Var.f();
        o61Var.setOnClickListener(new x81(this, (byte) 19));
        boolean V = bf2.V(chat);
        o61 o61Var2 = new o61(this.H0, context, true);
        if (V) {
            i = 2131751883;
        } else {
            i = 2131751881;
        }
        o61Var2.setText(ki6.M0(i, null));
        o61Var2.f();
        o61Var2.setOnClickListener(new fd1(this, runnable, (byte) 23));
        cj2 cj2Var = new cj2(context, (byte) 3);
        TextView textView = (TextView) cj2Var.d;
        TextView textView2 = (TextView) cj2Var.c;
        this.O1 = cj2Var;
        cj2Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(17.0f));
        ((mf0) cj2Var.b).g(chat, new ad0(chat));
        textView2.setText(si3.l(chat));
        int i4 = gyb.A6;
        izb.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new ip2(2131231950, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751884;
        } else {
            i2 = 2131751882;
        }
        spannableStringBuilder.append((CharSequence) ki6.M0(i2, null));
        izb.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(o61Var2, l3f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(70.0f) + bm.n));
        this.b.addView(o61Var, l3f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
        this.P1.O(false);
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, true, new la2(this, (byte) 8), this.H0);
        this.P1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }
}
