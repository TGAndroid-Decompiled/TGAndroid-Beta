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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u9b extends e11 {
    public static final int X1 = 0;
    public final ah0 R1;
    public final LinearLayout S1;
    public final LinearLayout T1;
    public boolean U1;
    public boolean V1;
    public wde W1;

    public u9b(Context context, int i, krd krdVar, x0 x0Var) {
        super(1, krdVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.t1 = 0.2f;
        this.R0 = true;
        this.S0 = true;
        ah0 ah0Var = new ah0(context, i, il.b, krdVar);
        this.R1 = ah0Var;
        ah0Var.setScaleX(0.6f);
        ah0Var.setScaleY(0.6f);
        ah0Var.setAlpha(0.0f);
        this.c.addView(ah0Var, 0, tzg.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        m6h.a(ah0Var);
        ah0Var.setOnClickListener(new z00(context, krdVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = kq7.w1(i).u5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231067);
        linearLayout.addView(imageView, tzg.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = ord.d5;
        TextView b = c9h.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131744691, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) qo6.M0(2131744690, null));
        spannableStringBuilder.setSpan(new gm6(krdVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, tzg.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = c9h.b(context, 14.0f, i4, false, null);
        de9.p(b2, 17, null, 2131744692);
        linearLayout.addView(b2, tzg.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = c9h.b(context, 14.0f, ord.F6, true, null);
        b3.setText(qo6.M0(2131744694, null));
        linearLayout2.addView(b3, tzg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        wmd wmdVar = new wmd(context, krdVar);
        linearLayout2.addView(wmdVar, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        wmdVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        wmdVar.addView(tableRow2);
        mv mvVar = new mv(context, new int[]{2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231067, 2131231067}, krdVar, wmdVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) mvVar.h(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) mvVar.h(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) mvVar.h(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) mvVar.h(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) mvVar.h(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) mvVar.h(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) mvVar.h(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = c9h.b(context, 14.0f, ord.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        hr2 hr2Var = new hr2(2131231067, 0);
        hr2Var.d = false;
        hr2Var.L = 0.8f;
        hr2Var.M = 0.8f;
        spannableStringBuilder2.setSpan(hr2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(an.N2(qo6.M0(2131744693, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, tzg.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, tzg.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(an.M(42.0f), an.M(0.0f), an.M(42.0f), an.M(7.0f));
        linearLayout3.setClipToPadding(false);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        wa8 wa8Var = new wa8(context, krdVar);
        wa8Var.setForceForceUseCenter(true);
        wa8Var.setText(qo6.M0(2131744695, null));
        wa8Var.setLeftPadding(an.M(36.0f));
        qsd.X(editTextBoldCursor, ord.A6, krdVar);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = an.M(16.0f);
        editTextBoldCursor.setPadding(an.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        qsd.C(editTextBoldCursor, ord.fg, krdVar);
        qsd.l(editTextBoldCursor, 36, ord.gg, krdVar);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new iw0(wa8Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231060);
        linearLayout4.addView(imageView2, tzg.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, tzg.p(-1, -2, 1.0f, 119));
        wa8Var.e(editTextBoldCursor);
        wa8Var.addView(linearLayout4, tzg.e(-1, -2, 48));
        linearLayout3.addView(wa8Var, tzg.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        qsd.X(textView, ord.u6, null);
        wa8Var.addView(textView, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(wib.S0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        vk0.h();
        sb.append(vk0.f("USD", 2, (long) ((j / 1.0E9d) * kq7.w1(i).r4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        int[] iArr = {2};
        wa8Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new t9b(i, editTextBoldCursor, wa8Var, iArr, textView));
        q qVar = new q(context, krdVar, editTextBoldCursor);
        long[] jArr = kq7.w1(i).a4;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = de9.j(context, 0);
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
                        j2.addView(view, tzg.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.T1.addView(j2, tzg.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                z71 z71Var = new z71(krdVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                hr2 hr2Var2 = new hr2(2131231986, 0);
                hr2Var2.s = an.M(f);
                spannableStringBuilder3.setSpan(hr2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) qo6.M0(2131744696, null));
                z71Var.i(spannableStringBuilder3, false, true);
                z71Var.setOnClickListener(new sz4(this, editTextBoldCursor, i, wa8Var, iArr, context, krdVar, x0Var));
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(z71Var, tzg.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.v0;
                viewGroup.addView(frameLayout, tzg.f(-2.0f, -1, 87, i9, 0, i9, 0));
                oo9 oo9Var = this.m1;
                int i10 = this.v0;
                oo9Var.setPadding(i10, 0, i10, an.M(68.0f));
                this.W1.O(false);
                return;
            }
        }
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new hz8(this, (byte) 24), this.K0);
        this.W1 = wdeVar;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131744691, null);
    }

    @Override
    public final boolean Q(float f, float f2) {
        ah0 ah0Var = this.R1;
        if (f >= ah0Var.getX() && f <= ah0Var.getX() + ah0Var.getWidth() && f2 >= ah0Var.getY() && f2 <= ah0Var.getY() + ah0Var.getHeight()) {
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
            ah0 ah0Var = this.R1;
            if (ah0Var != null) {
                ah0Var.setEnabled(z);
                ah0Var.setClickable(z);
                ViewPropertyAnimator animate = ah0Var.animate();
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
                g19.t(scaleY, f3, 180L);
            }
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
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
