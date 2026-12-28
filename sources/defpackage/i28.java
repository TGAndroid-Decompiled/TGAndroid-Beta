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
public final class i28 extends dz0 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique k1;
    public final long l1;
    public final lza m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final kd6 s1;
    public final TextView t1;
    public final v61 u1;
    public long v1;
    public int w1;
    public int x1;

    public i28(int i, long j, lza lzaVar, wie wieVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, wieVar, context, true);
        this.w1 = 172800;
        this.a = i;
        this.k1 = tL_starGiftUnique;
        this.l1 = j;
        this.m1 = lzaVar;
        this.n1 = d28.j(tL_starGiftUnique);
        HashMap hashMap = l18.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = aje.U6;
        q0(i2);
        F(i2);
        this.d0 = i2;
        LinearLayout j3 = g59.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131749534, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(8388627);
        int i3 = aje.A6;
        cke.X(textView, i3, wieVar);
        j3.addView(textView, nqh.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z0(context, this.K0);
        j3.addView(z0, nqh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(ki6.M0(2131749453, null));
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
        this.q1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(nm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = aje.i6;
        editTextBoldCursor.setCursorColor(aje.u0(i4, wieVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(aje.u0(aje.B6, wieVar));
        frameLayout.addView(editTextBoldCursor, nqh.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = aje.s6;
        cke.X(textView3, i5, wieVar);
        frameLayout.addView(textView3, nqh.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        kd6 kd6Var = new kd6(context, wieVar);
        this.s1 = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setLinkTextColor(aje.u0(i4, wieVar));
        j3.addView(kd6Var, nqh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = z0(context, this.K0);
        z02.setOrientation(0);
        z02.setGravity(16);
        j3.addView(z02, nqh.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        rh4.u(16.0f, 2131749578, 1, textView4, null);
        cke.X(textView4, i3, wieVar);
        TextView l = g59.l(z02, textView4, nqh.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = l;
        l.setTextSize(1, 16.0f);
        l.setGravity(16);
        l.setCompoundDrawablePadding(nm.M(4.0f));
        cke.X(l, i4, wieVar);
        z02.addView(l, nqh.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new f28(this, (byte) 0));
        TextView textView5 = new TextView(context);
        rh4.u(14.0f, 2131749462, 1, textView5, null);
        cke.X(textView5, i5, wieVar);
        j3.addView(textView5, nqh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        v61 h = emb.h(24, wieVar, context, true);
        this.u1 = h;
        h.setOnClickListener(new f28(this, (byte) 1));
        j3.addView(h, nqh.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j3;
        hg0 hg0Var = new hg0(context, i, vk.b, wieVar);
        hg0Var.a();
        cxh.a(hg0Var);
        hg0Var.setOnClickListener(new z20((byte) 10));
        this.c.addView(hg0Var, nqh.d(-2, -2.0f, 49, 0.0f, (nm.m / nm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new h28(this));
        B0(172800);
        A0(0L);
    }

    public static LinearLayout z0(Context context, wie wieVar) {
        LinearLayout j = g59.j(context, 1);
        int M = nm.M(16.0f);
        int i = aje.X5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        j.setBackground(Z);
        cke.j(j, Z, M2, null, wieVar);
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
            i2 = aje.A6;
        } else {
            i2 = aje.k7;
        }
        cke.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.r1;
        ck0.h();
        textView.setText(ck0.f("USD", 2, (long) ((j / 1.0E9d) * gj7.w1(this.a).r4.k.i * 100.0d), false));
        vk vkVar = vk.b;
        String str = this.n1;
        kd6 kd6Var = this.s1;
        kd6Var.setOnClickListener(null);
        int i6 = this.x1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            kd6Var.setText(nm.X2(ki6.a0(null, null, 2131749456, uk.j(this.p1, vkVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            kd6Var.setText(nm.X2(ki6.a0(null, null, 2131749454, uk.j(this.o1, vkVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.J2(ki6.M0(2131749450, null), true, nm.M(2.6666667f), nm.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(aje.u0(aje.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            kd6Var.setText(spannableStringBuilder);
            kd6Var.setOnClickListener(new f28(this, (byte) 2));
        } else {
            kd6Var.setText(nm.X2(ki6.a0(null, null, 2131749455, str)));
        }
        if (this.x1 == 0) {
            i3 = aje.s6;
        } else {
            i3 = aje.k7;
        }
        cke.X(kd6Var, i3, this.K0);
        this.u1.i(ki6.a0(null, null, 2131749470, uk.j(j, vkVar).b()), true, true);
        if (i5 > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        ViewPropertyAnimator animate = this.u1.animate();
        if (!z) {
            f = 0.6f;
        }
        vs8.t(animate, f, 180L);
    }

    public final void B0(int i) {
        this.w1 = i;
        String G = ki6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new g28(this, (byte) 0), 50L);
    }
}
