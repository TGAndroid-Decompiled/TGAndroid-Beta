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
public final class rw7 extends nx0 {
    public static final int[] z1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique l1;
    public final long m1;
    public final dva n1;
    public final String o1;
    public final long p1;
    public final long q1;
    public final EditTextBoldCursor r1;
    public final TextView s1;
    public final v86 t1;
    public final TextView u1;
    public final d51 v1;
    public long w1;
    public int x1;
    public int y1;

    public rw7(int i, long j, dva dvaVar, trb trbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, trbVar, context, true);
        this.x1 = 172800;
        this.a = i;
        this.l1 = tL_starGiftUnique;
        this.m1 = j;
        this.n1 = dvaVar;
        this.o1 = lw7.i(tL_starGiftUnique);
        HashMap hashMap = yv7.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.p1 = j2 <= 0 ? 1000000000L : j2;
        this.q1 = 1000000000000000L;
        this.Q0 = true;
        this.E = true;
        int i2 = xrb.a7;
        u0(i2);
        L(i2);
        this.b0 = i2;
        LinearLayout i3 = jl9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(8388627);
        int i4 = xrb.G6;
        vsb.X(textView, i4, trbVar);
        i3.addView(textView, rwe.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout E0 = E0(context, this.J0);
        i3.addView(E0, rwe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(xd6.M0(2131749545, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hl.o());
        vsb.X(textView2, xrb.L6, trbVar);
        E0.addView(textView2, rwe.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, rwe.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231964);
        frameLayout.addView(imageView, rwe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(hl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i5 = xrb.o6;
        editTextBoldCursor.setCursorColor(xrb.v0(i5, trbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(xrb.v0(xrb.H6, trbVar));
        frameLayout.addView(editTextBoldCursor, rwe.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.s1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i6 = xrb.y6;
        vsb.X(textView3, i6, trbVar);
        frameLayout.addView(textView3, rwe.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        v86 v86Var = new v86(context, trbVar);
        this.t1 = v86Var;
        v86Var.setTextSize(1, 14.0f);
        v86Var.setLinkTextColor(xrb.v0(i5, trbVar));
        i3.addView(v86Var, rwe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout E02 = E0(context, this.J0);
        E02.setOrientation(0);
        E02.setGravity(16);
        i3.addView(E02, rwe.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        se4.v(16.0f, 2131749667, 1, textView4, null);
        vsb.X(textView4, i4, trbVar);
        TextView m = tn8.m(E02, textView4, rwe.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.u1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(hl.M(4.0f));
        vsb.X(m, i5, trbVar);
        E02.addView(m, rwe.t(-2, -1, 16, 0, 0, 14, 0));
        E02.setOnClickListener(new nw7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        se4.v(14.0f, 2131749554, 1, textView5, null);
        vsb.X(textView5, i6, trbVar);
        i3.addView(textView5, rwe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d51 i7 = irb.i(24, trbVar, context, true);
        this.v1 = i7;
        i7.setOnClickListener(new nw7(this, (byte) 1));
        i3.addView(i7, rwe.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = i3;
        ie0 ie0Var = new ie0(context, i, pj.b, trbVar);
        ie0Var.a();
        c3f.a(ie0Var);
        ie0Var.setOnClickListener(new x00((byte) 10));
        this.c.addView(ie0Var, rwe.d(-2, -2.0f, 49, 0.0f, (hl.m / hl.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new qw7(this));
        G0(172800);
        F0(0L);
    }

    public static LinearLayout E0(Context context, trb trbVar) {
        LinearLayout i = jl9.i(context, 1);
        int M = hl.M(16.0f);
        int i2 = xrb.d6;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i2, trbVar));
        rsb M2 = vsb.M(i2);
        i.setBackground(b0);
        vsb.j(i, b0, M2, null, trbVar);
        return i;
    }

    public final void F0(long j) {
        int i;
        int i2;
        int i3;
        this.w1 = j;
        boolean z = false;
        this.y1 = 0;
        int i4 = (j > this.q1 ? 1 : (j == this.q1 ? 0 : -1));
        if (i4 > 0) {
            this.y1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0 && j < this.p1) {
            this.y1 = i | 1;
        }
        if (i5 > 0 && i4 <= 0 && c.D(this.a).A() < j) {
            this.y1 |= 4;
        }
        EditTextBoldCursor editTextBoldCursor = this.r1;
        if (this.y1 == 0) {
            i2 = xrb.G6;
        } else {
            i2 = xrb.q7;
        }
        vsb.X(editTextBoldCursor, i2, this.J0);
        TextView textView = this.s1;
        di0.h();
        textView.setText(di0.f("USD", 2, (long) ((j / 1.0E9d) * ef7.s1(this.a).l4.k.i * 100.0d), false));
        pj pjVar = pj.b;
        String str = this.o1;
        v86 v86Var = this.t1;
        v86Var.setOnClickListener(null);
        int i6 = this.y1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            v86Var.setText(hl.T2(xd6.a0(null, null, 2131749548, oj.j(this.q1, pjVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            v86Var.setText(hl.T2(xd6.a0(null, null, 2131749546, oj.j(this.p1, pjVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hl.F2(xd6.M0(2131749542, null), true, hl.M(2.6666667f), hl.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(xrb.v0(xrb.o6, this.J0)), indexOf, spannableStringBuilder.length(), 33);
            }
            v86Var.setText(spannableStringBuilder);
            v86Var.setOnClickListener(new nw7(this, (byte) 2));
        } else {
            v86Var.setText(hl.T2(xd6.a0(null, null, 2131749547, str)));
        }
        if (this.y1 == 0) {
            i3 = xrb.y6;
        } else {
            i3 = xrb.q7;
        }
        vsb.X(v86Var, i3, this.J0);
        this.v1.i(xd6.a0(null, null, 2131749562, oj.j(j, pjVar).b()), true, true);
        if (i5 > 0 && this.y1 == 0) {
            z = true;
        }
        this.v1.setEnabled(z);
        this.v1.setClickable(z);
        ViewPropertyAnimator animate = this.v1.animate();
        if (!z) {
            f = 0.6f;
        }
        tn8.s(animate, f, 180L);
    }

    public final void G0(int i) {
        this.x1 = i;
        String G = xd6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.u1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.o6, this.J0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        hl.e3(new ow7(this, (byte) 0), 50L);
    }
}
