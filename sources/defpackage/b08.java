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
public final class b08 extends qy0 {
    public static final int[] v1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique h1;
    public final long i1;
    public final yya j1;
    public final String k1;
    public final long l1;
    public final long m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final db6 p1;
    public final TextView q1;
    public final g61 r1;
    public long s1;
    public int t1;
    public int u1;

    public b08(int i, long j, yya yyaVar, nvb nvbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, nvbVar, context, true);
        this.t1 = 172800;
        this.a = i;
        this.h1 = tL_starGiftUnique;
        this.i1 = j;
        this.j1 = yyaVar;
        this.k1 = wz7.j(tL_starGiftUnique);
        HashMap hashMap = jz7.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.l1 = j2 <= 0 ? 1000000000L : j2;
        this.m1 = 1000000000000000L;
        this.O0 = true;
        this.y = true;
        int i2 = svb.a7;
        p0(i2);
        H(i2);
        this.a0 = i2;
        LinearLayout j3 = to9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131749624, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(8388627);
        int i3 = svb.G6;
        qwb.X(textView, i3, nvbVar);
        j3.addView(textView, n0f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = y0(context, this.H0);
        j3.addView(y0, n0f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(fg6.M0(2131749546, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ul.o());
        qwb.X(textView2, svb.L6, nvbVar);
        y0.addView(textView2, n0f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, n0f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231964);
        frameLayout.addView(imageView, n0f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ul.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = svb.o6;
        editTextBoldCursor.setCursorColor(svb.w0(i4, nvbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(svb.w0(svb.H6, nvbVar));
        frameLayout.addView(editTextBoldCursor, n0f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = svb.y6;
        qwb.X(textView3, i5, nvbVar);
        frameLayout.addView(textView3, n0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        db6 db6Var = new db6(context, nvbVar);
        this.p1 = db6Var;
        db6Var.setTextSize(1, 14.0f);
        db6Var.setLinkTextColor(svb.w0(i4, nvbVar));
        j3.addView(db6Var, n0f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = y0(context, this.H0);
        y02.setOrientation(0);
        y02.setGravity(16);
        j3.addView(y02, n0f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        xg4.u(16.0f, 2131749668, 1, textView4, null);
        qwb.X(textView4, i3, nvbVar);
        TextView m = er8.m(y02, textView4, n0f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.q1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(ul.M(4.0f));
        qwb.X(m, i4, nvbVar);
        y02.addView(m, n0f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new yz7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        xg4.u(14.0f, 2131749555, 1, textView5, null);
        qwb.X(textView5, i5, nvbVar);
        j3.addView(textView5, n0f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        g61 i6 = pvb.i(24, nvbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new yz7(this, (byte) 1));
        j3.addView(i6, n0f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j3;
        lf0 lf0Var = new lf0(context, i, dk.b, nvbVar);
        lf0Var.a();
        b7f.a(lf0Var);
        lf0Var.setOnClickListener(new b20((byte) 10));
        this.c.addView(lf0Var, n0f.d(-2, -2.0f, 49, 0.0f, (ul.m / ul.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new a08(this));
        A0(172800);
        z0(0L);
    }

    public static LinearLayout y0(Context context, nvb nvbVar) {
        LinearLayout j = to9.j(context, 1);
        int M = ul.M(16.0f);
        int i = svb.d6;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        j.setBackground(b0);
        qwb.j(j, b0, M2, null, nvbVar);
        return j;
    }

    public final void A0(int i) {
        this.t1 = i;
        String G = fg6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.q1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.o6, this.H0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        ul.f3(new zz7(this, (byte) 0), 50L);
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
            i2 = svb.G6;
        } else {
            i2 = svb.q7;
        }
        qwb.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.o1;
        gj0.h();
        textView.setText(gj0.f("USD", 2, (long) ((j / 1.0E9d) * qh7.s1(this.a).n4.k.i * 100.0d), false));
        dk dkVar = dk.b;
        String str = this.k1;
        db6 db6Var = this.p1;
        db6Var.setOnClickListener(null);
        int i6 = this.u1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            db6Var.setText(ul.U2(fg6.a0(null, null, 2131749549, ck.j(this.m1, dkVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            db6Var.setText(ul.U2(fg6.a0(null, null, 2131749547, ck.j(this.l1, dkVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ul.G2(fg6.M0(2131749543, null), true, ul.M(2.6666667f), ul.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(svb.w0(svb.o6, this.H0)), indexOf, spannableStringBuilder.length(), 33);
            }
            db6Var.setText(spannableStringBuilder);
            db6Var.setOnClickListener(new yz7(this, (byte) 2));
        } else {
            db6Var.setText(ul.U2(fg6.a0(null, null, 2131749548, str)));
        }
        if (this.u1 == 0) {
            i3 = svb.y6;
        } else {
            i3 = svb.q7;
        }
        qwb.X(db6Var, i3, this.H0);
        this.r1.i(fg6.a0(null, null, 2131749563, ck.j(j, dkVar).b()), true, true);
        if (i5 > 0 && this.u1 == 0) {
            z = true;
        }
        this.r1.setEnabled(z);
        this.r1.setClickable(z);
        ViewPropertyAnimator animate = this.r1.animate();
        if (!z) {
            f = 0.6f;
        }
        er8.s(animate, f, 180L);
    }
}
