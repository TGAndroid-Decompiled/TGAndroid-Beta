package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class bp2 extends zy0 {
    public final uh2 O1;
    public qec P1;

    public bp2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((atb) null, context, false);
        int i;
        int i2;
        this.A1 = gl.M(30.0f);
        ub9 ub9Var = this.j1;
        int i3 = this.s0;
        ub9Var.setPadding(i3, 0, i3, gl.M(130.0f) + gl.n);
        this.j1.setClipToPadding(false);
        o51 o51Var = new o51(this.H0, context, true);
        o51Var.setText(ue6.M0(2131752562, null));
        o51Var.e();
        o51Var.f();
        o51Var.setOnClickListener(new f91(this, (byte) 18));
        boolean V = ae2.V(chat);
        o51 o51Var2 = new o51(this.H0, context, true);
        if (V) {
            i = 2131751881;
        } else {
            i = 2131751879;
        }
        o51Var2.setText(ue6.M0(i, null));
        o51Var2.f();
        o51Var2.setOnClickListener(new fc1(this, runnable, (byte) 23));
        uh2 uh2Var = new uh2(context, (byte) 3);
        TextView textView = (TextView) uh2Var.d;
        TextView textView2 = (TextView) uh2Var.c;
        this.O1 = uh2Var;
        uh2Var.setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(17.0f));
        ((ne0) uh2Var.b).g(chat, new bc0(chat));
        textView2.setText(bh3.l(chat));
        int i4 = etb.G6;
        cub.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new zn2(2131231949, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751882;
        } else {
            i2 = 2131751880;
        }
        spannableStringBuilder.append((CharSequence) ue6.M0(i2, null));
        cub.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(o51Var2, vxe.f(48.0f, -1, 80, gl.M(12.0f) + this.s0, 0, gl.M(12.0f) + this.s0, gl.M(70.0f) + gl.n));
        this.b.addView(o51Var, vxe.f(48.0f, -1, 80, gl.M(12.0f) + this.s0, 0, gl.M(12.0f) + this.s0, gl.M(12.0f) + gl.n));
        this.P1.O(false);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new o92(this, (byte) 8), this.H0);
        this.P1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }
}
