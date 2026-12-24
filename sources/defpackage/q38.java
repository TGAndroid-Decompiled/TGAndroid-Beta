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
public final class q38 extends ry0 {
    public static final int[] v1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique h1;
    public final long i1;
    public final y2b j1;
    public final String k1;
    public final long l1;
    public final long m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final ud6 p1;
    public final TextView q1;
    public final l61 r1;
    public long s1;
    public int t1;
    public int u1;

    public q38(int i, long j, y2b y2bVar, k0c k0cVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, k0cVar, context, true);
        this.t1 = 172800;
        this.a = i;
        this.h1 = tL_starGiftUnique;
        this.i1 = j;
        this.j1 = y2bVar;
        this.k1 = l38.j(tL_starGiftUnique);
        HashMap hashMap = t28.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.l1 = j2 <= 0 ? 1000000000L : j2;
        this.m1 = 1000000000000000L;
        this.O0 = true;
        this.y = true;
        int i2 = p0c.U6;
        q0(i2);
        H(i2);
        this.a0 = i2;
        LinearLayout i3 = nu9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131749564, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        int i4 = p0c.A6;
        r1c.X(textView, i4, k0cVar);
        i3.addView(textView, o6f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z0(context, this.H0);
        i3.addView(z0, o6f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(wi6.M0(2131749483, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        r1c.X(textView2, p0c.F6, k0cVar);
        z0.addView(textView2, o6f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, o6f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231970);
        frameLayout.addView(imageView, o6f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i5 = p0c.i6;
        editTextBoldCursor.setCursorColor(p0c.u0(i5, k0cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(p0c.u0(p0c.B6, k0cVar));
        frameLayout.addView(editTextBoldCursor, o6f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i6 = p0c.s6;
        r1c.X(textView3, i6, k0cVar);
        frameLayout.addView(textView3, o6f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        ud6 ud6Var = new ud6(context, k0cVar);
        this.p1 = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setLinkTextColor(p0c.u0(i5, k0cVar));
        i3.addView(ud6Var, o6f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = z0(context, this.H0);
        z02.setOrientation(0);
        z02.setGravity(16);
        i3.addView(z02, o6f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        ho4.u(16.0f, 2131749608, 1, textView4, null);
        r1c.X(textView4, i4, k0cVar);
        TextView j3 = nu9.j(z02, textView4, o6f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.q1 = j3;
        j3.setTextSize(1, 16.0f);
        j3.setGravity(16);
        j3.setCompoundDrawablePadding(bm.M(4.0f));
        r1c.X(j3, i5, k0cVar);
        z02.addView(j3, o6f.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new n38(this, (byte) 0));
        TextView textView5 = new TextView(context);
        ho4.u(14.0f, 2131749492, 1, textView5, null);
        r1c.X(textView5, i6, k0cVar);
        i3.addView(textView5, o6f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i7 = m0c.i(24, k0cVar, context, true);
        this.r1 = i7;
        i7.setOnClickListener(new n38(this, (byte) 1));
        i3.addView(i7, o6f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        rf0 rf0Var = new rf0(context, i, jk.b, k0cVar);
        rf0Var.a();
        cdf.a(rf0Var);
        rf0Var.setOnClickListener(new f20((byte) 11));
        this.c.addView(rf0Var, o6f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new p38(this));
        B0(172800);
        A0(0L);
    }

    public static LinearLayout z0(Context context, k0c k0cVar) {
        LinearLayout i = nu9.i(context, 1);
        int M = bm.M(16.0f);
        int i2 = p0c.X5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        i.setBackground(Z);
        r1c.j(i, Z, M2, null, k0cVar);
        return i;
    }

    public final void A0(long j) {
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
        if (i5 > 0 && i4 <= 0 && c.F(this.a).C() < j) {
            this.u1 |= 4;
        }
        EditTextBoldCursor editTextBoldCursor = this.n1;
        if (this.u1 == 0) {
            i2 = p0c.A6;
        } else {
            i2 = p0c.k7;
        }
        r1c.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.o1;
        mj0.h();
        textView.setText(mj0.f("USD", 2, (long) ((j / 1.0E9d) * pk7.u1(this.a).n4.k.i * 100.0d), false));
        jk jkVar = jk.b;
        String str = this.k1;
        ud6 ud6Var = this.p1;
        ud6Var.setOnClickListener(null);
        int i6 = this.u1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            ud6Var.setText(bm.W2(wi6.a0(null, null, 2131749486, ik.j(this.m1, jkVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            ud6Var.setText(bm.W2(wi6.a0(null, null, 2131749484, ik.j(this.l1, jkVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.I2(wi6.M0(2131749480, null), true, bm.M(2.6666667f), bm.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(p0c.u0(p0c.i6, this.H0)), indexOf, spannableStringBuilder.length(), 33);
            }
            ud6Var.setText(spannableStringBuilder);
            ud6Var.setOnClickListener(new n38(this, (byte) 2));
        } else {
            ud6Var.setText(bm.W2(wi6.a0(null, null, 2131749485, str)));
        }
        if (this.u1 == 0) {
            i3 = p0c.s6;
        } else {
            i3 = p0c.k7;
        }
        r1c.X(ud6Var, i3, this.H0);
        this.r1.i(wi6.a0(null, null, 2131749500, ik.j(j, jkVar).b()), true, true);
        if (i5 > 0 && this.u1 == 0) {
            z = true;
        }
        this.r1.setEnabled(z);
        this.r1.setClickable(z);
        ViewPropertyAnimator animate = this.r1.animate();
        if (!z) {
            f = 0.6f;
        }
        vu8.t(animate, f, 180L);
    }

    public final void B0(int i) {
        this.t1 = i;
        String G = wi6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.q1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.i6, this.H0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        bm.h3(new o38(this, (byte) 0), 50L);
    }
}
