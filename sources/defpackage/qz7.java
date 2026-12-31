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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class qz7 extends sy0 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final nxc k1;
    public final long l1;
    public final rua m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final aa6 s1;
    public final TextView t1;
    public final k61 u1;
    public long v1;
    public int w1;
    public int x1;

    public qz7(int i, long j, rua ruaVar, nxc nxcVar, wue wueVar, Context context) {
        super(1, wueVar, context, true);
        this.w1 = 172800;
        this.a = i;
        this.k1 = nxcVar;
        this.l1 = j;
        this.m1 = ruaVar;
        this.n1 = mz7.j(nxcVar);
        HashMap hashMap = uy7.a;
        long j2 = nxcVar.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = ave.U6;
        p0(i2);
        F(i2);
        this.d0 = i2;
        LinearLayout j3 = dd8.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131749534, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(8388627);
        int i3 = ave.A6;
        bwe.X(textView, i3, wueVar);
        j3.addView(textView, g2i.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = y0(context, this.K0);
        j3.addView(y0, g2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(rf6.M0(2131749453, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pm.o());
        bwe.X(textView2, ave.F6, wueVar);
        y0.addView(textView2, g2i.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, g2i.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231971);
        frameLayout.addView(imageView, g2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = ave.i6;
        editTextBoldCursor.setCursorColor(ave.u0(i4, wueVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(ave.u0(ave.B6, wueVar));
        frameLayout.addView(editTextBoldCursor, g2i.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = ave.s6;
        bwe.X(textView3, i5, wueVar);
        frameLayout.addView(textView3, g2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        aa6 aa6Var = new aa6(context, wueVar);
        this.s1 = aa6Var;
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setLinkTextColor(ave.u0(i4, wueVar));
        j3.addView(aa6Var, g2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = y0(context, this.K0);
        y02.setOrientation(0);
        y02.setGravity(16);
        j3.addView(y02, g2i.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        of4.v(16.0f, 2131749578, 1, textView4, null);
        bwe.X(textView4, i3, wueVar);
        TextView l = dd8.l(y02, textView4, g2i.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = l;
        l.setTextSize(1, 16.0f);
        l.setGravity(16);
        l.setCompoundDrawablePadding(pm.M(4.0f));
        bwe.X(l, i4, wueVar);
        y02.addView(l, g2i.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new oz7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        of4.v(14.0f, 2131749462, 1, textView5, null);
        bwe.X(textView5, i5, wueVar);
        j3.addView(textView5, g2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        k61 i6 = loa.i(24, wueVar, context, true);
        this.u1 = i6;
        i6.setOnClickListener(new oz7(this, (byte) 1));
        j3.addView(i6, g2i.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j3;
        bg0 bg0Var = new bg0(context, i, xk.b, wueVar);
        bg0Var.a();
        u8i.a(bg0Var);
        bg0Var.setOnClickListener(new u20((byte) 11));
        this.c.addView(bg0Var, g2i.d(-2, -2.0f, 49, 0.0f, (pm.m / pm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 15));
        A0(172800);
        z0(0L);
    }

    public static LinearLayout y0(Context context, wue wueVar) {
        LinearLayout j = dd8.j(context, 1);
        int M = pm.M(16.0f);
        int i = ave.X5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        j.setBackground(Z);
        bwe.j(j, Z, M2, null, wueVar);
        return j;
    }

    public final void A0(int i) {
        this.w1 = i;
        String G = rf6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        pm.i3(new pz7(this, (byte) 0), 50L);
    }

    public final void z0(long j) {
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
            i2 = ave.A6;
        } else {
            i2 = ave.k7;
        }
        bwe.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.r1;
        wj0.h();
        textView.setText(wj0.f("USD", 2, (long) ((j / 1.0E9d) * gg7.w1(this.a).r4.k.i * 100.0d), false));
        xk xkVar = xk.b;
        String str = this.n1;
        aa6 aa6Var = this.s1;
        aa6Var.setOnClickListener(null);
        int i6 = this.x1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            aa6Var.setText(pm.X2(rf6.a0(null, null, 2131749456, wk.j(this.p1, xkVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            aa6Var.setText(pm.X2(rf6.a0(null, null, 2131749454, wk.j(this.o1, xkVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.J2(rf6.M0(2131749450, null), true, pm.M(2.6666667f), pm.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ave.u0(ave.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            aa6Var.setText(spannableStringBuilder);
            aa6Var.setOnClickListener(new oz7(this, (byte) 2));
        } else {
            aa6Var.setText(pm.X2(rf6.a0(null, null, 2131749455, str)));
        }
        if (this.x1 == 0) {
            i3 = ave.s6;
        } else {
            i3 = ave.k7;
        }
        bwe.X(aa6Var, i3, this.K0);
        this.u1.i(rf6.a0(null, null, 2131749470, wk.j(j, xkVar).b()), true, true);
        if (i5 > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        ViewPropertyAnimator animate = this.u1.animate();
        if (!z) {
            f = 0.6f;
        }
        qp8.t(animate, f, 180L);
    }
}
