package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class fa8 extends i01 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final f81 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public fa8(int i, h8c h8cVar, kyc kycVar, Context context) {
        super(1, h8cVar, context, true);
        this.a = i;
        ht htVar = pq7.v1(i).r4;
        this.k1 = Math.max(htVar.q.f(), 10000000L);
        long f = htVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = l8c.U6;
        p0(i2);
        H(i2);
        this.d0 = i2;
        LinearLayout j = dg9.j(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(xo6.M0(2131749374, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(8388627);
        n9c.X(textView, l8c.A6, h8cVar);
        j.addView(textView, mgf.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = ea8.z0(context, h8cVar);
        j.addView(z0, mgf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(xo6.M0(2131749380, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cn.o());
        n9c.X(textView2, l8c.F6, h8cVar);
        z0.addView(textView2, mgf.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, mgf.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231971);
        frameLayout.addView(imageView, mgf.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cn.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(l8c.u0(l8c.i6, h8cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(l8c.u0(l8c.B6, h8cVar));
        frameLayout.addView(editTextBoldCursor, mgf.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        n9c.X(textView3, l8c.s6, h8cVar);
        TextView m = j19.m(frameLayout, textView3, mgf.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, mgf.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        f81 g = xyb.g(24, h8cVar, context, true);
        this.p1 = g;
        g.setOnClickListener(new r46(this, kycVar, (byte) 17));
        j.addView(g, mgf.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j;
        dh0 dh0Var = new dh0(context, i, kl.b, h8cVar);
        dh0Var.a();
        anf.a(dh0Var);
        dh0Var.setOnClickListener(new q30((byte) 12));
        this.c.addView(dh0Var, mgf.d(-2, -2.0f, 49, 0.0f, (cn.m / cn.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new os6(this, (byte) 7));
        z0(0L);
    }

    @Override
    public final void show() {
        super.show();
        cn.h3(new x28(this, (byte) 6), 50L);
    }

    public final void z0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        kl klVar = kl.b;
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
            i2 = l8c.A6;
        } else {
            i2 = l8c.k7;
        }
        n9c.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.n1;
        yk0.h();
        textView.setText(yk0.f("USD", 2, (long) ((j / 1.0E9d) * pq7.v1(this.a).r4.k.i * 100.0d), false));
        int i7 = this.s1;
        int i8 = i7 & 2;
        TextView textView2 = this.o1;
        if (i8 != 0) {
            dg9.r(null, null, 2131749379, new Object[]{jl.j(this.l1, klVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            dg9.r(null, null, 2131749378, new Object[]{jl.j(this.k1, klVar).d()}, textView2);
        } else {
            if (!this.t1 && !this.w1) {
                i3 = 2131749385;
            } else {
                i3 = 2131749384;
            }
            textView2.setText(xo6.M0(i3, null));
        }
        TextView textView3 = this.o1;
        if (this.s1 == 0) {
            i4 = l8c.s6;
        } else {
            i4 = l8c.k7;
        }
        n9c.X(textView3, i4, this.K0);
        f81 f81Var = this.p1;
        if (this.t1) {
            i5 = 2131749515;
        } else {
            i5 = 2131749381;
        }
        f81Var.i(xo6.a0(null, null, i5, jl.j(j, klVar).b()), true, true);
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
        j19.t(animate, f, 180L);
    }
}
