package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class js2 extends e11 {
    public final zk2 R1;
    public wde S1;

    public js2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super(2, 0, (krd) null, context, false);
        int i;
        int i2;
        this.D1 = an.M(30.0f);
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, an.M(130.0f) + an.n);
        this.m1.setClipToPadding(false);
        z71 z71Var = new z71(this.K0, context, true);
        z71Var.setText(qo6.M0(2131752532, null));
        z71Var.e();
        z71Var.f();
        z71Var.setOnClickListener(new t91(this, (byte) 20));
        boolean V = yg2.V(chat);
        z71 z71Var2 = new z71(this.K0, context, true);
        if (V) {
            i = 2131751847;
        } else {
            i = 2131751845;
        }
        z71Var2.setText(qo6.M0(i, null));
        z71Var2.f();
        z71Var2.setOnClickListener(new pe1(this, runnable, (byte) 23));
        zk2 zk2Var = new zk2(context, (byte) 3);
        TextView textView = (TextView) zk2Var.d;
        TextView textView2 = (TextView) zk2Var.c;
        this.R1 = zk2Var;
        zk2Var.setPadding(an.M(20.0f), 0, an.M(20.0f), an.M(17.0f));
        ((vg0) zk2Var.b).g(chat, new je0(chat));
        textView2.setText(dm3.l(chat));
        int i4 = ord.A6;
        qsd.X(textView2, i4, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new hr2(2131231955, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751848;
        } else {
            i2 = 2131751846;
        }
        spannableStringBuilder.append((CharSequence) qo6.M0(i2, null));
        qsd.X(textView, i4, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(z71Var2, tzg.f(48.0f, -1, 80, an.M(12.0f) + this.v0, 0, an.M(12.0f) + this.v0, an.M(70.0f) + an.n));
        this.b.addView(z71Var, tzg.f(48.0f, -1, 80, an.M(12.0f) + this.v0, 0, an.M(12.0f) + this.v0, an.M(12.0f) + an.n));
        this.S1.O(false);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new hc2(this, (byte) 8), this.K0);
        this.S1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }
}
