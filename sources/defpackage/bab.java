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
public final class bab extends k11 {
    public static final int X1 = 0;
    public final dh0 R1;
    public final LinearLayout S1;
    public final LinearLayout T1;
    public boolean U1;
    public boolean V1;
    public suc W1;

    public bab(Context context, int i, h8c h8cVar, x0 x0Var) {
        super(1, h8cVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.t1 = 0.2f;
        this.R0 = true;
        this.S0 = true;
        dh0 dh0Var = new dh0(context, i, kl.b, h8cVar);
        this.R1 = dh0Var;
        dh0Var.setScaleX(0.6f);
        dh0Var.setScaleY(0.6f);
        dh0Var.setAlpha(0.0f);
        this.c.addView(dh0Var, 0, mgf.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        anf.a(dh0Var);
        dh0Var.setOnClickListener(new b10(context, h8cVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = pq7.v1(i).u5;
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
        linearLayout.addView(imageView, mgf.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = l8c.d5;
        TextView b = lpf.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131744688, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) xo6.M0(2131744687, null));
        spannableStringBuilder.setSpan(new nm6(h8cVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, mgf.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = lpf.b(context, 14.0f, i4, false, null);
        dg9.q(b2, 17, null, 2131744689);
        linearLayout.addView(b2, mgf.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = lpf.b(context, 14.0f, l8c.F6, true, null);
        b3.setText(xo6.M0(2131744691, null));
        linearLayout2.addView(b3, mgf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        r3c r3cVar = new r3c(context, h8cVar);
        linearLayout2.addView(r3cVar, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        r3cVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        r3cVar.addView(tableRow2);
        ov ovVar = new ov(context, new int[]{2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231067, 2131231067}, h8cVar, r3cVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) ovVar.i(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ovVar.i(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ovVar.i(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ovVar.i(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ovVar.i(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ovVar.i(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ovVar.i(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = lpf.b(context, 14.0f, l8c.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        pr2 pr2Var = new pr2(2131231067, 0);
        pr2Var.d = false;
        pr2Var.L = 0.8f;
        pr2Var.M = 0.8f;
        spannableStringBuilder2.setSpan(pr2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(cn.M2(xo6.M0(2131744690, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, mgf.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, mgf.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(cn.M(42.0f), cn.M(0.0f), cn.M(42.0f), cn.M(7.0f));
        linearLayout3.setClipToPadding(false);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        ab8 ab8Var = new ab8(context, h8cVar);
        ab8Var.setForceForceUseCenter(true);
        ab8Var.setText(xo6.M0(2131744692, null));
        ab8Var.setLeftPadding(cn.M(36.0f));
        n9c.X(editTextBoldCursor, l8c.A6, h8cVar);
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
        n9c.C(editTextBoldCursor, l8c.fg, h8cVar);
        n9c.l(editTextBoldCursor, 36, l8c.gg, h8cVar);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new nw0(ab8Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231060);
        linearLayout4.addView(imageView2, mgf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, mgf.p(-1, -2, 1.0f, 119));
        ab8Var.e(editTextBoldCursor);
        ab8Var.addView(linearLayout4, mgf.e(-1, -2, 48));
        linearLayout3.addView(ab8Var, mgf.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        n9c.X(textView, l8c.u6, null);
        ab8Var.addView(textView, mgf.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(djb.S0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        yk0.h();
        sb.append(yk0.f("USD", 2, (long) ((j / 1.0E9d) * pq7.v1(i).r4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        int[] iArr = {2};
        ab8Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new aab(i, editTextBoldCursor, ab8Var, iArr, textView));
        q qVar = new q(context, h8cVar, editTextBoldCursor);
        long[] jArr = pq7.v1(i).a4;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = dg9.j(context, 0);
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
                        j2.addView(view, mgf.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.T1.addView(j2, mgf.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                f81 f81Var = new f81(h8cVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                pr2 pr2Var2 = new pr2(2131231986, 0);
                pr2Var2.s = cn.M(f);
                spannableStringBuilder3.setSpan(pr2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) xo6.M0(2131744693, null));
                f81Var.i(spannableStringBuilder3, false, true);
                f81Var.setOnClickListener(new yz4(this, editTextBoldCursor, i, ab8Var, iArr, context, h8cVar, x0Var));
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(f81Var, mgf.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.v0;
                viewGroup.addView(frameLayout, mgf.f(-2.0f, -1, 87, i9, 0, i9, 0));
                uo9 uo9Var = this.m1;
                int i10 = this.v0;
                uo9Var.setPadding(i10, 0, i10, cn.M(68.0f));
                this.W1.O(false);
                return;
            }
        }
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new mz8(this, (byte) 24), this.K0);
        this.W1 = sucVar;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131744688, null);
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
                j19.t(scaleY, f3, 180L);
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
