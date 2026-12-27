package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class aa8 extends d01 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final z71 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public aa8(int i, krd krdVar, qhe qheVar, Context context) {
        super(1, krdVar, context, true);
        this.a = i;
        ft ftVar = kq7.w1(i).r4;
        this.k1 = Math.max(ftVar.q.f(), 10000000L);
        long f = ftVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = ord.U6;
        q0(i2);
        G(i2);
        this.d0 = i2;
        LinearLayout j = de9.j(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(qo6.M0(2131749377, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(8388627);
        qsd.X(textView, ord.A6, krdVar);
        j.addView(textView, tzg.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z98.z0(context, krdVar);
        j.addView(z0, tzg.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(qo6.M0(2131749383, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(an.o());
        qsd.X(textView2, ord.F6, krdVar);
        z0.addView(textView2, tzg.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, tzg.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231971);
        frameLayout.addView(imageView, tzg.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(ord.u0(ord.i6, krdVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(ord.u0(ord.B6, krdVar));
        frameLayout.addView(editTextBoldCursor, tzg.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        qsd.X(textView3, ord.s6, krdVar);
        TextView m = g19.m(frameLayout, textView3, tzg.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, tzg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        z71 g = ayb.g(24, krdVar, context, true);
        this.p1 = g;
        g.setOnClickListener(new j46(this, qheVar, (byte) 17));
        j.addView(g, tzg.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j;
        ah0 ah0Var = new ah0(context, i, il.b, krdVar);
        ah0Var.a();
        m6h.a(ah0Var);
        ah0Var.setOnClickListener(new o30((byte) 12));
        this.c.addView(ah0Var, tzg.d(-2, -2.0f, 49, 0.0f, (an.m / an.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new is6(this, (byte) 7));
        z0(0L);
    }

    @Override
    public final void show() {
        super.show();
        an.i3(new s28(this, (byte) 6), 50L);
    }

    public final void z0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        il ilVar = il.b;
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
            i2 = ord.A6;
        } else {
            i2 = ord.k7;
        }
        qsd.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.n1;
        vk0.h();
        textView.setText(vk0.f("USD", 2, (long) ((j / 1.0E9d) * kq7.w1(this.a).r4.k.i * 100.0d), false));
        int i7 = this.s1;
        int i8 = i7 & 2;
        TextView textView2 = this.o1;
        if (i8 != 0) {
            de9.q(null, null, 2131749382, new Object[]{hl.j(this.l1, ilVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            de9.q(null, null, 2131749381, new Object[]{hl.j(this.k1, ilVar).d()}, textView2);
        } else {
            if (!this.t1 && !this.w1) {
                i3 = 2131749388;
            } else {
                i3 = 2131749387;
            }
            textView2.setText(qo6.M0(i3, null));
        }
        TextView textView3 = this.o1;
        if (this.s1 == 0) {
            i4 = ord.s6;
        } else {
            i4 = ord.k7;
        }
        qsd.X(textView3, i4, this.K0);
        z71 z71Var = this.p1;
        if (this.t1) {
            i5 = 2131749518;
        } else {
            i5 = 2131749384;
        }
        z71Var.i(qo6.a0(null, null, i5, hl.j(j, ilVar).b()), true, true);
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
        g19.t(animate, f, 180L);
    }
}
