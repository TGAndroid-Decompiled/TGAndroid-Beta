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
public final class rva extends zy0 {
    public static final int U1 = 0;
    public final se0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public qec T1;

    public rva(final Context context, final int i, final atb atbVar, final y0 y0Var) {
        super(1, atbVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        se0 se0Var = new se0(context, i, oj.b, atbVar);
        this.O1 = se0Var;
        se0Var.setScaleX(0.6f);
        se0Var.setScaleY(0.6f);
        se0Var.setAlpha(0.0f);
        this.c.addView(se0Var, 0, vxe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        g4f.a(se0Var);
        se0Var.setOnClickListener(new wy(context, atbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = fg7.s1(i).m5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231066);
        linearLayout.addView(imageView, vxe.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = etb.j5;
        TextView b = v5f.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131744882, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ue6.M0(2131744881, null));
        spannableStringBuilder.setSpan(new kc6(atbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, vxe.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = v5f.b(context, 14.0f, i4, false, null);
        nm9.p(b2, 17, null, 2131744883);
        linearLayout.addView(b2, vxe.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = v5f.b(context, 14.0f, etb.L6, true, null);
        b3.setText(ue6.M0(2131744885, null));
        linearLayout2.addView(b3, vxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        lob lobVar = new lob(context, atbVar);
        linearLayout2.addView(lobVar, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        lobVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        lobVar.addView(tableRow2);
        nt ntVar = new nt(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, atbVar, lobVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) ntVar.g(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ntVar.g(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ntVar.g(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ntVar.g(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ntVar.g(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ntVar.g(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ntVar.g(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = v5f.b(context, 14.0f, etb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        zn2 zn2Var = new zn2(2131231066, 0);
        zn2Var.d = false;
        zn2Var.I = 0.8f;
        zn2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(zn2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(gl.J2(ue6.M0(2131744884, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, vxe.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, vxe.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(gl.M(42.0f), gl.M(0.0f), gl.M(42.0f), gl.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final sy7 sy7Var = new sy7(context, atbVar);
        sy7Var.setForceForceUseCenter(true);
        sy7Var.setText(ue6.M0(2131744886, null));
        sy7Var.setLeftPadding(gl.M(36.0f));
        cub.X(editTextBoldCursor, etb.G6, atbVar);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = gl.M(16.0f);
        editTextBoldCursor.setPadding(gl.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        cub.C(editTextBoldCursor, etb.lg, atbVar);
        cub.l(editTextBoldCursor, 36, etb.mg, atbVar);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new du0(sy7Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, vxe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, vxe.p(-1, -2, 1.0f, 119));
        sy7Var.e(editTextBoldCursor);
        sy7Var.addView(linearLayout4, vxe.e(-1, -2, 48));
        linearLayout3.addView(sy7Var, vxe.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        cub.X(textView, etb.A6, null);
        sy7Var.addView(textView, vxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(m4b.K0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        ni0.h();
        sb.append(ni0.f("USD", 2, (long) ((j / 1.0E9d) * fg7.s1(i).l4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        sy7Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new qva(i, editTextBoldCursor, sy7Var, iArr, textView));
        r rVar = new r(context, atbVar, editTextBoldCursor);
        long[] jArr = fg7.s1(i).V3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout i7 = nm9.i(context, 0);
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
                        i7.addView(view, vxe.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i8++;
                        i6 = 3;
                    }
                }
                this.Q1.addView(i7, vxe.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                o51 o51Var = new o51(atbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                zn2 zn2Var2 = new zn2(2131231979, 0);
                zn2Var2.s = gl.M(f);
                spannableStringBuilder3.setSpan(zn2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) ue6.M0(2131744887, null));
                o51Var.i(spannableStringBuilder3, false, true);
                o51Var.setOnClickListener(new View.OnClickListener() {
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
                            int i11 = (parseDouble > (fg7.s1(i10).l4.W2.f() / 1.0E9d) ? 1 : (parseDouble == (fg7.s1(i10).l4.W2.f() / 1.0E9d) ? 0 : -1));
                            sy7 sy7Var2 = sy7Var;
                            int[] iArr2 = iArr;
                            if (i11 > 0) {
                                editTextBoldCursor2.setText(Double.toString(fg7.s1(i10).l4.W2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                gl.B3(i12, sy7Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < fg7.s1(i10).l4.V2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(fg7.s1(i10).l4.V2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i13 = -iArr2[0];
                                iArr2[0] = i13;
                                gl.B3(i13, sy7Var2, null);
                            } else if (j2b.v(i10, true).f.toDouble() < parseDouble) {
                                new vmb(context, atbVar, nj.j((long) (parseDouble * 1.0E9d), oj.b), new jc((byte) 10));
                            } else {
                                y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                rva.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(o51Var, vxe.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i10 = this.s0;
                viewGroup.addView(frameLayout, vxe.f(-2.0f, -1, 87, i10, 0, i10, 0));
                ub9 ub9Var = this.j1;
                int i11 = this.s0;
                ub9Var.setPadding(i11, 0, i11, gl.M(68.0f));
                this.T1.O(false);
                return;
            }
        }
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, false, new cn8(this, (byte) 23), this.H0);
        this.T1 = qecVar;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131744882, null);
    }

    @Override
    public final boolean R(float f, float f2) {
        se0 se0Var = this.O1;
        if (f >= se0Var.getX() && f <= se0Var.getX() + se0Var.getWidth() && f2 >= se0Var.getY() && f2 <= se0Var.getY() + se0Var.getHeight()) {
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
            se0 se0Var = this.O1;
            if (se0Var != null) {
                se0Var.setEnabled(z);
                se0Var.setClickable(z);
                ViewPropertyAnimator animate = se0Var.animate();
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
                zo8.s(scaleY, f3, 180L);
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
