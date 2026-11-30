package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ho2 extends oy0 {
    public final ah2 S1;
    public ccc T1;

    public ho2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((kqb) null, context, false);
        int i;
        int i2;
        this.E1 = gl.M(30.0f);
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, gl.M(130.0f) + gl.n);
        this.n1.setClipToPadding(false);
        d51 d51Var = new d51(this.J0, context, true);
        d51Var.setText(sc6.M0(2131752562, null));
        d51Var.e();
        d51Var.f();
        d51Var.setOnClickListener(new t81(this, (byte) 18));
        boolean V = fd2.V(chat);
        d51 d51Var2 = new d51(this.J0, context, true);
        if (V) {
            i = 2131751881;
        } else {
            i = 2131751879;
        }
        d51Var2.setText(sc6.M0(i, null));
        d51Var2.f();
        d51Var2.setOnClickListener(new ub1(this, runnable, (byte) 23));
        ah2 ah2Var = new ah2(context, (byte) 3);
        TextView textView = (TextView) ah2Var.d;
        TextView textView2 = (TextView) ah2Var.c;
        this.S1 = ah2Var;
        ah2Var.setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(17.0f));
        ((de0) ah2Var.b).g(chat, new rb0(chat));
        textView2.setText(fg3.l(chat));
        int i4 = pqb.G6;
        nrb.X(textView2, i4, this.J0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new fn2(2131231949, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751882;
        } else {
            i2 = 2131751880;
        }
        spannableStringBuilder.append((CharSequence) sc6.M0(i2, null));
        nrb.X(textView, i4, this.J0);
        textView.setText(spannableStringBuilder);
        this.b.addView(d51Var2, que.f(48.0f, -1, 80, gl.M(12.0f) + this.u0, 0, gl.M(12.0f) + this.u0, gl.M(70.0f) + gl.n));
        this.b.addView(d51Var, que.f(48.0f, -1, 80, gl.M(12.0f) + this.u0, 0, gl.M(12.0f) + this.u0, gl.M(12.0f) + gl.n));
        this.T1.O(false);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new t82(this, (byte) 8), this.J0);
        this.T1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return null;
    }
}
