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
public final class ly7 extends ky0 {
    public static final int[] v1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique h1;
    public final long i1;
    public final axa j1;
    public final String k1;
    public final long l1;
    public final long m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final ma6 p1;
    public final TextView q1;
    public final a61 r1;
    public long s1;
    public int t1;
    public int u1;

    public ly7(int i, long j, axa axaVar, rtb rtbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, rtbVar, context, true);
        this.t1 = 172800;
        this.a = i;
        this.h1 = tL_starGiftUnique;
        this.i1 = j;
        this.j1 = axaVar;
        this.k1 = fy7.i(tL_starGiftUnique);
        HashMap hashMap = sx7.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.l1 = j2 <= 0 ? 1000000000L : j2;
        this.m1 = 1000000000000000L;
        this.O0 = true;
        this.y = true;
        int i2 = wtb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout j3 = cn9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(8388627);
        int i3 = wtb.G6;
        uub.X(textView, i3, rtbVar);
        j3.addView(textView, sye.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = y0(context, this.H0);
        j3.addView(y0, sye.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(of6.M0(2131749545, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ol.o());
        uub.X(textView2, wtb.L6, rtbVar);
        y0.addView(textView2, sye.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, sye.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231964);
        frameLayout.addView(imageView, sye.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ol.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = wtb.o6;
        editTextBoldCursor.setCursorColor(wtb.v0(i4, rtbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(wtb.v0(wtb.H6, rtbVar));
        frameLayout.addView(editTextBoldCursor, sye.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = wtb.y6;
        uub.X(textView3, i5, rtbVar);
        frameLayout.addView(textView3, sye.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        ma6 ma6Var = new ma6(context, rtbVar);
        this.p1 = ma6Var;
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setLinkTextColor(wtb.v0(i4, rtbVar));
        j3.addView(ma6Var, sye.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = y0(context, this.H0);
        y02.setOrientation(0);
        y02.setGravity(16);
        j3.addView(y02, sye.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        ig4.u(16.0f, 2131749667, 1, textView4, null);
        uub.X(textView4, i3, rtbVar);
        TextView m = np8.m(y02, textView4, sye.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.q1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(ol.M(4.0f));
        uub.X(m, i4, rtbVar);
        y02.addView(m, sye.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new hy7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        ig4.u(14.0f, 2131749554, 1, textView5, null);
        uub.X(textView5, i5, rtbVar);
        j3.addView(textView5, sye.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        a61 i6 = ttb.i(24, rtbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new hy7(this, (byte) 1));
        j3.addView(i6, sye.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j3;
        ff0 ff0Var = new ff0(context, i, wj.b, rtbVar);
        ff0Var.a();
        d5f.a(ff0Var);
        ff0Var.setOnClickListener(new v10((byte) 10));
        this.c.addView(ff0Var, sye.d(-2, -2.0f, 49, 0.0f, (ol.m / ol.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new ky7(this));
        A0(172800);
        z0(0L);
    }

    public static LinearLayout y0(Context context, rtb rtbVar) {
        LinearLayout j = cn9.j(context, 1);
        int M = ol.M(16.0f);
        int i = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i, rtbVar));
        qub M2 = uub.M(i);
        j.setBackground(b0);
        uub.j(j, b0, M2, null, rtbVar);
        return j;
    }

    public final void A0(int i) {
        this.t1 = i;
        String G = of6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.q1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.o6, this.H0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        ol.e3(new iy7(this, (byte) 0), 50L);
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
            i2 = wtb.G6;
        } else {
            i2 = wtb.q7;
        }
        uub.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.o1;
        aj0.h();
        textView.setText(aj0.f("USD", 2, (long) ((j / 1.0E9d) * yg7.s1(this.a).l4.k.i * 100.0d), false));
        wj wjVar = wj.b;
        String str = this.k1;
        ma6 ma6Var = this.p1;
        ma6Var.setOnClickListener(null);
        int i6 = this.u1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            ma6Var.setText(ol.T2(of6.a0(null, null, 2131749548, vj.j(this.m1, wjVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            ma6Var.setText(ol.T2(of6.a0(null, null, 2131749546, vj.j(this.l1, wjVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ol.F2(of6.M0(2131749542, null), true, ol.M(2.6666667f), ol.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(wtb.v0(wtb.o6, this.H0)), indexOf, spannableStringBuilder.length(), 33);
            }
            ma6Var.setText(spannableStringBuilder);
            ma6Var.setOnClickListener(new hy7(this, (byte) 2));
        } else {
            ma6Var.setText(ol.T2(of6.a0(null, null, 2131749547, str)));
        }
        if (this.u1 == 0) {
            i3 = wtb.y6;
        } else {
            i3 = wtb.q7;
        }
        uub.X(ma6Var, i3, this.H0);
        this.r1.i(of6.a0(null, null, 2131749562, vj.j(j, wjVar).b()), true, true);
        if (i5 > 0 && this.u1 == 0) {
            z = true;
        }
        this.r1.setEnabled(z);
        this.r1.setClickable(z);
        ViewPropertyAnimator animate = this.r1.animate();
        if (!z) {
            f = 0.6f;
        }
        np8.s(animate, f, 180L);
    }
}
