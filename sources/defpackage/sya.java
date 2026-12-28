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
public final class sya extends d01 {
    public static final int X1 = 0;
    public final hg0 R1;
    public final LinearLayout S1;
    public final LinearLayout T1;
    public boolean U1;
    public boolean V1;
    public o4f W1;

    public sya(Context context, int i, wie wieVar, x0 x0Var) {
        super(1, wieVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.t1 = 0.2f;
        this.R0 = true;
        this.S0 = true;
        hg0 hg0Var = new hg0(context, i, vk.b, wieVar);
        this.R1 = hg0Var;
        hg0Var.setScaleX(0.6f);
        hg0Var.setScaleY(0.6f);
        hg0Var.setAlpha(0.0f);
        this.c.addView(hg0Var, 0, nqh.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        cxh.a(hg0Var);
        hg0Var.setOnClickListener(new k00(context, wieVar, (byte) 2));
        jbd jbdVar = gj7.w1(i).u5;
        if (!(jbdVar instanceof kbd)) {
            return;
        }
        kbd kbdVar = (kbd) jbdVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231067);
        linearLayout.addView(imageView, nqh.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = aje.d5;
        TextView b = c0i.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131744691, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131744690, null));
        spannableStringBuilder.setSpan(new ag6(wieVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, nqh.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = c0i.b(context, 14.0f, i4, false, null);
        g59.p(b2, 17, null, 2131744692);
        linearLayout.addView(b2, nqh.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = c0i.b(context, 14.0f, aje.F6, true, null);
        b3.setText(ki6.M0(2131744694, null));
        linearLayout2.addView(b3, nqh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        nee neeVar = new nee(context, wieVar);
        linearLayout2.addView(neeVar, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        neeVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        neeVar.addView(tableRow2);
        yu yuVar = new yu(context, new int[]{2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231067, 2131231067}, wieVar, neeVar, (byte) 23);
        if (kbdVar.params.size() == 7) {
            tableRow.addView((View) yuVar.h(1, Float.valueOf(kbdVar.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) yuVar.h(2, Float.valueOf(kbdVar.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) yuVar.h(3, Float.valueOf(kbdVar.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) yuVar.h(4, Float.valueOf(kbdVar.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) yuVar.h(5, Float.valueOf(kbdVar.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) yuVar.h(6, Float.valueOf(kbdVar.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) yuVar.h(7, Float.valueOf(kbdVar.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = c0i.b(context, 14.0f, aje.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        so2 so2Var = new so2(2131231067, 0);
        so2Var.d = false;
        so2Var.L = 0.8f;
        so2Var.M = 0.8f;
        spannableStringBuilder2.setSpan(so2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(nm.N2(ki6.M0(2131744693, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, nqh.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, nqh.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(nm.M(42.0f), nm.M(0.0f), nm.M(42.0f), nm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        f38 f38Var = new f38(context, wieVar);
        f38Var.setForceForceUseCenter(true);
        f38Var.setText(ki6.M0(2131744695, null));
        f38Var.setLeftPadding(nm.M(36.0f));
        cke.X(editTextBoldCursor, aje.A6, wieVar);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = nm.M(16.0f);
        editTextBoldCursor.setPadding(nm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        cke.C(editTextBoldCursor, aje.fg, wieVar);
        cke.l(editTextBoldCursor, 36, aje.gg, wieVar);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new iv0(f38Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231060);
        linearLayout4.addView(imageView2, nqh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, nqh.p(-1, -2, 1.0f, 119));
        f38Var.e(editTextBoldCursor);
        f38Var.addView(linearLayout4, nqh.e(-1, -2, 48));
        linearLayout3.addView(f38Var, nqh.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        cke.X(textView, aje.u6, null);
        f38Var.addView(textView, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = kbdVar.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(s7b.S0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        ck0.h();
        sb.append(ck0.f("USD", 2, (long) ((j / 1.0E9d) * gj7.w1(i).r4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        int[] iArr = {2};
        f38Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new rya(i, editTextBoldCursor, f38Var, iArr, textView));
        q qVar = new q(context, wieVar, editTextBoldCursor);
        long[] jArr = gj7.w1(i).a4;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = g59.j(context, 0);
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
                        j2.addView(view, nqh.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.T1.addView(j2, nqh.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                v61 v61Var = new v61(wieVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                so2 so2Var2 = new so2(2131231986, 0);
                so2Var2.s = nm.M(f);
                spannableStringBuilder3.setSpan(so2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131744696, null));
                v61Var.i(spannableStringBuilder3, false, true);
                v61Var.setOnClickListener(new sv4(this, editTextBoldCursor, i, f38Var, iArr, context, wieVar, x0Var));
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(v61Var, nqh.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.v0;
                viewGroup.addView(frameLayout, nqh.f(-2.0f, -1, 87, i9, 0, i9, 0));
                kf9 kf9Var = this.m1;
                int i10 = this.v0;
                kf9Var.setPadding(i10, 0, i10, nm.M(68.0f));
                this.W1.O(false);
                return;
            }
        }
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new xq8(this, (byte) 24), this.K0);
        this.W1 = o4fVar;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131744691, null);
    }

    @Override
    public final boolean Q(float f, float f2) {
        hg0 hg0Var = this.R1;
        if (f >= hg0Var.getX() && f <= hg0Var.getX() + hg0Var.getWidth() && f2 >= hg0Var.getY() && f2 <= hg0Var.getY() + hg0Var.getHeight()) {
            return false;
        }
        return super.Q(f, f2);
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
            hg0 hg0Var = this.R1;
            if (hg0Var != null) {
                hg0Var.setEnabled(z);
                hg0Var.setClickable(z);
                ViewPropertyAnimator animate = hg0Var.animate();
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
                vs8.t(scaleY, f3, 180L);
            }
        }
    }

    @Override
    public final void b0(float f) {
        super.b0(f);
        U0();
    }

    @Override
    public final void h0() {
        this.U1 = false;
        U0();
    }

    @Override
    public final void j0() {
        this.U1 = true;
        U0();
    }
}
