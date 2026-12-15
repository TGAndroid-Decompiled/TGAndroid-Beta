package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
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
public final class k0b extends wz0 {
    public static final int U1 = 0;
    public final rf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public tjc T1;

    public k0b(final Context context, final int i, final ayb aybVar, final y0 y0Var) {
        super(1, aybVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        rf0 rf0Var = new rf0(context, i, jk.b, aybVar);
        this.O1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        this.c.addView(rf0Var, 0, j3f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        t9f.a(rf0Var);
        rf0Var.setOnClickListener(new vz(context, aybVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = mj7.s1(i).q5;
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
        linearLayout.addView(imageView, j3f.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = eyb.d5;
        TextView b = mbf.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131744798, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ii6.M0(2131744797, null));
        spannableStringBuilder.setSpan(new yf6(aybVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, j3f.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = mbf.b(context, 14.0f, i4, false, null);
        qs9.p(b2, 17, null, 2131744799);
        linearLayout.addView(b2, j3f.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = mbf.b(context, 14.0f, eyb.F6, true, null);
        b3.setText(ii6.M0(2131744801, null));
        linearLayout2.addView(b3, j3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        mtb mtbVar = new mtb(context, aybVar);
        linearLayout2.addView(mtbVar, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        mtbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        mtbVar.addView(tableRow2);
        mu muVar = new mu(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, aybVar, mtbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) muVar.f(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) muVar.f(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) muVar.f(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = mbf.b(context, 14.0f, eyb.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        ip2 ip2Var = new ip2(2131231066, 0);
        ip2Var.d = false;
        ip2Var.I = 0.8f;
        ip2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(ip2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(bm.L2(ii6.M0(2131744800, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, j3f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, j3f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(bm.M(42.0f), bm.M(0.0f), bm.M(42.0f), bm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final y28 y28Var = new y28(context, aybVar);
        y28Var.setForceForceUseCenter(true);
        y28Var.setText(ii6.M0(2131744802, null));
        y28Var.setLeftPadding(bm.M(36.0f));
        gzb.X(editTextBoldCursor, eyb.A6, aybVar);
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
        gzb.C(editTextBoldCursor, eyb.fg, aybVar);
        gzb.l(editTextBoldCursor, 36, eyb.gg, aybVar);
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new av0(y28Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, j3f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, j3f.p(-1, -2, 1.0f, 119));
        y28Var.e(editTextBoldCursor);
        y28Var.addView(linearLayout4, j3f.e(-1, -2, 48));
        linearLayout3.addView(y28Var, j3f.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        gzb.X(textView, eyb.u6, null);
        y28Var.addView(textView, j3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(k9b.L0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        mj0.h();
        sb.append(mj0.f("USD", 2, (long) ((j / 1.0E9d) * mj7.s1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        y28Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new j0b(i, editTextBoldCursor, y28Var, iArr, textView));
        r rVar = new r(context, aybVar, editTextBoldCursor);
        long[] jArr = mj7.s1(i).X3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout i7 = qs9.i(context, 0);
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
                        i7.addView(view, j3f.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i8++;
                        i6 = 3;
                    }
                }
                this.Q1.addView(i7, j3f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                o61 o61Var = new o61(aybVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                ip2 ip2Var2 = new ip2(2131231981, 0);
                ip2Var2.s = bm.M(f);
                spannableStringBuilder3.setSpan(ip2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) ii6.M0(2131744803, null));
                o61Var.i(spannableStringBuilder3, false, true);
                o61Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        double parseDouble;
                        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                        Editable text = editTextBoldCursor2.getText();
                        try {
                            if (TextUtils.isEmpty(text)) {
                                parseDouble = 0.0d;
                            } else {
                                parseDouble = Double.parseDouble(text.toString());
                            }
                            int i10 = i;
                            int i11 = (parseDouble > (mj7.s1(i10).n4.W2.f() / 1.0E9d) ? 1 : (parseDouble == (mj7.s1(i10).n4.W2.f() / 1.0E9d) ? 0 : -1));
                            y28 y28Var2 = y28Var;
                            int[] iArr2 = iArr;
                            if (i11 > 0) {
                                editTextBoldCursor2.setText(Double.toString(mj7.s1(i10).n4.W2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                bm.D3(i12, y28Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < mj7.s1(i10).n4.V2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(mj7.s1(i10).n4.V2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i13 = -iArr2[0];
                                iArr2[0] = i13;
                                bm.D3(i13, y28Var2, null);
                            } else if (e7b.v(i10, true).f.toDouble() < parseDouble) {
                                new xrb(context, aybVar, ik.j((long) (parseDouble * 1.0E9d), jk.b), new vc((byte) 10));
                            } else {
                                y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                k0b.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(o61Var, j3f.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i10 = this.s0;
                viewGroup.addView(frameLayout, j3f.f(-2.0f, -1, 87, i10, 0, i10, 0));
                eg9 eg9Var = this.j1;
                int i11 = this.s0;
                eg9Var.setPadding(i11, 0, i11, bm.M(68.0f));
                this.T1.O(false);
                return;
            }
        }
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, false, new gr8(this, (byte) 24), this.H0);
        this.T1 = tjcVar;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ii6.M0(2131744798, null);
    }

    @Override
    public final boolean R(float f, float f2) {
        rf0 rf0Var = this.O1;
        if (f >= rf0Var.getX() && f <= rf0Var.getX() + rf0Var.getWidth() && f2 >= rf0Var.getY() && f2 <= rf0Var.getY() + rf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    public final void T0() {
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
                dt8.t(scaleY, f3, 180L);
            }
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    @Override
    public final void g0() {
        this.R1 = false;
        T0();
    }

    @Override
    public final void i0() {
        this.R1 = true;
        T0();
    }
}
