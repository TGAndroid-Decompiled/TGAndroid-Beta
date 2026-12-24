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
public final class ea8 extends i01 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique k1;
    public final long l1;
    public final tab m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final vj6 s1;
    public final TextView t1;
    public final f81 u1;
    public long v1;
    public int w1;
    public int x1;

    public ea8(int i, long j, tab tabVar, h8c h8cVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, h8cVar, context, true);
        this.w1 = 172800;
        this.a = i;
        this.k1 = tL_starGiftUnique;
        this.l1 = j;
        this.m1 = tabVar;
        this.n1 = z98.j(tL_starGiftUnique);
        HashMap hashMap = g98.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = l8c.U6;
        p0(i2);
        H(i2);
        this.d0 = i2;
        LinearLayout j3 = dg9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131749531, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(8388627);
        int i3 = l8c.A6;
        n9c.X(textView, i3, h8cVar);
        j3.addView(textView, mgf.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z0(context, this.K0);
        j3.addView(z0, mgf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(xo6.M0(2131749450, null));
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
        this.q1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cn.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = l8c.i6;
        editTextBoldCursor.setCursorColor(l8c.u0(i4, h8cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(l8c.u0(l8c.B6, h8cVar));
        frameLayout.addView(editTextBoldCursor, mgf.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = l8c.s6;
        n9c.X(textView3, i5, h8cVar);
        frameLayout.addView(textView3, mgf.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        vj6 vj6Var = new vj6(context, h8cVar);
        this.s1 = vj6Var;
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setLinkTextColor(l8c.u0(i4, h8cVar));
        j3.addView(vj6Var, mgf.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = z0(context, this.K0);
        z02.setOrientation(0);
        z02.setGravity(16);
        j3.addView(z02, mgf.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        rl4.u(16.0f, 2131749575, 1, textView4, null);
        n9c.X(textView4, i3, h8cVar);
        TextView l = dg9.l(z02, textView4, mgf.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = l;
        l.setTextSize(1, 16.0f);
        l.setGravity(16);
        l.setCompoundDrawablePadding(cn.M(4.0f));
        n9c.X(l, i4, h8cVar);
        z02.addView(l, mgf.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new ba8(this, (byte) 0));
        TextView textView5 = new TextView(context);
        rl4.u(14.0f, 2131749459, 1, textView5, null);
        n9c.X(textView5, i5, h8cVar);
        j3.addView(textView5, mgf.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        f81 g = xyb.g(24, h8cVar, context, true);
        this.u1 = g;
        g.setOnClickListener(new ba8(this, (byte) 1));
        j3.addView(g, mgf.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j3;
        dh0 dh0Var = new dh0(context, i, kl.b, h8cVar);
        dh0Var.a();
        anf.a(dh0Var);
        dh0Var.setOnClickListener(new q30((byte) 11));
        this.c.addView(dh0Var, mgf.d(-2, -2.0f, 49, 0.0f, (cn.m / cn.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new da8(this));
        B0(172800);
        A0(0L);
    }

    public static LinearLayout z0(Context context, h8c h8cVar) {
        LinearLayout j = dg9.j(context, 1);
        int M = cn.M(16.0f);
        int i = l8c.X5;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        j.setBackground(Z);
        n9c.j(j, Z, M2, null, h8cVar);
        return j;
    }

    public final void A0(long j) {
        int i;
        int i2;
        int i3;
        this.v1 = j;
        boolean z = false;
        this.x1 = 0;
        int i4 = (j > this.p1 ? 1 : (j == this.p1 ? 0 : -1));
        if (i4 > 0) {
            this.x1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0 && j < this.o1) {
            this.x1 = i | 1;
        }
        if (i5 > 0 && i4 <= 0 && c.F(this.a).C() < j) {
            this.x1 |= 4;
        }
        EditTextBoldCursor editTextBoldCursor = this.q1;
        if (this.x1 == 0) {
            i2 = l8c.A6;
        } else {
            i2 = l8c.k7;
        }
        n9c.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.r1;
        yk0.h();
        textView.setText(yk0.f("USD", 2, (long) ((j / 1.0E9d) * pq7.v1(this.a).r4.k.i * 100.0d), false));
        kl klVar = kl.b;
        String str = this.n1;
        vj6 vj6Var = this.s1;
        vj6Var.setOnClickListener(null);
        int i6 = this.x1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            vj6Var.setText(cn.W2(xo6.a0(null, null, 2131749453, jl.j(this.p1, klVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            vj6Var.setText(cn.W2(xo6.a0(null, null, 2131749451, jl.j(this.o1, klVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.I2(xo6.M0(2131749447, null), true, cn.M(2.6666667f), cn.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(l8c.u0(l8c.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            vj6Var.setText(spannableStringBuilder);
            vj6Var.setOnClickListener(new ba8(this, (byte) 2));
        } else {
            vj6Var.setText(cn.W2(xo6.a0(null, null, 2131749452, str)));
        }
        if (this.x1 == 0) {
            i3 = l8c.s6;
        } else {
            i3 = l8c.k7;
        }
        n9c.X(vj6Var, i3, this.K0);
        this.u1.i(xo6.a0(null, null, 2131749467, jl.j(j, klVar).b()), true, true);
        if (i5 > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        ViewPropertyAnimator animate = this.u1.animate();
        if (!z) {
            f = 0.6f;
        }
        j19.t(animate, f, 180L);
    }

    public final void B0(int i) {
        this.w1 = i;
        String G = xo6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        cn.h3(new ca8(this, (byte) 0), 50L);
    }
}
