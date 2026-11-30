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
public final class kv7 extends nx0 {
    public static final int[] z1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique l1;
    public final long m1;
    public final vta n1;
    public final String o1;
    public final long p1;
    public final long q1;
    public final EditTextBoldCursor r1;
    public final TextView s1;
    public final s76 t1;
    public final TextView u1;
    public final d51 v1;
    public long w1;
    public int x1;
    public int y1;

    public kv7(int i, long j, vta vtaVar, kqb kqbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, kqbVar, context, true);
        this.x1 = 172800;
        this.a = i;
        this.l1 = tL_starGiftUnique;
        this.m1 = j;
        this.n1 = vtaVar;
        this.o1 = ev7.i(tL_starGiftUnique);
        HashMap hashMap = qu7.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.p1 = j2 <= 0 ? 1000000000L : j2;
        this.q1 = 1000000000000000L;
        this.Q0 = true;
        this.E = true;
        int i2 = pqb.a7;
        t0(i2);
        L(i2);
        this.b0 = i2;
        LinearLayout j3 = ck9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(8388627);
        int i3 = pqb.G6;
        nrb.X(textView, i3, kqbVar);
        j3.addView(textView, que.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout E0 = E0(context, this.J0);
        j3.addView(E0, que.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(sc6.M0(2131749545, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(gl.o());
        nrb.X(textView2, pqb.L6, kqbVar);
        E0.addView(textView2, que.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, que.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231964);
        frameLayout.addView(imageView, que.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = pqb.o6;
        editTextBoldCursor.setCursorColor(pqb.v0(i4, kqbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(pqb.v0(pqb.H6, kqbVar));
        frameLayout.addView(editTextBoldCursor, que.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.s1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = pqb.y6;
        nrb.X(textView3, i5, kqbVar);
        frameLayout.addView(textView3, que.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        s76 s76Var = new s76(context, kqbVar);
        this.t1 = s76Var;
        s76Var.setTextSize(1, 14.0f);
        s76Var.setLinkTextColor(pqb.v0(i4, kqbVar));
        j3.addView(s76Var, que.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout E02 = E0(context, this.J0);
        E02.setOrientation(0);
        E02.setGravity(16);
        j3.addView(E02, que.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        me4.u(16.0f, 2131749667, 1, textView4, null);
        nrb.X(textView4, i3, kqbVar);
        TextView m = km8.m(E02, textView4, que.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.u1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(gl.M(4.0f));
        nrb.X(m, i4, kqbVar);
        E02.addView(m, que.t(-2, -1, 16, 0, 0, 14, 0));
        E02.setOnClickListener(new gv7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        me4.u(14.0f, 2131749554, 1, textView5, null);
        nrb.X(textView5, i5, kqbVar);
        j3.addView(textView5, que.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d51 i6 = mqb.i(24, kqbVar, context, true);
        this.v1 = i6;
        i6.setOnClickListener(new gv7(this, (byte) 1));
        j3.addView(i6, que.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = j3;
        ie0 ie0Var = new ie0(context, i, oj.b, kqbVar);
        ie0Var.a();
        g1f.a(ie0Var);
        ie0Var.setOnClickListener(new x00((byte) 10));
        this.c.addView(ie0Var, que.d(-2, -2.0f, 49, 0.0f, (gl.m / gl.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new jv7(this));
        G0(172800);
        F0(0L);
    }

    public static LinearLayout E0(Context context, kqb kqbVar) {
        LinearLayout j = ck9.j(context, 1);
        int M = gl.M(16.0f);
        int i = pqb.d6;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        j.setBackground(b0);
        nrb.j(j, b0, M2, null, kqbVar);
        return j;
    }

    public final void F0(long j) {
        int i;
        int i2;
        int i3;
        this.w1 = j;
        boolean z = false;
        this.y1 = 0;
        int i4 = (j > this.q1 ? 1 : (j == this.q1 ? 0 : -1));
        if (i4 > 0) {
            this.y1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0 && j < this.p1) {
            this.y1 = i | 1;
        }
        if (i5 > 0 && i4 <= 0 && c.C(this.a).z() < j) {
            this.y1 |= 4;
        }
        EditTextBoldCursor editTextBoldCursor = this.r1;
        if (this.y1 == 0) {
            i2 = pqb.G6;
        } else {
            i2 = pqb.q7;
        }
        nrb.X(editTextBoldCursor, i2, this.J0);
        TextView textView = this.s1;
        di0.h();
        textView.setText(di0.f("USD", 2, (long) ((j / 1.0E9d) * ce7.s1(this.a).l4.k.i * 100.0d), false));
        oj ojVar = oj.b;
        String str = this.o1;
        s76 s76Var = this.t1;
        s76Var.setOnClickListener(null);
        int i6 = this.y1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            s76Var.setText(gl.T2(sc6.a0(null, null, 2131749548, nj.j(this.q1, ojVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            s76Var.setText(gl.T2(sc6.a0(null, null, 2131749546, nj.j(this.p1, ojVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.F2(sc6.M0(2131749542, null), true, gl.M(2.6666667f), gl.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(pqb.v0(pqb.o6, this.J0)), indexOf, spannableStringBuilder.length(), 33);
            }
            s76Var.setText(spannableStringBuilder);
            s76Var.setOnClickListener(new gv7(this, (byte) 2));
        } else {
            s76Var.setText(gl.T2(sc6.a0(null, null, 2131749547, str)));
        }
        if (this.y1 == 0) {
            i3 = pqb.y6;
        } else {
            i3 = pqb.q7;
        }
        nrb.X(s76Var, i3, this.J0);
        this.v1.i(sc6.a0(null, null, 2131749562, nj.j(j, ojVar).b()), true, true);
        if (i5 > 0 && this.y1 == 0) {
            z = true;
        }
        this.v1.setEnabled(z);
        this.v1.setClickable(z);
        ViewPropertyAnimator animate = this.v1.animate();
        if (!z) {
            f = 0.6f;
        }
        km8.s(animate, f, 180L);
    }

    public final void G0(int i) {
        this.x1 = i;
        String G = sc6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.u1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.o6, this.J0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new hv7(this, (byte) 0), 50L);
    }
}
