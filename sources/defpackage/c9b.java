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
public final class c9b extends j11 {
    public static final int X1 = 0;
    public final dh0 R1;
    public final LinearLayout S1;
    public final LinearLayout T1;
    public boolean U1;
    public boolean V1;
    public jtc W1;

    public c9b(Context context, int i, z6c z6cVar, x0 x0Var) {
        super(1, z6cVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.t1 = 0.2f;
        this.R0 = true;
        this.S0 = true;
        dh0 dh0Var = new dh0(context, i, kl.b, z6cVar);
        this.R1 = dh0Var;
        dh0Var.setScaleX(0.6f);
        dh0Var.setScaleY(0.6f);
        dh0Var.setAlpha(0.0f);
        this.c.addView(dh0Var, 0, eff.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        slf.a(dh0Var);
        dh0Var.setOnClickListener(new b10(context, z6cVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = cq7.w1(i).u5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231067);
        linearLayout.addView(imageView, eff.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = d7c.d5;
        TextView b = eof.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131744691, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) uo6.M0(2131744690, null));
        spannableStringBuilder.setSpan(new km6(z6cVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, eff.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = eof.b(context, 14.0f, i4, false, null);
        hd9.p(b2, 17, null, 2131744692);
        linearLayout.addView(b2, eff.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = eof.b(context, 14.0f, d7c.F6, true, null);
        b3.setText(uo6.M0(2131744694, null));
        linearLayout2.addView(b3, eff.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l2c l2cVar = new l2c(context, z6cVar);
        linearLayout2.addView(l2cVar, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        l2cVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        l2cVar.addView(tableRow2);
        ov ovVar = new ov(context, new int[]{2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231067, 2131231067}, z6cVar, l2cVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) ovVar.i(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ovVar.i(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ovVar.i(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ovVar.i(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ovVar.i(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ovVar.i(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ovVar.i(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = eof.b(context, 14.0f, d7c.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        nr2 nr2Var = new nr2(2131231067, 0);
        nr2Var.d = false;
        nr2Var.L = 0.8f;
        nr2Var.M = 0.8f;
        spannableStringBuilder2.setSpan(nr2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(cn.M2(uo6.M0(2131744693, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, eff.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, eff.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(cn.M(42.0f), cn.M(0.0f), cn.M(42.0f), cn.M(7.0f));
        linearLayout3.setClipToPadding(false);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        da8 da8Var = new da8(context, z6cVar);
        da8Var.setForceForceUseCenter(true);
        da8Var.setText(uo6.M0(2131744695, null));
        da8Var.setLeftPadding(cn.M(36.0f));
        f8c.X(editTextBoldCursor, d7c.A6, z6cVar);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = cn.M(16.0f);
        editTextBoldCursor.setPadding(cn.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        f8c.C(editTextBoldCursor, d7c.fg, z6cVar);
        f8c.l(editTextBoldCursor, 36, d7c.gg, z6cVar);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new mw0(da8Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231060);
        linearLayout4.addView(imageView2, eff.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, eff.p(-1, -2, 1.0f, 119));
        da8Var.e(editTextBoldCursor);
        da8Var.addView(linearLayout4, eff.e(-1, -2, 48));
        linearLayout3.addView(da8Var, eff.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        f8c.X(textView, d7c.u6, null);
        da8Var.addView(textView, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(eib.S0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        yk0.h();
        sb.append(yk0.f("USD", 2, (long) ((j / 1.0E9d) * cq7.w1(i).r4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        int[] iArr = {2};
        da8Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new b9b(i, editTextBoldCursor, da8Var, iArr, textView));
        q qVar = new q(context, z6cVar, editTextBoldCursor);
        long[] jArr = cq7.w1(i).a4;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = hd9.j(context, 0);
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
                        j2.addView(view, eff.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.T1.addView(j2, eff.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                d81 d81Var = new d81(z6cVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                nr2 nr2Var2 = new nr2(2131231986, 0);
                nr2Var2.s = cn.M(f);
                spannableStringBuilder3.setSpan(nr2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) uo6.M0(2131744696, null));
                d81Var.i(spannableStringBuilder3, false, true);
                d81Var.setOnClickListener(new wz4(this, editTextBoldCursor, i, da8Var, iArr, context, z6cVar, x0Var));
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(d81Var, eff.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.v0;
                viewGroup.addView(frameLayout, eff.f(-2.0f, -1, 87, i9, 0, i9, 0));
                un9 un9Var = this.m1;
                int i10 = this.v0;
                un9Var.setPadding(i10, 0, i10, cn.M(68.0f));
                this.W1.O(false);
                return;
            }
        }
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, false, new my8(this, (byte) 24), this.K0);
        this.W1 = jtcVar;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131744691, null);
    }

    @Override
    public final boolean Q(float f, float f2) {
        dh0 dh0Var = this.R1;
        if (f >= dh0Var.getX() && f <= dh0Var.getX() + dh0Var.getWidth() && f2 >= dh0Var.getY() && f2 <= dh0Var.getY() + dh0Var.getHeight()) {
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
            dh0 dh0Var = this.R1;
            if (dh0Var != null) {
                dh0Var.setEnabled(z);
                dh0Var.setClickable(z);
                ViewPropertyAnimator animate = dh0Var.animate();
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
                k09.t(scaleY, f3, 180L);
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
