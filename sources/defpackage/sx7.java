package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class sx7 extends yx0 {
    public static final int[] v1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique h1;
    public final long i1;
    public final ewa j1;
    public final String k1;
    public final long l1;
    public final long m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final t96 p1;
    public final TextView q1;
    public final o51 r1;
    public long s1;
    public int t1;
    public int u1;

    public sx7(int i, long j, ewa ewaVar, vsb vsbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, vsbVar, context, true);
        this.t1 = 172800;
        this.a = i;
        this.h1 = tL_starGiftUnique;
        this.i1 = j;
        this.j1 = ewaVar;
        this.k1 = mx7.i(tL_starGiftUnique);
        HashMap hashMap = zw7.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.l1 = j2 <= 0 ? 1000000000L : j2;
        this.m1 = 1000000000000000L;
        this.O0 = true;
        this.y = true;
        int i2 = zsb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout i3 = jm9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(8388627);
        int i4 = zsb.G6;
        xtb.X(textView, i4, vsbVar);
        i3.addView(textView, rxe.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = y0(context, this.H0);
        i3.addView(y0, rxe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(ue6.M0(2131749545, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(gl.o());
        xtb.X(textView2, zsb.L6, vsbVar);
        y0.addView(textView2, rxe.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, rxe.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231964);
        frameLayout.addView(imageView, rxe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i5 = zsb.o6;
        editTextBoldCursor.setCursorColor(zsb.v0(i5, vsbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(zsb.v0(zsb.H6, vsbVar));
        frameLayout.addView(editTextBoldCursor, rxe.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i6 = zsb.y6;
        xtb.X(textView3, i6, vsbVar);
        frameLayout.addView(textView3, rxe.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        t96 t96Var = new t96(context, vsbVar);
        this.p1 = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setLinkTextColor(zsb.v0(i5, vsbVar));
        i3.addView(t96Var, rxe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = y0(context, this.H0);
        y02.setOrientation(0);
        y02.setGravity(16);
        i3.addView(y02, rxe.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        nf4.v(16.0f, 2131749667, 1, textView4, null);
        xtb.X(textView4, i4, vsbVar);
        TextView m = vo8.m(y02, textView4, rxe.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.q1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(gl.M(4.0f));
        xtb.X(m, i5, vsbVar);
        y02.addView(m, rxe.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new ox7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        nf4.v(14.0f, 2131749554, 1, textView5, null);
        xtb.X(textView5, i6, vsbVar);
        i3.addView(textView5, rxe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        o51 i7 = ksb.i(24, vsbVar, context, true);
        this.r1 = i7;
        i7.setOnClickListener(new ox7(this, (byte) 1));
        i3.addView(i7, rxe.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        se0 se0Var = new se0(context, i, oj.b, vsbVar);
        se0Var.a();
        c4f.a(se0Var);
        se0Var.setOnClickListener(new i10((byte) 10));
        this.c.addView(se0Var, rxe.d(-2, -2.0f, 49, 0.0f, (gl.m / gl.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new rx7(this));
        A0(172800);
        z0(0L);
    }

    public static LinearLayout y0(Context context, vsb vsbVar) {
        LinearLayout i = jm9.i(context, 1);
        int M = gl.M(16.0f);
        int i2 = zsb.d6;
        ShapeDrawable b0 = zsb.b0(M, zsb.v0(i2, vsbVar));
        ttb M2 = xtb.M(i2);
        i.setBackground(b0);
        xtb.j(i, b0, M2, null, vsbVar);
        return i;
    }

    public final void A0(int i) {
        this.t1 = i;
        String G = ue6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.q1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(zsb.v0(zsb.o6, this.H0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new px7(this, (byte) 0), 50L);
    }

    public final void z0(long j) {
        int i;
        int i2;
        int i3;
        this.s1 = j;
        boolean z = false;
        this.u1 = 0;
        int i4 = (j > this.m1 ? 1 : (j == this.m1 ? 0 : -1));
        if (i4 > 0) {
            this.u1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0 && j < this.l1) {
            this.u1 = i | 1;
        }
        if (i5 > 0 && i4 <= 0 && c.D(this.a).A() < j) {
            this.u1 |= 4;
        }
        EditTextBoldCursor editTextBoldCursor = this.n1;
        if (this.u1 == 0) {
            i2 = zsb.G6;
        } else {
            i2 = zsb.q7;
        }
        xtb.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.o1;
        ni0.h();
        textView.setText(ni0.f("USD", 2, (long) ((j / 1.0E9d) * fg7.s1(this.a).l4.k.i * 100.0d), false));
        oj ojVar = oj.b;
        String str = this.k1;
        t96 t96Var = this.p1;
        t96Var.setOnClickListener(null);
        int i6 = this.u1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            t96Var.setText(gl.T2(ue6.a0(null, null, 2131749548, nj.j(this.m1, ojVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            t96Var.setText(gl.T2(ue6.a0(null, null, 2131749546, nj.j(this.l1, ojVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.F2(ue6.M0(2131749542, null), true, gl.M(2.6666667f), gl.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(zsb.v0(zsb.o6, this.H0)), indexOf, spannableStringBuilder.length(), 33);
            }
            t96Var.setText(spannableStringBuilder);
            t96Var.setOnClickListener(new ox7(this, (byte) 2));
        } else {
            t96Var.setText(gl.T2(ue6.a0(null, null, 2131749547, str)));
        }
        if (this.u1 == 0) {
            i3 = zsb.y6;
        } else {
            i3 = zsb.q7;
        }
        xtb.X(t96Var, i3, this.H0);
        this.r1.i(ue6.a0(null, null, 2131749562, nj.j(j, ojVar).b()), true, true);
        if (i5 > 0 && this.u1 == 0) {
            z = true;
        }
        this.r1.setEnabled(z);
        this.r1.setClickable(z);
        ViewPropertyAnimator animate = this.r1.animate();
        if (!z) {
            f = 0.6f;
        }
        vo8.s(animate, f, 180L);
    }
}
