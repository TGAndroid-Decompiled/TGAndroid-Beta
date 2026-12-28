package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j28 extends dz0 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final v61 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public j28(int i, wie wieVar, d8f d8fVar, Context context) {
        super(1, wieVar, context, true);
        this.a = i;
        ss ssVar = gj7.w1(i).r4;
        this.k1 = Math.max(ssVar.q.f(), 10000000L);
        long f = ssVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = aje.U6;
        q0(i2);
        F(i2);
        this.d0 = i2;
        LinearLayout j = g59.j(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(ki6.M0(2131749377, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(8388627);
        cke.X(textView, aje.A6, wieVar);
        j.addView(textView, nqh.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = i28.z0(context, wieVar);
        j.addView(z0, nqh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(ki6.M0(2131749383, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(nm.o());
        cke.X(textView2, aje.F6, wieVar);
        z0.addView(textView2, nqh.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, nqh.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231971);
        frameLayout.addView(imageView, nqh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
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
        editTextBoldCursor.setCursorColor(aje.u0(aje.i6, wieVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(aje.u0(aje.B6, wieVar));
        frameLayout.addView(editTextBoldCursor, nqh.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        cke.X(textView3, aje.s6, wieVar);
        TextView m = vs8.m(frameLayout, textView3, nqh.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, nqh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        v61 h = emb.h(24, wieVar, context, true);
        this.p1 = h;
        h.setOnClickListener(new vy5(this, d8fVar, (byte) 17));
        j.addView(h, nqh.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j;
        hg0 hg0Var = new hg0(context, i, vk.b, wieVar);
        hg0Var.a();
        cxh.a(hg0Var);
        hg0Var.setOnClickListener(new z20((byte) 11));
        this.c.addView(hg0Var, nqh.d(-2, -2.0f, 49, 0.0f, (nm.m / nm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new h25(this, (byte) 12));
        z0(0L);
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new su7(this, (byte) 8), 50L);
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
            i2 = aje.A6;
        } else {
            i2 = aje.k7;
        }
        cke.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.n1;
        ck0.h();
        textView.setText(ck0.f("USD", 2, (long) ((j / 1.0E9d) * gj7.w1(this.a).r4.k.i * 100.0d), false));
        int i7 = this.s1;
        int i8 = i7 & 2;
        TextView textView2 = this.o1;
        if (i8 != 0) {
            g59.q(null, null, 2131749382, new Object[]{uk.j(this.l1, vkVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            g59.q(null, null, 2131749381, new Object[]{uk.j(this.k1, vkVar).d()}, textView2);
        } else {
            if (!this.t1 && !this.w1) {
                i3 = 2131749388;
            } else {
                i3 = 2131749387;
            }
            textView2.setText(ki6.M0(i3, null));
        }
        TextView textView3 = this.o1;
        if (this.s1 == 0) {
            i4 = aje.s6;
        } else {
            i4 = aje.k7;
        }
        cke.X(textView3, i4, this.K0);
        v61 v61Var = this.p1;
        if (this.t1) {
            i5 = 2131749518;
        } else {
            i5 = 2131749384;
        }
        v61Var.i(ki6.a0(null, null, i5, uk.j(j, vkVar).b()), true, true);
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
        vs8.t(animate, f, 180L);
    }
}
