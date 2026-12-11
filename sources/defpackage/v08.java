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
public final class v08 extends vy0 {
    public static final int[] v1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique h1;
    public final long i1;
    public final nza j1;
    public final String k1;
    public final long l1;
    public final long m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final hc6 p1;
    public final TextView q1;
    public final l61 r1;
    public long s1;
    public int t1;
    public int u1;

    public v08(int i, long j, nza nzaVar, ewb ewbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, ewbVar, context, true);
        this.t1 = 172800;
        this.a = i;
        this.h1 = tL_starGiftUnique;
        this.i1 = j;
        this.j1 = nzaVar;
        this.k1 = q08.j(tL_starGiftUnique);
        HashMap hashMap = b08.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.l1 = j2 <= 0 ? 1000000000L : j2;
        this.m1 = 1000000000000000L;
        this.O0 = true;
        this.y = true;
        int i2 = jwb.a7;
        p0(i2);
        H(i2);
        this.a0 = i2;
        LinearLayout j3 = gp9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131749610, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(8388627);
        int i3 = jwb.G6;
        hxb.X(textView, i3, ewbVar);
        j3.addView(textView, b1f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = y0(context, this.H0);
        j3.addView(y0, b1f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(jh6.M0(2131749529, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(am.o());
        hxb.X(textView2, jwb.L6, ewbVar);
        y0.addView(textView2, b1f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, b1f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231966);
        frameLayout.addView(imageView, b1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(am.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = jwb.o6;
        editTextBoldCursor.setCursorColor(jwb.w0(i4, ewbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(jwb.w0(jwb.H6, ewbVar));
        frameLayout.addView(editTextBoldCursor, b1f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = jwb.y6;
        hxb.X(textView3, i5, ewbVar);
        frameLayout.addView(textView3, b1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        hc6 hc6Var = new hc6(context, ewbVar);
        this.p1 = hc6Var;
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setLinkTextColor(jwb.w0(i4, ewbVar));
        j3.addView(hc6Var, b1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = y0(context, this.H0);
        y02.setOrientation(0);
        y02.setGravity(16);
        j3.addView(y02, b1f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        ah4.u(16.0f, 2131749654, 1, textView4, null);
        hxb.X(textView4, i3, ewbVar);
        TextView m = zr8.m(y02, textView4, b1f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.q1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(am.M(4.0f));
        hxb.X(m, i4, ewbVar);
        y02.addView(m, b1f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new s08(this, (byte) 0));
        TextView textView5 = new TextView(context);
        ah4.u(14.0f, 2131749538, 1, textView5, null);
        hxb.X(textView5, i5, ewbVar);
        j3.addView(textView5, b1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i6 = gwb.i(24, ewbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new s08(this, (byte) 1));
        j3.addView(i6, b1f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j3;
        qf0 qf0Var = new qf0(context, i, ik.b, ewbVar);
        qf0Var.a();
        n7f.a(qf0Var);
        qf0Var.setOnClickListener(new f20((byte) 10));
        this.c.addView(qf0Var, b1f.d(-2, -2.0f, 49, 0.0f, (am.m / am.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new u08(this));
        A0(172800);
        z0(0L);
    }

    public static LinearLayout y0(Context context, ewb ewbVar) {
        LinearLayout j = gp9.j(context, 1);
        int M = am.M(16.0f);
        int i = jwb.d6;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        j.setBackground(b0);
        hxb.j(j, b0, M2, null, ewbVar);
        return j;
    }

    public final void A0(int i) {
        this.t1 = i;
        String G = jh6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.q1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.o6, this.H0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        am.g3(new t08(this, (byte) 0), 50L);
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
            i2 = jwb.G6;
        } else {
            i2 = jwb.q7;
        }
        hxb.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.o1;
        mj0.h();
        textView.setText(mj0.f("USD", 2, (long) ((j / 1.0E9d) * li7.s1(this.a).n4.k.i * 100.0d), false));
        ik ikVar = ik.b;
        String str = this.k1;
        hc6 hc6Var = this.p1;
        hc6Var.setOnClickListener(null);
        int i6 = this.u1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            hc6Var.setText(am.V2(jh6.a0(null, null, 2131749532, hk.j(this.m1, ikVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            hc6Var.setText(am.V2(jh6.a0(null, null, 2131749530, hk.j(this.l1, ikVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(am.H2(jh6.M0(2131749526, null), true, am.M(2.6666667f), am.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(jwb.w0(jwb.o6, this.H0)), indexOf, spannableStringBuilder.length(), 33);
            }
            hc6Var.setText(spannableStringBuilder);
            hc6Var.setOnClickListener(new s08(this, (byte) 2));
        } else {
            hc6Var.setText(am.V2(jh6.a0(null, null, 2131749531, str)));
        }
        if (this.u1 == 0) {
            i3 = jwb.y6;
        } else {
            i3 = jwb.q7;
        }
        hxb.X(hc6Var, i3, this.H0);
        this.r1.i(jh6.a0(null, null, 2131749546, hk.j(j, ikVar).b()), true, true);
        if (i5 > 0 && this.u1 == 0) {
            z = true;
        }
        this.r1.setEnabled(z);
        this.r1.setClickable(z);
        ViewPropertyAnimator animate = this.r1.animate();
        if (!z) {
            f = 0.6f;
        }
        zr8.s(animate, f, 180L);
    }
}
