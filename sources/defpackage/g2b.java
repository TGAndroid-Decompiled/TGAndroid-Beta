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
public final class g2b extends sz0 {
    public static final int U1 = 0;
    public final rf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public jmc T1;

    public g2b(Context context, int i, k0c k0cVar, y0 y0Var) {
        super(1, k0cVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        rf0 rf0Var = new rf0(context, i, jk.b, k0cVar);
        this.O1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        this.c.addView(rf0Var, 0, n6f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        bdf.a(rf0Var);
        rf0Var.setOnClickListener(new wz(context, k0cVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = pk7.u1(i).q5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231066);
        linearLayout.addView(imageView, n6f.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = p0c.d5;
        TextView b = sef.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131744719, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) wi6.M0(2131744718, null));
        spannableStringBuilder.setSpan(new mg6(k0cVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, n6f.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = sef.b(context, 14.0f, i4, false, null);
        nu9.q(b2, 17, null, 2131744720);
        linearLayout.addView(b2, n6f.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = sef.b(context, 14.0f, p0c.F6, true, null);
        b3.setText(wi6.M0(2131744722, null));
        linearLayout2.addView(b3, n6f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        vvb vvbVar = new vvb(context, k0cVar);
        linearLayout2.addView(vvbVar, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        vvbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        vvbVar.addView(tableRow2);
        mu muVar = new mu(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, k0cVar, vvbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) muVar.i(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.i(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.i(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.i(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.i(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.i(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.i(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = sef.b(context, 14.0f, p0c.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        gp2 gp2Var = new gp2(2131231066, 0);
        gp2Var.d = false;
        gp2Var.I = 0.8f;
        gp2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(gp2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(bm.M2(wi6.M0(2131744721, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, n6f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, n6f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(bm.M(42.0f), bm.M(0.0f), bm.M(42.0f), bm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        n48 n48Var = new n48(context, k0cVar);
        n48Var.setForceForceUseCenter(true);
        n48Var.setText(wi6.M0(2131744723, null));
        n48Var.setLeftPadding(bm.M(36.0f));
        r1c.X(editTextBoldCursor, p0c.A6, k0cVar);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = bm.M(16.0f);
        editTextBoldCursor.setPadding(bm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        r1c.C(editTextBoldCursor, p0c.fg, k0cVar);
        r1c.l(editTextBoldCursor, 36, p0c.gg, k0cVar);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new wu0(n48Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, n6f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, n6f.p(-1, -2, 1.0f, 119));
        n48Var.e(editTextBoldCursor);
        n48Var.addView(linearLayout4, n6f.e(-1, -2, 48));
        linearLayout3.addView(n48Var, n6f.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        r1c.X(textView, p0c.u6, null);
        n48Var.addView(textView, n6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(fbb.L0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        mj0.h();
        sb.append(mj0.f("USD", 2, (long) ((j / 1.0E9d) * pk7.u1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        int[] iArr = {2};
        n48Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new f2b(i, editTextBoldCursor, n48Var, iArr, textView));
        r rVar = new r(context, k0cVar, editTextBoldCursor);
        long[] jArr = pk7.u1(i).X3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout i7 = nu9.i(context, 0);
                int i8 = 0;
                float f2 = f;
                while (true) {
                    int i9 = i5 * 3;
                    if (i8 < Math.min(i6, jArr.length - i9)) {
                        View view = (View) rVar.a(Long.valueOf(jArr[i9 + i8]));
                        if (i8 == 2) {
                            i3 = 0;
                        } else {
                            i3 = 6;
                        }
                        i7.addView(view, n6f.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i8++;
                        i6 = 3;
                    }
                }
                this.Q1.addView(i7, n6f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                l61 l61Var = new l61(k0cVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                gp2 gp2Var2 = new gp2(2131231985, 0);
                gp2Var2.s = bm.M(f);
                spannableStringBuilder3.setSpan(gp2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) wi6.M0(2131744724, null));
                l61Var.i(spannableStringBuilder3, false, true);
                l61Var.setOnClickListener(new yu4(this, editTextBoldCursor, i, n48Var, iArr, context, k0cVar, y0Var));
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(l61Var, n6f.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i10 = this.s0;
                viewGroup.addView(frameLayout, n6f.f(-2.0f, -1, 87, i10, 0, i10, 0));
                bi9 bi9Var = this.j1;
                int i11 = this.s0;
                bi9Var.setPadding(i11, 0, i11, bm.M(68.0f));
                this.T1.O(false);
                return;
            }
        }
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new ys8(this, (byte) 24), this.H0);
        this.T1 = jmcVar;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131744719, null);
    }

    @Override
    public final boolean R(float f, float f2) {
        rf0 rf0Var = this.O1;
        if (f >= rf0Var.getX() && f <= rf0Var.getX() + rf0Var.getWidth() && f2 >= rf0Var.getY() && f2 <= rf0Var.getY() + rf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    public final void U0() {
        boolean z;
        float f;
        if (this.R1 && !this.I && !this.d) {
            z = true;
        } else {
            z = false;
        }
        if (this.S1 != z) {
            this.S1 = z;
            rf0 rf0Var = this.O1;
            if (rf0Var != null) {
                rf0Var.setEnabled(z);
                rf0Var.setClickable(z);
                ViewPropertyAnimator animate = rf0Var.animate();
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
                vu8.t(scaleY, f3, 180L);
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
        this.R1 = false;
        U0();
    }

    @Override
    public final void i0() {
        this.R1 = true;
        U0();
    }
}
