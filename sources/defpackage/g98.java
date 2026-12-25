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
public final class g98 extends h01 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique k1;
    public final long l1;
    public final u9b m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final tj6 s1;
    public final TextView t1;
    public final d81 u1;
    public long v1;
    public int w1;
    public int x1;

    public g98(int i, long j, u9b u9bVar, z6c z6cVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, z6cVar, context, true);
        this.w1 = 172800;
        this.a = i;
        this.k1 = tL_starGiftUnique;
        this.l1 = j;
        this.m1 = u9bVar;
        this.n1 = b98.j(tL_starGiftUnique);
        HashMap hashMap = j88.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = d7c.U6;
        p0(i2);
        H(i2);
        this.d0 = i2;
        LinearLayout j3 = hd9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131749534, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(8388627);
        int i3 = d7c.A6;
        f8c.X(textView, i3, z6cVar);
        j3.addView(textView, eff.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z0(context, this.K0);
        j3.addView(z0, eff.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(uo6.M0(2131749453, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cn.o());
        f8c.X(textView2, d7c.F6, z6cVar);
        z0.addView(textView2, eff.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, eff.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231971);
        frameLayout.addView(imageView, eff.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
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
        int i4 = d7c.i6;
        editTextBoldCursor.setCursorColor(d7c.u0(i4, z6cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(d7c.u0(d7c.B6, z6cVar));
        frameLayout.addView(editTextBoldCursor, eff.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = d7c.s6;
        f8c.X(textView3, i5, z6cVar);
        frameLayout.addView(textView3, eff.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        tj6 tj6Var = new tj6(context, z6cVar);
        this.s1 = tj6Var;
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setLinkTextColor(d7c.u0(i4, z6cVar));
        j3.addView(tj6Var, eff.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = z0(context, this.K0);
        z02.setOrientation(0);
        z02.setGravity(16);
        j3.addView(z02, eff.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        pl4.u(16.0f, 2131749578, 1, textView4, null);
        f8c.X(textView4, i3, z6cVar);
        TextView l = hd9.l(z02, textView4, eff.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = l;
        l.setTextSize(1, 16.0f);
        l.setGravity(16);
        l.setCompoundDrawablePadding(cn.M(4.0f));
        f8c.X(l, i4, z6cVar);
        z02.addView(l, eff.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new d98(this, (byte) 0));
        TextView textView5 = new TextView(context);
        pl4.u(14.0f, 2131749462, 1, textView5, null);
        f8c.X(textView5, i5, z6cVar);
        j3.addView(textView5, eff.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d81 g = bxb.g(24, z6cVar, context, true);
        this.u1 = g;
        g.setOnClickListener(new d98(this, (byte) 1));
        j3.addView(g, eff.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j3;
        dh0 dh0Var = new dh0(context, i, kl.b, z6cVar);
        dh0Var.a();
        slf.a(dh0Var);
        dh0Var.setOnClickListener(new q30((byte) 10));
        this.c.addView(dh0Var, eff.d(-2, -2.0f, 49, 0.0f, (cn.m / cn.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new f98(this));
        B0(172800);
        A0(0L);
    }

    public static LinearLayout z0(Context context, z6c z6cVar) {
        LinearLayout j = hd9.j(context, 1);
        int M = cn.M(16.0f);
        int i = d7c.X5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        j.setBackground(Z);
        f8c.j(j, Z, M2, null, z6cVar);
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
            i2 = d7c.A6;
        } else {
            i2 = d7c.k7;
        }
        f8c.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.r1;
        yk0.h();
        textView.setText(yk0.f("USD", 2, (long) ((j / 1.0E9d) * cq7.w1(this.a).r4.k.i * 100.0d), false));
        kl klVar = kl.b;
        String str = this.n1;
        tj6 tj6Var = this.s1;
        tj6Var.setOnClickListener(null);
        int i6 = this.x1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            tj6Var.setText(cn.W2(uo6.a0(null, null, 2131749456, jl.j(this.p1, klVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            tj6Var.setText(cn.W2(uo6.a0(null, null, 2131749454, jl.j(this.o1, klVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.I2(uo6.M0(2131749450, null), true, cn.M(2.6666667f), cn.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(d7c.u0(d7c.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            tj6Var.setText(spannableStringBuilder);
            tj6Var.setOnClickListener(new d98(this, (byte) 2));
        } else {
            tj6Var.setText(cn.W2(uo6.a0(null, null, 2131749455, str)));
        }
        if (this.x1 == 0) {
            i3 = d7c.s6;
        } else {
            i3 = d7c.k7;
        }
        f8c.X(tj6Var, i3, this.K0);
        this.u1.i(uo6.a0(null, null, 2131749470, jl.j(j, klVar).b()), true, true);
        if (i5 > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        ViewPropertyAnimator animate = this.u1.animate();
        if (!z) {
            f = 0.6f;
        }
        k09.t(animate, f, 180L);
    }

    public final void B0(int i) {
        this.w1 = i;
        String G = uo6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        cn.h3(new e98(this, (byte) 0), 50L);
    }
}
