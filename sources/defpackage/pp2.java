package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class pp2 extends mz0 {
    public final hi2 O1;
    public ahc P1;

    public pp2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((hvb) null, context, false);
        int i;
        int i2;
        this.A1 = pl.M(30.0f);
        td9 td9Var = this.j1;
        int i3 = this.s0;
        td9Var.setPadding(i3, 0, i3, pl.M(130.0f) + pl.n);
        this.j1.setClipToPadding(false);
        b61 b61Var = new b61(this.H0, context, true);
        b61Var.setText(ag6.M0(2131752562, null));
        b61Var.e();
        b61Var.f();
        b61Var.setOnClickListener(new s91(this, (byte) 18));
        boolean V = ne2.V(chat);
        b61 b61Var2 = new b61(this.H0, context, true);
        if (V) {
            i = 2131751881;
        } else {
            i = 2131751879;
        }
        b61Var2.setText(ag6.M0(i, null));
        b61Var2.f();
        b61Var2.setOnClickListener(new sc1(this, runnable, (byte) 23));
        hi2 hi2Var = new hi2(context, (byte) 3);
        TextView textView = (TextView) hi2Var.d;
        TextView textView2 = (TextView) hi2Var.c;
        this.O1 = hi2Var;
        hi2Var.setPadding(pl.M(20.0f), 0, pl.M(20.0f), pl.M(17.0f));
        ((bf0) hi2Var.b).g(chat, new pc0(chat));
        textView2.setText(uh3.l(chat));
        int i4 = lvb.G6;
        jwb.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new no2(2131231949, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751882;
        } else {
            i2 = 2131751880;
        }
        spannableStringBuilder.append((CharSequence) ag6.M0(i2, null));
        jwb.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(b61Var2, j0f.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(70.0f) + pl.n));
        this.b.addView(b61Var, j0f.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(12.0f) + pl.n));
        this.P1.O(false);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new ba2(this, (byte) 8), this.H0);
        this.P1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }
}
