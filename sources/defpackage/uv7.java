package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class uv7 extends my0 {
    public final long l1;
    public final long m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final c61 q1;
    public final TextView r1;
    public long s1;
    public int t1;
    public boolean u1;
    public long v1;
    public boolean w1;
    public boolean x1;

    public uv7(int i, wqb wqbVar, rfc rfcVar, Context context) {
        super(1, wqbVar, context, true);
        this.a = i;
        gs gsVar = ye7.t1(i).m4;
        this.l1 = Math.max(gsVar.q.f(), 10000000L);
        long f = gsVar.r.f();
        this.m1 = f;
        this.Q0 = true;
        this.E = true;
        int i2 = brb.a7;
        u0(i2);
        L(i2);
        this.b0 = i2;
        LinearLayout j = mk9.j(context, 1);
        TextView textView = new TextView(context);
        this.r1 = textView;
        textView.setText(nd6.M0(2131749445, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(8388627);
        asb.X(textView, brb.G6, wqbVar);
        j.addView(textView, dve.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout E0 = tv7.E0(context, wqbVar);
        j.addView(E0, dve.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(nd6.M0(2131749451, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hm.o());
        asb.X(textView2, brb.L6, wqbVar);
        E0.addView(textView2, dve.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, dve.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231962);
        frameLayout.addView(imageView, dve.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(hm.L(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(brb.v0(brb.o6, wqbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(brb.v0(brb.H6, wqbVar));
        frameLayout.addView(editTextBoldCursor, dve.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        asb.X(textView3, brb.y6, wqbVar);
        TextView l = um8.l(frameLayout, textView3, dve.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.p1 = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, dve.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        c61 i3 = yqb.i(24, wqbVar, context, true);
        this.q1 = i3;
        i3.setOnClickListener(new qx5(this, rfcVar, (byte) 13));
        j.addView(i3, dve.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = j;
        if0 if0Var = new if0(context, i, pk.b, wqbVar);
        if0Var.a();
        s1f.a(if0Var);
        if0Var.setOnClickListener(new x10((byte) 11));
        this.c.addView(if0Var, dve.d(-2, -2.0f, 49, 0.0f, (hm.m / hm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new ti6(this, (byte) 5));
        E0(0L);
    }

    public final void E0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        pk pkVar = pk.b;
        this.s1 = j;
        boolean z = false;
        this.t1 = 0;
        if (j > this.m1) {
            this.t1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 > 0 && j < this.l1) {
            i |= 1;
            this.t1 = i;
        }
        EditTextBoldCursor editTextBoldCursor = this.n1;
        if (i == 0) {
            i2 = brb.G6;
        } else {
            i2 = brb.q7;
        }
        asb.X(editTextBoldCursor, i2, this.J0);
        TextView textView = this.o1;
        dj0.h();
        textView.setText(dj0.f("USD", 2, (long) ((j / 1.0E9d) * ye7.t1(this.a).m4.k.i * 100.0d), false));
        int i7 = this.t1;
        int i8 = i7 & 2;
        TextView textView2 = this.p1;
        if (i8 != 0) {
            mk9.r(null, null, 2131749450, new Object[]{ok.j(this.m1, pkVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            mk9.r(null, null, 2131749449, new Object[]{ok.j(this.l1, pkVar).d()}, textView2);
        } else {
            if (!this.u1 && !this.x1) {
                i3 = 2131749456;
            } else {
                i3 = 2131749455;
            }
            textView2.setText(nd6.M0(i3, null));
        }
        TextView textView3 = this.p1;
        if (this.t1 == 0) {
            i4 = brb.y6;
        } else {
            i4 = brb.q7;
        }
        asb.X(textView3, i4, this.J0);
        c61 c61Var = this.q1;
        if (this.u1) {
            i5 = 2131749583;
        } else {
            i5 = 2131749452;
        }
        c61Var.i(nd6.a0(null, null, i5, ok.j(j, pkVar).b()), true, true);
        if (i6 > 0 && this.t1 == 0 && (!this.u1 || j != this.v1)) {
            z = true;
        }
        this.q1.setEnabled(z);
        this.q1.setClickable(z);
        ViewPropertyAnimator animate = this.q1.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        um8.s(animate, f, 180L);
    }

    @Override
    public final void show() {
        super.show();
        hm.d3(new c97(this, (byte) 17), 50L);
    }
}
