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
public final class mua extends oy0 {
    public static final int Y1 = 0;
    public final ie0 S1;
    public final LinearLayout T1;
    public final LinearLayout U1;
    public boolean V1;
    public boolean W1;
    public jdc X1;

    public mua(final Context context, final int i, final trb trbVar, final y0 y0Var) {
        super(1, trbVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.u1 = 0.2f;
        this.Q0 = true;
        this.R0 = true;
        ie0 ie0Var = new ie0(context, i, pj.b, trbVar);
        this.S1 = ie0Var;
        ie0Var.setScaleX(0.6f);
        ie0Var.setScaleY(0.6f);
        ie0Var.setAlpha(0.0f);
        this.c.addView(ie0Var, 0, rwe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        c3f.a(ie0Var);
        ie0Var.setOnClickListener(new ky(context, trbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = ef7.s1(i).m5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231066);
        linearLayout.addView(imageView, rwe.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = xrb.j5;
        TextView b = r4f.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131744887, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) xd6.M0(2131744886, null));
        spannableStringBuilder.setSpan(new nb6(trbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, rwe.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = r4f.b(context, 14.0f, i4, false, null);
        jl9.p(b2, 17, null, 2131744888);
        linearLayout.addView(b2, rwe.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = r4f.b(context, 14.0f, xrb.L6, true, null);
        b3.setText(xd6.M0(2131744890, null));
        linearLayout2.addView(b3, rwe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        fnb fnbVar = new fnb(context, trbVar);
        linearLayout2.addView(fnbVar, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        fnbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        fnbVar.addView(tableRow2);
        ot otVar = new ot(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, trbVar, fnbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) otVar.g(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) otVar.g(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) otVar.g(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) otVar.g(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) otVar.g(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) otVar.g(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) otVar.g(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = r4f.b(context, 14.0f, xrb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        gn2 gn2Var = new gn2(2131231066, 0);
        gn2Var.d = false;
        gn2Var.I = 0.8f;
        gn2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(gn2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(hl.J2(xd6.M0(2131744889, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, rwe.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, rwe.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.U1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(hl.M(42.0f), hl.M(0.0f), hl.M(42.0f), hl.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final nx7 nx7Var = new nx7(context, trbVar);
        nx7Var.setForceForceUseCenter(true);
        nx7Var.setText(xd6.M0(2131744891, null));
        nx7Var.setLeftPadding(hl.M(36.0f));
        vsb.X(editTextBoldCursor, xrb.G6, trbVar);
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = hl.M(16.0f);
        editTextBoldCursor.setPadding(hl.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        vsb.C(editTextBoldCursor, xrb.lg, trbVar);
        vsb.l(editTextBoldCursor, 36, xrb.mg, trbVar);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(nx7Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, rwe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, rwe.p(-1, -2, 1.0f, 119));
        nx7Var.e(editTextBoldCursor);
        nx7Var.addView(linearLayout4, rwe.e(-1, -2, 48));
        linearLayout3.addView(nx7Var, rwe.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        vsb.X(textView, xrb.A6, null);
        nx7Var.addView(textView, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(h3b.J0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        di0.h();
        sb.append(di0.f("USD", 2, (long) ((j / 1.0E9d) * ef7.s1(i).l4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        nx7Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new lua(i, editTextBoldCursor, nx7Var, iArr, textView));
        r rVar = new r(context, trbVar, editTextBoldCursor);
        long[] jArr = ef7.s1(i).V3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout i7 = jl9.i(context, 0);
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
                        i7.addView(view, rwe.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i8++;
                        i6 = 3;
                    }
                }
                this.U1.addView(i7, rwe.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                d51 d51Var = new d51(trbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                gn2 gn2Var2 = new gn2(2131231979, 0);
                gn2Var2.s = hl.M(f);
                spannableStringBuilder3.setSpan(gn2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) xd6.M0(2131744892, null));
                d51Var.i(spannableStringBuilder3, false, true);
                d51Var.setOnClickListener(new View.OnClickListener() {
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
                            int i11 = (parseDouble > (ef7.s1(i10).l4.W2.f() / 1.0E9d) ? 1 : (parseDouble == (ef7.s1(i10).l4.W2.f() / 1.0E9d) ? 0 : -1));
                            nx7 nx7Var2 = nx7Var;
                            int[] iArr2 = iArr;
                            if (i11 > 0) {
                                editTextBoldCursor2.setText(Double.toString(ef7.s1(i10).l4.W2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                hl.B3(i12, nx7Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < ef7.s1(i10).l4.V2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(ef7.s1(i10).l4.V2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i13 = -iArr2[0];
                                iArr2[0] = i13;
                                hl.B3(i13, nx7Var2, null);
                            } else if (e1b.v(i10, true).f.toDouble() < parseDouble) {
                                new plb(context, trbVar, oj.j((long) (parseDouble * 1.0E9d), pj.b), new kc((byte) 10));
                            } else {
                                y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                mua.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(d51Var, rwe.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i10 = this.u0;
                viewGroup.addView(frameLayout, rwe.f(-2.0f, -1, 87, i10, 0, i10, 0));
                ra9 ra9Var = this.n1;
                int i11 = this.u0;
                ra9Var.setPadding(i11, 0, i11, hl.M(68.0f));
                this.X1.O(false);
                return;
            }
        }
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, false, new wl8(this, (byte) 23), this.J0);
        this.X1 = jdcVar;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131744887, null);
    }

    @Override
    public final boolean U(float f, float f2) {
        ie0 ie0Var = this.S1;
        if (f >= ie0Var.getX() && f <= ie0Var.getX() + ie0Var.getWidth() && f2 >= ie0Var.getY() && f2 <= ie0Var.getY() + ie0Var.getHeight()) {
            return false;
        }
        return super.U(f, f2);
    }

    public final void Z0() {
        boolean z;
        float f;
        if (this.V1 && !this.J && !this.d) {
            z = true;
        } else {
            z = false;
        }
        if (this.W1 != z) {
            this.W1 = z;
            ie0 ie0Var = this.S1;
            if (ie0Var != null) {
                ie0Var.setEnabled(z);
                ie0Var.setClickable(z);
                ViewPropertyAnimator animate = ie0Var.animate();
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
                tn8.s(scaleY, f3, 180L);
            }
        }
    }

    @Override
    public final void e0(float f) {
        super.e0(f);
        Z0();
    }

    @Override
    public final void l0() {
        this.V1 = false;
        Z0();
    }

    @Override
    public final void w() {
        this.V1 = true;
        Z0();
    }
}
