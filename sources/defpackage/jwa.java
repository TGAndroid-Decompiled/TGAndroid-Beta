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
public final class jwa extends lz0 {
    public static final int U1 = 0;
    public final ff0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public kfc T1;

    public jwa(final Context context, final int i, final rtb rtbVar, final y0 y0Var) {
        super(1, rtbVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        ff0 ff0Var = new ff0(context, i, wj.b, rtbVar);
        this.O1 = ff0Var;
        ff0Var.setScaleX(0.6f);
        ff0Var.setScaleY(0.6f);
        ff0Var.setAlpha(0.0f);
        this.c.addView(ff0Var, 0, sye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        d5f.a(ff0Var);
        ff0Var.setOnClickListener(new jz(context, rtbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = yg7.s1(i).m5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231066);
        linearLayout.addView(imageView, sye.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = wtb.j5;
        TextView b = t6f.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131744881, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) of6.M0(2131744880, null));
        spannableStringBuilder.setSpan(new ed6(rtbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, sye.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = t6f.b(context, 14.0f, i4, false, null);
        cn9.q(b2, 17, null, 2131744882);
        linearLayout.addView(b2, sye.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = t6f.b(context, 14.0f, wtb.L6, true, null);
        b3.setText(of6.M0(2131744884, null));
        linearLayout2.addView(b3, sye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        dpb dpbVar = new dpb(context, rtbVar);
        linearLayout2.addView(dpbVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        dpbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        dpbVar.addView(tableRow2);
        au auVar = new au(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, rtbVar, dpbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) auVar.g(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) auVar.g(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) auVar.g(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) auVar.g(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) auVar.g(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) auVar.g(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) auVar.g(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = t6f.b(context, 14.0f, wtb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        mo2 mo2Var = new mo2(2131231066, 0);
        mo2Var.d = false;
        mo2Var.I = 0.8f;
        mo2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(mo2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(ol.J2(of6.M0(2131744883, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, sye.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, sye.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(ol.M(42.0f), ol.M(0.0f), ol.M(42.0f), ol.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final hz7 hz7Var = new hz7(context, rtbVar);
        hz7Var.setForceForceUseCenter(true);
        hz7Var.setText(of6.M0(2131744885, null));
        hz7Var.setLeftPadding(ol.M(36.0f));
        uub.X(editTextBoldCursor, wtb.G6, rtbVar);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = ol.M(16.0f);
        editTextBoldCursor.setPadding(ol.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        uub.C(editTextBoldCursor, wtb.lg, rtbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, rtbVar);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new pu0(hz7Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, sye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, sye.p(-1, -2, 1.0f, 119));
        hz7Var.e(editTextBoldCursor);
        hz7Var.addView(linearLayout4, sye.e(-1, -2, 48));
        linearLayout3.addView(hz7Var, sye.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.A6, null);
        hz7Var.addView(textView, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(e5b.K0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        aj0.h();
        sb.append(aj0.f("USD", 2, (long) ((j / 1.0E9d) * yg7.s1(i).l4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        hz7Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new iwa(i, editTextBoldCursor, hz7Var, iArr, textView));
        r rVar = new r(context, rtbVar, editTextBoldCursor);
        long[] jArr = yg7.s1(i).V3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = cn9.j(context, 0);
                int i7 = 0;
                float f2 = f;
                while (true) {
                    int i8 = i5 * 3;
                    if (i7 < Math.min(i6, jArr.length - i8)) {
                        View view = (View) rVar.a(Long.valueOf(jArr[i8 + i7]));
                        if (i7 == 2) {
                            i3 = 0;
                        } else {
                            i3 = 6;
                        }
                        j2.addView(view, sye.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.Q1.addView(j2, sye.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                a61 a61Var = new a61(rtbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                mo2 mo2Var2 = new mo2(2131231979, 0);
                mo2Var2.s = ol.M(f);
                spannableStringBuilder3.setSpan(mo2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) of6.M0(2131744886, null));
                a61Var.i(spannableStringBuilder3, false, true);
                a61Var.setOnClickListener(new View.OnClickListener() {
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
                            int i9 = i;
                            int i10 = (parseDouble > (yg7.s1(i9).l4.X2.f() / 1.0E9d) ? 1 : (parseDouble == (yg7.s1(i9).l4.X2.f() / 1.0E9d) ? 0 : -1));
                            hz7 hz7Var2 = hz7Var;
                            int[] iArr2 = iArr;
                            if (i10 > 0) {
                                editTextBoldCursor2.setText(Double.toString(yg7.s1(i9).l4.X2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i11 = -iArr2[0];
                                iArr2[0] = i11;
                                ol.B3(i11, hz7Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < yg7.s1(i9).l4.W2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(yg7.s1(i9).l4.W2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                ol.B3(i12, hz7Var2, null);
                            } else if (b3b.v(i9, true).f.toDouble() < parseDouble) {
                                new nnb(context, rtbVar, vj.j((long) (parseDouble * 1.0E9d), wj.b), new rc((byte) 10));
                            } else {
                                y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                jwa.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(a61Var, sye.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.s0;
                viewGroup.addView(frameLayout, sye.f(-2.0f, -1, 87, i9, 0, i9, 0));
                lc9 lc9Var = this.j1;
                int i10 = this.s0;
                lc9Var.setPadding(i10, 0, i10, ol.M(68.0f));
                this.T1.O(false);
                return;
            }
        }
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, false, new qn8(this, (byte) 23), this.H0);
        this.T1 = kfcVar;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131744881, null);
    }

    @Override
    public final boolean R(float f, float f2) {
        ff0 ff0Var = this.O1;
        if (f >= ff0Var.getX() && f <= ff0Var.getX() + ff0Var.getWidth() && f2 >= ff0Var.getY() && f2 <= ff0Var.getY() + ff0Var.getHeight()) {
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
            ff0 ff0Var = this.O1;
            if (ff0Var != null) {
                ff0Var.setEnabled(z);
                ff0Var.setClickable(z);
                ViewPropertyAnimator animate = ff0Var.animate();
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
                np8.s(scaleY, f3, 180L);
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
