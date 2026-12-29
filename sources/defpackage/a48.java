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
public final class a48 extends dz0 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique k1;
    public final long l1;
    public final f1b m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final od6 s1;
    public final TextView t1;
    public final w61 u1;
    public long v1;
    public int w1;
    public int x1;

    public a48(int i, long j, f1b f1bVar, ule uleVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, uleVar, context, true);
        this.w1 = 172800;
        this.a = i;
        this.k1 = tL_starGiftUnique;
        this.l1 = j;
        this.m1 = f1bVar;
        this.n1 = v38.j(tL_starGiftUnique);
        HashMap hashMap = d38.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = yle.U6;
        q0(i2);
        F(i2);
        this.d0 = i2;
        LinearLayout j3 = y69.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131749534, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(8388627);
        int i3 = yle.A6;
        ane.X(textView, i3, uleVar);
        j3.addView(textView, euh.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z0(context, this.K0);
        j3.addView(z0, euh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(fj6.M0(2131749453, null));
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
        int i4 = yle.i6;
        editTextBoldCursor.setCursorColor(yle.u0(i4, uleVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(yle.u0(yle.B6, uleVar));
        frameLayout.addView(editTextBoldCursor, euh.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = yle.s6;
        ane.X(textView3, i5, uleVar);
        frameLayout.addView(textView3, euh.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        od6 od6Var = new od6(context, uleVar);
        this.s1 = od6Var;
        od6Var.setTextSize(1, 14.0f);
        od6Var.setLinkTextColor(yle.u0(i4, uleVar));
        j3.addView(od6Var, euh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = z0(context, this.K0);
        z02.setOrientation(0);
        z02.setGravity(16);
        j3.addView(z02, euh.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        sh4.u(16.0f, 2131749578, 1, textView4, null);
        ane.X(textView4, i3, uleVar);
        TextView l = y69.l(z02, textView4, euh.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = l;
        l.setTextSize(1, 16.0f);
        l.setGravity(16);
        l.setCompoundDrawablePadding(nm.M(4.0f));
        ane.X(l, i4, uleVar);
        z02.addView(l, euh.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new x38(this, (byte) 0));
        TextView textView5 = new TextView(context);
        sh4.u(14.0f, 2131749462, 1, textView5, null);
        ane.X(textView5, i5, uleVar);
        j3.addView(textView5, euh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        w61 h = mob.h(24, uleVar, context, true);
        this.u1 = h;
        h.setOnClickListener(new x38(this, (byte) 1));
        j3.addView(h, euh.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j3;
        hg0 hg0Var = new hg0(context, i, vk.b, uleVar);
        hg0Var.a();
        u0i.a(hg0Var);
        hg0Var.setOnClickListener(new z20((byte) 11));
        this.c.addView(hg0Var, euh.d(-2, -2.0f, 49, 0.0f, (nm.m / nm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new z38(this));
        B0(172800);
        A0(0L);
    }

    public static LinearLayout z0(Context context, ule uleVar) {
        LinearLayout j = y69.j(context, 1);
        int M = nm.M(16.0f);
        int i = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        j.setBackground(Z);
        ane.j(j, Z, M2, null, uleVar);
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
            i2 = yle.A6;
        } else {
            i2 = yle.k7;
        }
        ane.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.r1;
        ck0.h();
        textView.setText(ck0.f("USD", 2, (long) ((j / 1.0E9d) * mk7.w1(this.a).r4.k.i * 100.0d), false));
        vk vkVar = vk.b;
        String str = this.n1;
        od6 od6Var = this.s1;
        od6Var.setOnClickListener(null);
        int i6 = this.x1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            od6Var.setText(nm.X2(fj6.a0(null, null, 2131749456, uk.j(this.p1, vkVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            od6Var.setText(nm.X2(fj6.a0(null, null, 2131749454, uk.j(this.o1, vkVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.J2(fj6.M0(2131749450, null), true, nm.M(2.6666667f), nm.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(yle.u0(yle.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            od6Var.setText(spannableStringBuilder);
            od6Var.setOnClickListener(new x38(this, (byte) 2));
        } else {
            od6Var.setText(nm.X2(fj6.a0(null, null, 2131749455, str)));
        }
        if (this.x1 == 0) {
            i3 = yle.s6;
        } else {
            i3 = yle.k7;
        }
        ane.X(od6Var, i3, this.K0);
        this.u1.i(fj6.a0(null, null, 2131749470, uk.j(j, vkVar).b()), true, true);
        if (i5 > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        ViewPropertyAnimator animate = this.u1.animate();
        if (!z) {
            f = 0.6f;
        }
        nu8.t(animate, f, 180L);
    }

    public final void B0(int i) {
        this.w1 = i;
        String G = fj6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new y38(this, (byte) 0), 50L);
    }
}
