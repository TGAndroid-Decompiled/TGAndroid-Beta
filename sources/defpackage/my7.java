package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class my7 extends ky0 {
    public final long h1;
    public final long i1;
    public final EditTextBoldCursor j1;
    public final TextView k1;
    public final TextView l1;
    public final a61 m1;
    public final TextView n1;
    public long o1;
    public int p1;
    public boolean q1;
    public long r1;
    public boolean s1;
    public boolean t1;

    public my7(int i, rtb rtbVar, pic picVar, Context context) {
        super(1, rtbVar, context, true);
        this.a = i;
        sr srVar = yg7.s1(i).l4;
        this.h1 = Math.max(srVar.q.f(), 10000000L);
        long f = srVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = wtb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout j = cn9.j(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(of6.M0(2131749469, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(8388627);
        uub.X(textView, wtb.G6, rtbVar);
        j.addView(textView, sye.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = ly7.y0(context, rtbVar);
        j.addView(y0, sye.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(of6.M0(2131749475, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ol.o());
        uub.X(textView2, wtb.L6, rtbVar);
        y0.addView(textView2, sye.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, sye.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231964);
        frameLayout.addView(imageView, sye.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.j1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ol.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(wtb.v0(wtb.o6, rtbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(wtb.v0(wtb.H6, rtbVar));
        frameLayout.addView(editTextBoldCursor, sye.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        uub.X(textView3, wtb.y6, rtbVar);
        TextView l = np8.l(frameLayout, textView3, sye.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, sye.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        a61 i3 = ttb.i(24, rtbVar, context, true);
        this.m1 = i3;
        i3.setOnClickListener(new qz5(this, picVar, (byte) 14));
        j.addView(i3, sye.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j;
        ff0 ff0Var = new ff0(context, i, wj.b, rtbVar);
        ff0Var.a();
        d5f.a(ff0Var);
        ff0Var.setOnClickListener(new v10((byte) 11));
        this.c.addView(ff0Var, sye.d(-2, -2.0f, 49, 0.0f, (ol.m / ol.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new ol6(this, (byte) 4));
        y0(0L);
    }

    @Override
    public final void show() {
        super.show();
        ol.e3(new nf7(this, (byte) 19), 50L);
    }

    public final void y0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        wj wjVar = wj.b;
        this.o1 = j;
        boolean z = false;
        this.p1 = 0;
        if (j > this.i1) {
            this.p1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 > 0 && j < this.h1) {
            i |= 1;
            this.p1 = i;
        }
        EditTextBoldCursor editTextBoldCursor = this.j1;
        if (i == 0) {
            i2 = wtb.G6;
        } else {
            i2 = wtb.q7;
        }
        uub.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.k1;
        aj0.h();
        textView.setText(aj0.f("USD", 2, (long) ((j / 1.0E9d) * yg7.s1(this.a).l4.k.i * 100.0d), false));
        int i7 = this.p1;
        int i8 = i7 & 2;
        TextView textView2 = this.l1;
        if (i8 != 0) {
            cn9.r(null, null, 2131749474, new Object[]{vj.j(this.i1, wjVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            cn9.r(null, null, 2131749473, new Object[]{vj.j(this.h1, wjVar).d()}, textView2);
        } else {
            if (!this.q1 && !this.t1) {
                i3 = 2131749480;
            } else {
                i3 = 2131749479;
            }
            textView2.setText(of6.M0(i3, null));
        }
        TextView textView3 = this.l1;
        if (this.p1 == 0) {
            i4 = wtb.y6;
        } else {
            i4 = wtb.q7;
        }
        uub.X(textView3, i4, this.H0);
        a61 a61Var = this.m1;
        if (this.q1) {
            i5 = 2131749607;
        } else {
            i5 = 2131749476;
        }
        a61Var.i(of6.a0(null, null, i5, vj.j(j, wjVar).b()), true, true);
        if (i6 > 0 && this.p1 == 0 && (!this.q1 || j != this.r1)) {
            z = true;
        }
        this.m1.setEnabled(z);
        this.m1.setClickable(z);
        ViewPropertyAnimator animate = this.m1.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        np8.s(animate, f, 180L);
    }
}
