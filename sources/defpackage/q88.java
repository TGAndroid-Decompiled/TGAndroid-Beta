package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q88 extends jz0 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final f71 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public q88(int i, f6c f6cVar, yvc yvcVar, Context context) {
        super(1, f6cVar, context, true);
        this.a = i;
        hs hsVar = ep7.s1(i).q4;
        this.k1 = Math.max(hsVar.q.f(), 10000000L);
        long f = hsVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = j6c.U6;
        o0(i2);
        G(i2);
        this.d0 = i2;
        LinearLayout k = le9.k(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(on6.M0(2131749420, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(8388627);
        m7c.X(textView, j6c.A6, f6cVar);
        k.addView(textView, zdf.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout x0 = o88.x0(context, f6cVar);
        k.addView(x0, zdf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(on6.M0(2131749426, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cm.o());
        m7c.X(textView2, j6c.F6, f6cVar);
        x0.addView(textView2, zdf.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        x0.addView(frameLayout, zdf.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231970);
        frameLayout.addView(imageView, zdf.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(j6c.u0(j6c.i6, f6cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(j6c.u0(j6c.B6, f6cVar));
        frameLayout.addView(editTextBoldCursor, zdf.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        m7c.X(textView3, j6c.s6, f6cVar);
        TextView l = wz8.l(frameLayout, textView3, zdf.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = l;
        l.setTextSize(1, 14.0f);
        k.addView(l, zdf.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        f71 f2 = cyb.f(24, f6cVar, context, true);
        this.p1 = f2;
        f2.setOnClickListener(new k36(this, yvcVar, (byte) 17));
        k.addView(f2, zdf.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = k;
        cg0 cg0Var = new cg0(context, i, kk.b, f6cVar);
        cg0Var.a();
        nkf.a(cg0Var);
        cg0Var.setOnClickListener(new p20((byte) 12));
        this.c.addView(cg0Var, zdf.d(-2, -2.0f, 49, 0.0f, (cm.m / cm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new xr6(this, (byte) 6));
        x0(0L);
    }

    @Override
    public final void show() {
        super.show();
        cm.g3(new p88(this, (byte) 0), 50L);
    }

    public final void x0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        kk kkVar = kk.b;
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
            i2 = j6c.A6;
        } else {
            i2 = j6c.k7;
        }
        m7c.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.n1;
        yj0.h();
        textView.setText(yj0.f("USD", 2, (long) ((j / 1.0E9d) * ep7.s1(this.a).q4.k.i * 100.0d), false));
        int i7 = this.s1;
        int i8 = i7 & 2;
        TextView textView2 = this.o1;
        if (i8 != 0) {
            le9.r(null, null, 2131749425, new Object[]{jk.j(this.l1, kkVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            le9.r(null, null, 2131749424, new Object[]{jk.j(this.k1, kkVar).d()}, textView2);
        } else {
            if (!this.t1 && !this.w1) {
                i3 = 2131749431;
            } else {
                i3 = 2131749430;
            }
            textView2.setText(on6.M0(i3, null));
        }
        TextView textView3 = this.o1;
        if (this.s1 == 0) {
            i4 = j6c.s6;
        } else {
            i4 = j6c.k7;
        }
        m7c.X(textView3, i4, this.K0);
        f71 f71Var = this.p1;
        if (this.t1) {
            i5 = 2131749561;
        } else {
            i5 = 2131749427;
        }
        f71Var.i(on6.a0(null, null, i5, jk.j(j, kkVar).b()), true, true);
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
        wz8.t(animate, f, 180L);
    }
}
