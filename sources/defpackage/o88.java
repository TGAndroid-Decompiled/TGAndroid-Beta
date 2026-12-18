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
public final class o88 extends jz0 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique k1;
    public final long l1;
    public final u8b m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final mi6 s1;
    public final TextView t1;
    public final f71 u1;
    public long v1;
    public int w1;
    public int x1;

    public o88(int i, long j, u8b u8bVar, f6c f6cVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, f6cVar, context, true);
        this.w1 = 172800;
        this.a = i;
        this.k1 = tL_starGiftUnique;
        this.l1 = j;
        this.m1 = u8bVar;
        this.n1 = j88.j(tL_starGiftUnique);
        HashMap hashMap = r78.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = j6c.U6;
        o0(i2);
        G(i2);
        this.d0 = i2;
        LinearLayout k = le9.k(context, 1);
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131749577, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(8388627);
        int i3 = j6c.A6;
        m7c.X(textView, i3, f6cVar);
        k.addView(textView, zdf.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout x0 = x0(context, this.K0);
        k.addView(x0, zdf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(on6.M0(2131749496, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cm.o());
        m7c.X(textView2, j6c.F6, f6cVar);
        x0.addView(textView2, zdf.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        x0.addView(frameLayout, zdf.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231970);
        frameLayout.addView(imageView, zdf.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = j6c.i6;
        editTextBoldCursor.setCursorColor(j6c.u0(i4, f6cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(j6c.u0(j6c.B6, f6cVar));
        frameLayout.addView(editTextBoldCursor, zdf.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = j6c.s6;
        m7c.X(textView3, i5, f6cVar);
        frameLayout.addView(textView3, zdf.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        mi6 mi6Var = new mi6(context, f6cVar);
        this.s1 = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setLinkTextColor(j6c.u0(i4, f6cVar));
        k.addView(mi6Var, zdf.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout x02 = x0(context, this.K0);
        x02.setOrientation(0);
        x02.setGravity(16);
        k.addView(x02, zdf.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        nk4.u(16.0f, 2131749621, 1, textView4, null);
        m7c.X(textView4, i3, f6cVar);
        TextView m = wz8.m(x02, textView4, zdf.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(cm.M(4.0f));
        m7c.X(m, i4, f6cVar);
        x02.addView(m, zdf.t(-2, -1, 16, 0, 0, 14, 0));
        x02.setOnClickListener(new l88(this, (byte) 0));
        TextView textView5 = new TextView(context);
        nk4.u(14.0f, 2131749505, 1, textView5, null);
        m7c.X(textView5, i5, f6cVar);
        k.addView(textView5, zdf.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        f71 f = cyb.f(24, f6cVar, context, true);
        this.u1 = f;
        f.setOnClickListener(new l88(this, (byte) 1));
        k.addView(f, zdf.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = k;
        cg0 cg0Var = new cg0(context, i, kk.b, f6cVar);
        cg0Var.a();
        nkf.a(cg0Var);
        cg0Var.setOnClickListener(new p20((byte) 11));
        this.c.addView(cg0Var, zdf.d(-2, -2.0f, 49, 0.0f, (cm.m / cm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new n88(this));
        A0(172800);
        y0(0L);
    }

    public static LinearLayout x0(Context context, f6c f6cVar) {
        LinearLayout k = le9.k(context, 1);
        int M = cm.M(16.0f);
        int i = j6c.X5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        k.setBackground(Y);
        m7c.j(k, Y, M2, null, f6cVar);
        return k;
    }

    public final void A0(int i) {
        this.w1 = i;
        String G = on6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        cm.g3(new m88(this, (byte) 0), 50L);
    }

    public final void y0(long j) {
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
        if (i5 > 0 && i4 <= 0 && c.D(this.a).A() < j) {
            this.x1 |= 4;
        }
        EditTextBoldCursor editTextBoldCursor = this.q1;
        if (this.x1 == 0) {
            i2 = j6c.A6;
        } else {
            i2 = j6c.k7;
        }
        m7c.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.r1;
        yj0.h();
        textView.setText(yj0.f("USD", 2, (long) ((j / 1.0E9d) * ep7.s1(this.a).q4.k.i * 100.0d), false));
        kk kkVar = kk.b;
        String str = this.n1;
        mi6 mi6Var = this.s1;
        mi6Var.setOnClickListener(null);
        int i6 = this.x1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            mi6Var.setText(cm.V2(on6.a0(null, null, 2131749499, jk.j(this.p1, kkVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            mi6Var.setText(cm.V2(on6.a0(null, null, 2131749497, jk.j(this.o1, kkVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.H2(on6.M0(2131749493, null), true, cm.M(2.6666667f), cm.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(j6c.u0(j6c.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            mi6Var.setText(spannableStringBuilder);
            mi6Var.setOnClickListener(new l88(this, (byte) 2));
        } else {
            mi6Var.setText(cm.V2(on6.a0(null, null, 2131749498, str)));
        }
        if (this.x1 == 0) {
            i3 = j6c.s6;
        } else {
            i3 = j6c.k7;
        }
        m7c.X(mi6Var, i3, this.K0);
        this.u1.i(on6.a0(null, null, 2131749513, jk.j(j, kkVar).b()), true, true);
        if (i5 > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        ViewPropertyAnimator animate = this.u1.animate();
        if (!z) {
            f = 0.6f;
        }
        wz8.t(animate, f, 180L);
    }
}
