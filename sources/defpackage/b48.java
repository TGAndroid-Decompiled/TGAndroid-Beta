package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b48 extends dz0 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final w61 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public b48(int i, ule uleVar, ubf ubfVar, Context context) {
        super(1, uleVar, context, true);
        this.a = i;
        ss ssVar = mk7.w1(i).r4;
        this.k1 = Math.max(ssVar.q.f(), 10000000L);
        long f = ssVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = yle.U6;
        q0(i2);
        F(i2);
        this.d0 = i2;
        LinearLayout j = y69.j(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(fj6.M0(2131749377, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(8388627);
        ane.X(textView, yle.A6, uleVar);
        j.addView(textView, euh.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = a48.z0(context, uleVar);
        j.addView(z0, euh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(fj6.M0(2131749383, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(nm.o());
        ane.X(textView2, yle.F6, uleVar);
        z0.addView(textView2, euh.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, euh.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231971);
        frameLayout.addView(imageView, euh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(nm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(yle.u0(yle.i6, uleVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(yle.u0(yle.B6, uleVar));
        frameLayout.addView(editTextBoldCursor, euh.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        ane.X(textView3, yle.s6, uleVar);
        TextView m = nu8.m(frameLayout, textView3, euh.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, euh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        w61 h = mob.h(24, uleVar, context, true);
        this.p1 = h;
        h.setOnClickListener(new wy5(this, ubfVar, (byte) 17));
        j.addView(h, euh.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j;
        hg0 hg0Var = new hg0(context, i, vk.b, uleVar);
        hg0Var.a();
        u0i.a(hg0Var);
        hg0Var.setOnClickListener(new z20((byte) 12));
        this.c.addView(hg0Var, euh.d(-2, -2.0f, 49, 0.0f, (nm.m / nm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new i25(this, (byte) 12));
        z0(0L);
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new kv7(this, (byte) 10), 50L);
    }

    public final void z0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        vk vkVar = vk.b;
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
            i2 = yle.A6;
        } else {
            i2 = yle.k7;
        }
        ane.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.n1;
        ck0.h();
        textView.setText(ck0.f("USD", 2, (long) ((j / 1.0E9d) * mk7.w1(this.a).r4.k.i * 100.0d), false));
        int i7 = this.s1;
        int i8 = i7 & 2;
        TextView textView2 = this.o1;
        if (i8 != 0) {
            y69.q(null, null, 2131749382, new Object[]{uk.j(this.l1, vkVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            y69.q(null, null, 2131749381, new Object[]{uk.j(this.k1, vkVar).d()}, textView2);
        } else {
            if (!this.t1 && !this.w1) {
                i3 = 2131749388;
            } else {
                i3 = 2131749387;
            }
            textView2.setText(fj6.M0(i3, null));
        }
        TextView textView3 = this.o1;
        if (this.s1 == 0) {
            i4 = yle.s6;
        } else {
            i4 = yle.k7;
        }
        ane.X(textView3, i4, this.K0);
        w61 w61Var = this.p1;
        if (this.t1) {
            i5 = 2131749518;
        } else {
            i5 = 2131749384;
        }
        w61Var.i(fj6.a0(null, null, i5, uk.j(j, vkVar).b()), true, true);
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
        nu8.t(animate, f, 180L);
    }
}
