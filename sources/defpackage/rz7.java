package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rz7 extends sy0 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final k61 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public rz7(int i, wue wueVar, yjf yjfVar, Context context) {
        super(1, wueVar, context, true);
        this.a = i;
        us usVar = gg7.w1(i).r4;
        this.k1 = Math.max(usVar.q.f(), 10000000L);
        long f = usVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = ave.U6;
        p0(i2);
        F(i2);
        this.d0 = i2;
        LinearLayout j = dd8.j(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(rf6.M0(2131749377, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(8388627);
        bwe.X(textView, ave.A6, wueVar);
        j.addView(textView, g2i.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = qz7.y0(context, wueVar);
        j.addView(y0, g2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(rf6.M0(2131749383, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pm.o());
        bwe.X(textView2, ave.F6, wueVar);
        y0.addView(textView2, g2i.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, g2i.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231971);
        frameLayout.addView(imageView, g2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(ave.u0(ave.i6, wueVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(ave.u0(ave.B6, wueVar));
        frameLayout.addView(editTextBoldCursor, g2i.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        bwe.X(textView3, ave.s6, wueVar);
        TextView m = qp8.m(frameLayout, textView3, g2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, g2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        k61 i3 = loa.i(24, wueVar, context, true);
        this.p1 = i3;
        i3.setOnClickListener(new kx5(this, yjfVar, (byte) 16));
        j.addView(i3, g2i.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j;
        bg0 bg0Var = new bg0(context, i, xk.b, wueVar);
        bg0Var.a();
        u8i.a(bg0Var);
        bg0Var.setOnClickListener(new u20((byte) 12));
        this.c.addView(bg0Var, g2i.d(-2, -2.0f, 49, 0.0f, (pm.m / pm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 16));
        y0(0L);
    }

    @Override
    public final void show() {
        super.show();
        pm.i3(new sr7(this, (byte) 7), 50L);
    }

    public final void y0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        xk xkVar = xk.b;
        this.r1 = j;
        boolean z = false;
        this.s1 = 0;
        if (j > this.l1) {
            this.s1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 > 0 && j < this.k1) {
            i |= 1;
            this.s1 = i;
        }
        EditTextBoldCursor editTextBoldCursor = this.m1;
        if (i == 0) {
            i2 = ave.A6;
        } else {
            i2 = ave.k7;
        }
        bwe.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.n1;
        wj0.h();
        textView.setText(wj0.f("USD", 2, (long) ((j / 1.0E9d) * gg7.w1(this.a).r4.k.i * 100.0d), false));
        int i7 = this.s1;
        int i8 = i7 & 2;
        TextView textView2 = this.o1;
        if (i8 != 0) {
            dd8.p(null, null, 2131749382, new Object[]{wk.j(this.l1, xkVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            dd8.p(null, null, 2131749381, new Object[]{wk.j(this.k1, xkVar).d()}, textView2);
        } else {
            if (!this.t1 && !this.w1) {
                i3 = 2131749388;
            } else {
                i3 = 2131749387;
            }
            textView2.setText(rf6.M0(i3, null));
        }
        TextView textView3 = this.o1;
        if (this.s1 == 0) {
            i4 = ave.s6;
        } else {
            i4 = ave.k7;
        }
        bwe.X(textView3, i4, this.K0);
        k61 k61Var = this.p1;
        if (this.t1) {
            i5 = 2131749518;
        } else {
            i5 = 2131749384;
        }
        k61Var.i(rf6.a0(null, null, i5, wk.j(j, xkVar).b()), true, true);
        if (i6 > 0 && this.s1 == 0 && (!this.t1 || j != this.u1)) {
            z = true;
        }
        this.p1.setEnabled(z);
        this.p1.setClickable(z);
        ViewPropertyAnimator animate = this.p1.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        qp8.t(animate, f, 180L);
    }
}
