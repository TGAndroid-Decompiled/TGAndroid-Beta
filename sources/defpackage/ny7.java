package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ny7 extends ky0 {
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

    public ny7(int i, stb stbVar, qic qicVar, Context context) {
        super(1, stbVar, context, true);
        this.a = i;
        sr srVar = zg7.s1(i).l4;
        this.h1 = Math.max(srVar.q.f(), 10000000L);
        long f = srVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = xtb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout j = dn9.j(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(pf6.M0(2131749469, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(8388627);
        vub.X(textView, xtb.G6, stbVar);
        j.addView(textView, tye.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = my7.y0(context, stbVar);
        j.addView(y0, tye.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(pf6.M0(2131749475, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ol.o());
        vub.X(textView2, xtb.L6, stbVar);
        y0.addView(textView2, tye.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, tye.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231964);
        frameLayout.addView(imageView, tye.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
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
        editTextBoldCursor.setCursorColor(xtb.v0(xtb.o6, stbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(xtb.v0(xtb.H6, stbVar));
        frameLayout.addView(editTextBoldCursor, tye.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        vub.X(textView3, xtb.y6, stbVar);
        TextView l = op8.l(frameLayout, textView3, tye.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, tye.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        a61 i3 = utb.i(24, stbVar, context, true);
        this.m1 = i3;
        i3.setOnClickListener(new rz5(this, qicVar, (byte) 14));
        j.addView(i3, tye.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j;
        ff0 ff0Var = new ff0(context, i, wj.b, stbVar);
        ff0Var.a();
        e5f.a(ff0Var);
        ff0Var.setOnClickListener(new v10((byte) 11));
        this.c.addView(ff0Var, tye.d(-2, -2.0f, 49, 0.0f, (ol.m / ol.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new pl6(this, (byte) 4));
        y0(0L);
    }

    @Override
    public final void show() {
        super.show();
        ol.e3(new of7(this, (byte) 19), 50L);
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
            i2 = xtb.G6;
        } else {
            i2 = xtb.q7;
        }
        vub.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.k1;
        aj0.h();
        textView.setText(aj0.f("USD", 2, (long) ((j / 1.0E9d) * zg7.s1(this.a).l4.k.i * 100.0d), false));
        int i7 = this.p1;
        int i8 = i7 & 2;
        TextView textView2 = this.l1;
        if (i8 != 0) {
            dn9.r(null, null, 2131749474, new Object[]{vj.j(this.i1, wjVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            dn9.r(null, null, 2131749473, new Object[]{vj.j(this.h1, wjVar).d()}, textView2);
        } else {
            if (!this.q1 && !this.t1) {
                i3 = 2131749480;
            } else {
                i3 = 2131749479;
            }
            textView2.setText(pf6.M0(i3, null));
        }
        TextView textView3 = this.l1;
        if (this.p1 == 0) {
            i4 = xtb.y6;
        } else {
            i4 = xtb.q7;
        }
        vub.X(textView3, i4, this.H0);
        a61 a61Var = this.m1;
        if (this.q1) {
            i5 = 2131749607;
        } else {
            i5 = 2131749476;
        }
        a61Var.i(pf6.a0(null, null, i5, vj.j(j, wjVar).b()), true, true);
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
        op8.s(animate, f, 180L);
    }
}
