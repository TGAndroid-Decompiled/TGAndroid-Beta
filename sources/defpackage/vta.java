package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vta extends sz0 {
    public static final int X1 = 0;
    public final bg0 R1;
    public final LinearLayout S1;
    public final LinearLayout T1;
    public boolean U1;
    public boolean V1;
    public kgf W1;

    public vta(Context context, int i, wue wueVar, x0 x0Var) {
        super(1, wueVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.t1 = 0.2f;
        this.R0 = true;
        this.S0 = true;
        bg0 bg0Var = new bg0(context, i, xk.b, wueVar);
        this.R1 = bg0Var;
        bg0Var.setScaleX(0.6f);
        bg0Var.setScaleY(0.6f);
        bg0Var.setAlpha(0.0f);
        this.c.addView(bg0Var, 0, g2i.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        u8i.a(bg0Var);
        bg0Var.setOnClickListener(new g00(context, wueVar, (byte) 2));
        kmd kmdVar = gg7.w1(i).u5;
        if (!(kmdVar instanceof lmd)) {
            return;
        }
        lmd lmdVar = (lmd) kmdVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231067);
        linearLayout.addView(imageView, g2i.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = ave.d5;
        TextView b = nci.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131744656, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) rf6.M0(2131744655, null));
        spannableStringBuilder.setSpan(new qc6(wueVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, g2i.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = nci.b(context, 14.0f, i4, false, null);
        dd8.o(b2, 17, null, 2131744657);
        linearLayout.addView(b2, g2i.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = nci.b(context, 14.0f, ave.F6, true, null);
        b3.setText(rf6.M0(2131744659, null));
        linearLayout2.addView(b3, g2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        mqe mqeVar = new mqe(context, wueVar);
        linearLayout2.addView(mqeVar, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        mqeVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        mqeVar.addView(tableRow2);
        zu zuVar = new zu(context, new int[]{2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231067, 2131231067}, wueVar, mqeVar, (byte) 23);
        if (lmdVar.params.size() == 7) {
            tableRow.addView((View) zuVar.h(1, Float.valueOf(lmdVar.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) zuVar.h(2, Float.valueOf(lmdVar.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) zuVar.h(3, Float.valueOf(lmdVar.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) zuVar.h(4, Float.valueOf(lmdVar.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) zuVar.h(5, Float.valueOf(lmdVar.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) zuVar.h(6, Float.valueOf(lmdVar.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) zuVar.h(7, Float.valueOf(lmdVar.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = nci.b(context, 14.0f, ave.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        fn2 fn2Var = new fn2(2131231067, 0);
        fn2Var.d = false;
        fn2Var.L = 0.8f;
        fn2Var.M = 0.8f;
        spannableStringBuilder2.setSpan(fn2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(pm.N2(rf6.M0(2131744658, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, g2i.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, g2i.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(pm.M(42.0f), pm.M(0.0f), pm.M(42.0f), pm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        m08 m08Var = new m08(context, wueVar);
        m08Var.setForceForceUseCenter(true);
        m08Var.setText(rf6.M0(2131744660, null));
        m08Var.setLeftPadding(pm.M(36.0f));
        bwe.X(editTextBoldCursor, ave.A6, wueVar);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = pm.M(16.0f);
        editTextBoldCursor.setPadding(pm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        bwe.C(editTextBoldCursor, ave.fg, wueVar);
        bwe.l(editTextBoldCursor, 36, ave.gg, wueVar);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new xu0(m08Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231060);
        linearLayout4.addView(imageView2, g2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, g2i.p(-1, -2, 1.0f, 119));
        m08Var.e(editTextBoldCursor);
        m08Var.addView(linearLayout4, g2i.e(-1, -2, 48));
        linearLayout3.addView(m08Var, g2i.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        bwe.X(textView, ave.u6, null);
        m08Var.addView(textView, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = lmdVar.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(n2b.S0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        wj0.h();
        sb.append(wj0.f("USD", 2, (long) ((j / 1.0E9d) * gg7.w1(i).r4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        int[] iArr = {2};
        m08Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new uta(i, editTextBoldCursor, m08Var, iArr, textView));
        q qVar = new q(context, wueVar, editTextBoldCursor);
        long[] jArr = gg7.w1(i).a4;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = dd8.j(context, 0);
                int i7 = 0;
                float f2 = f;
                while (true) {
                    int i8 = i5 * 3;
                    if (i7 < Math.min(i6, jArr.length - i8)) {
                        View view = (View) qVar.a(Long.valueOf(jArr[i8 + i7]));
                        if (i7 == 2) {
                            i3 = 0;
                        } else {
                            i3 = 6;
                        }
                        j2.addView(view, g2i.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.T1.addView(j2, g2i.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                k61 k61Var = new k61(wueVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                fn2 fn2Var2 = new fn2(2131231986, 0);
                fn2Var2.s = pm.M(f);
                spannableStringBuilder3.setSpan(fn2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) rf6.M0(2131744661, null));
                k61Var.i(spannableStringBuilder3, false, true);
                k61Var.setOnClickListener(new ft4(this, editTextBoldCursor, i, m08Var, iArr, context, wueVar, x0Var));
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(k61Var, g2i.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.v0;
                viewGroup.addView(frameLayout, g2i.f(-2.0f, -1, 87, i9, 0, i9, 0));
                rb9 rb9Var = this.m1;
                int i10 = this.v0;
                rb9Var.setPadding(i10, 0, i10, pm.M(68.0f));
                this.W1.O(false);
                return;
            }
        }
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new un8(this, (byte) 24), this.K0);
        this.W1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131744656, null);
    }

    @Override
    public final boolean P(float f, float f2) {
        bg0 bg0Var = this.R1;
        if (f >= bg0Var.getX() && f <= bg0Var.getX() + bg0Var.getWidth() && f2 >= bg0Var.getY() && f2 <= bg0Var.getY() + bg0Var.getHeight()) {
            return false;
        }
        return super.P(f, f2);
    }

    public final void U0() {
        boolean z;
        float f;
        if (this.U1 && !this.L && !this.d) {
            z = true;
        } else {
            z = false;
        }
        if (this.V1 != z) {
            this.V1 = z;
            bg0 bg0Var = this.R1;
            if (bg0Var != null) {
                bg0Var.setEnabled(z);
                bg0Var.setClickable(z);
                ViewPropertyAnimator animate = bg0Var.animate();
                float f2 = 0.6f;
                float f3 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.6f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (z) {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!z) {
                    f3 = 0.0f;
                }
                qp8.t(scaleY, f3, 180L);
            }
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    @Override
    public final void g0() {
        this.U1 = false;
        U0();
    }

    @Override
    public final void i0() {
        this.U1 = true;
        U0();
    }
}
