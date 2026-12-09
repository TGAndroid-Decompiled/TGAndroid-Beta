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
public final class g18 extends vy0 {
    public static final int[] v1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique h1;
    public final long i1;
    public final tza j1;
    public final String k1;
    public final long l1;
    public final long m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final ic6 p1;
    public final TextView q1;
    public final l61 r1;
    public long s1;
    public int t1;
    public int u1;

    public g18(int i, long j, tza tzaVar, iwb iwbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, iwbVar, context, true);
        this.t1 = 172800;
        this.a = i;
        this.h1 = tL_starGiftUnique;
        this.i1 = j;
        this.j1 = tzaVar;
        this.k1 = b18.j(tL_starGiftUnique);
        HashMap hashMap = o08.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.l1 = j2 <= 0 ? 1000000000L : j2;
        this.m1 = 1000000000000000L;
        this.O0 = true;
        this.y = true;
        int i2 = nwb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout j3 = op9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131749615, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        int i3 = nwb.G6;
        lxb.X(textView, i3, iwbVar);
        j3.addView(textView, k1f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = y0(context, this.H0);
        j3.addView(y0, k1f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(kh6.M0(2131749537, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        lxb.X(textView2, nwb.L6, iwbVar);
        y0.addView(textView2, k1f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, k1f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231966);
        frameLayout.addView(imageView, k1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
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
        int i4 = nwb.o6;
        editTextBoldCursor.setCursorColor(nwb.w0(i4, iwbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(nwb.w0(nwb.H6, iwbVar));
        frameLayout.addView(editTextBoldCursor, k1f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = nwb.y6;
        lxb.X(textView3, i5, iwbVar);
        frameLayout.addView(textView3, k1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        ic6 ic6Var = new ic6(context, iwbVar);
        this.p1 = ic6Var;
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setLinkTextColor(nwb.w0(i4, iwbVar));
        j3.addView(ic6Var, k1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = y0(context, this.H0);
        y02.setOrientation(0);
        y02.setGravity(16);
        j3.addView(y02, k1f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        bh4.u(16.0f, 2131749659, 1, textView4, null);
        lxb.X(textView4, i3, iwbVar);
        TextView m = js8.m(y02, textView4, k1f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.q1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(bm.M(4.0f));
        lxb.X(m, i4, iwbVar);
        y02.addView(m, k1f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new d18(this, (byte) 0));
        TextView textView5 = new TextView(context);
        bh4.u(14.0f, 2131749546, 1, textView5, null);
        lxb.X(textView5, i5, iwbVar);
        j3.addView(textView5, k1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i6 = kwb.i(24, iwbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new d18(this, (byte) 1));
        j3.addView(i6, k1f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j3;
        qf0 qf0Var = new qf0(context, i, jk.b, iwbVar);
        qf0Var.a();
        w7f.a(qf0Var);
        qf0Var.setOnClickListener(new g20((byte) 10));
        this.c.addView(qf0Var, k1f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new f18(this));
        A0(172800);
        z0(0L);
    }

    public static LinearLayout y0(Context context, iwb iwbVar) {
        LinearLayout j = op9.j(context, 1);
        int M = bm.M(16.0f);
        int i = nwb.d6;
        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        j.setBackground(b0);
        lxb.j(j, b0, M2, null, iwbVar);
        return j;
    }

    public final void A0(int i) {
        this.t1 = i;
        String G = kh6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.q1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.o6, this.H0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new e18(this, (byte) 0), 50L);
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
            i2 = nwb.G6;
        } else {
            i2 = nwb.q7;
        }
        lxb.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.o1;
        lj0.h();
        textView.setText(lj0.f("USD", 2, (long) ((j / 1.0E9d) * xi7.s1(this.a).n4.k.i * 100.0d), false));
        jk jkVar = jk.b;
        String str = this.k1;
        ic6 ic6Var = this.p1;
        ic6Var.setOnClickListener(null);
        int i6 = this.u1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            ic6Var.setText(bm.V2(kh6.a0(null, null, 2131749540, ik.j(this.m1, jkVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            ic6Var.setText(bm.V2(kh6.a0(null, null, 2131749538, ik.j(this.l1, jkVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.H2(kh6.M0(2131749534, null), true, bm.M(2.6666667f), bm.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(nwb.w0(nwb.o6, this.H0)), indexOf, spannableStringBuilder.length(), 33);
            }
            ic6Var.setText(spannableStringBuilder);
            ic6Var.setOnClickListener(new d18(this, (byte) 2));
        } else {
            ic6Var.setText(bm.V2(kh6.a0(null, null, 2131749539, str)));
        }
        if (this.u1 == 0) {
            i3 = nwb.y6;
        } else {
            i3 = nwb.q7;
        }
        lxb.X(ic6Var, i3, this.H0);
        this.r1.i(kh6.a0(null, null, 2131749554, ik.j(j, jkVar).b()), true, true);
        if (i5 > 0 && this.u1 == 0) {
            z = true;
        }
        this.r1.setEnabled(z);
        this.r1.setClickable(z);
        ViewPropertyAnimator animate = this.r1.animate();
        if (!z) {
            f = 0.6f;
        }
        js8.s(animate, f, 180L);
    }
}
