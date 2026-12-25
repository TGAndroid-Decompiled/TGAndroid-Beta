package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ps2 extends j11 {
    public final gl2 R1;
    public jtc S1;

    public ps2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super(2, 0, (z6c) null, context, false);
        int i;
        int i2;
        this.D1 = cn.M(30.0f);
        un9 un9Var = this.m1;
        int i3 = this.v0;
        un9Var.setPadding(i3, 0, i3, cn.M(130.0f) + cn.n);
        this.m1.setClipToPadding(false);
        d81 d81Var = new d81(this.K0, context, true);
        d81Var.setText(uo6.M0(2131752532, null));
        d81Var.e();
        d81Var.f();
        d81Var.setOnClickListener(new x91(this, (byte) 20));
        boolean V = fh2.V(chat);
        d81 d81Var2 = new d81(this.K0, context, true);
        if (V) {
            i = 2131751847;
        } else {
            i = 2131751845;
        }
        d81Var2.setText(uo6.M0(i, null));
        d81Var2.f();
        d81Var2.setOnClickListener(new te1(this, runnable, (byte) 23));
        gl2 gl2Var = new gl2(context, (byte) 3);
        TextView textView = (TextView) gl2Var.d;
        TextView textView2 = (TextView) gl2Var.c;
        this.R1 = gl2Var;
        gl2Var.setPadding(cn.M(20.0f), 0, cn.M(20.0f), cn.M(17.0f));
        ((yg0) gl2Var.b).g(chat, new le0(chat));
        textView2.setText(im3.l(chat));
        int i4 = d7c.A6;
        f8c.X(textView2, i4, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new nr2(2131231955, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751848;
        } else {
            i2 = 2131751846;
        }
        spannableStringBuilder.append((CharSequence) uo6.M0(i2, null));
        f8c.X(textView, i4, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(d81Var2, eff.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(70.0f) + cn.n));
        this.b.addView(d81Var, eff.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(12.0f) + cn.n));
        this.S1.O(false);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new nc2(this, (byte) 8), this.K0);
        this.S1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }
}
