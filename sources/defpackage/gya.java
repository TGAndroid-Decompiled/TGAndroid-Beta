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
public final class gya extends rz0 {
    public static final int U1 = 0;
    public final lf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public hhc T1;

    public gya(final Context context, final int i, final nvb nvbVar, final y0 y0Var) {
        super(1, nvbVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        lf0 lf0Var = new lf0(context, i, dk.b, nvbVar);
        this.O1 = lf0Var;
        lf0Var.setScaleX(0.6f);
        lf0Var.setScaleY(0.6f);
        lf0Var.setAlpha(0.0f);
        this.c.addView(lf0Var, 0, n0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        b7f.a(lf0Var);
        lf0Var.setOnClickListener(new pz(context, nvbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = qh7.s1(i).q5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231066);
        linearLayout.addView(imageView, n0f.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = svb.j5;
        TextView b = s8f.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131744837, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) fg6.M0(2131744836, null));
        spannableStringBuilder.setSpan(new vd6(nvbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, n0f.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = s8f.b(context, 14.0f, i4, false, null);
        to9.q(b2, 17, null, 2131744838);
        linearLayout.addView(b2, n0f.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = s8f.b(context, 14.0f, svb.L6, true, null);
        b3.setText(fg6.M0(2131744840, null));
        linearLayout2.addView(b3, n0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        zqb zqbVar = new zqb(context, nvbVar);
        linearLayout2.addView(zqbVar, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        zqbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        zqbVar.addView(tableRow2);
        gu guVar = new gu(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, nvbVar, zqbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) guVar.f(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) guVar.f(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) guVar.f(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) guVar.f(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) guVar.f(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) guVar.f(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) guVar.f(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = s8f.b(context, 14.0f, svb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        ro2 ro2Var = new ro2(2131231066, 0);
        ro2Var.d = false;
        ro2Var.I = 0.8f;
        ro2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(ro2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(ul.K2(fg6.M0(2131744839, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, n0f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, n0f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(ul.M(42.0f), ul.M(0.0f), ul.M(42.0f), ul.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final x08 x08Var = new x08(context, nvbVar);
        x08Var.setForceForceUseCenter(true);
        x08Var.setText(fg6.M0(2131744841, null));
        x08Var.setLeftPadding(ul.M(36.0f));
        qwb.X(editTextBoldCursor, svb.G6, nvbVar);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = ul.M(16.0f);
        editTextBoldCursor.setPadding(ul.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        qwb.C(editTextBoldCursor, svb.lg, nvbVar);
        qwb.l(editTextBoldCursor, 36, svb.mg, nvbVar);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new vu0(x08Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, n0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, n0f.p(-1, -2, 1.0f, 119));
        x08Var.e(editTextBoldCursor);
        x08Var.addView(linearLayout4, n0f.e(-1, -2, 48));
        linearLayout3.addView(x08Var, n0f.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.A6, null);
        x08Var.addView(textView, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(c7b.K0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        gj0.h();
        sb.append(gj0.f("USD", 2, (long) ((j / 1.0E9d) * qh7.s1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        x08Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new fya(i, editTextBoldCursor, x08Var, iArr, textView));
        r rVar = new r(context, nvbVar, editTextBoldCursor);
        long[] jArr = qh7.s1(i).X3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = to9.j(context, 0);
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
                        j2.addView(view, n0f.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.Q1.addView(j2, n0f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                g61 g61Var = new g61(nvbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                ro2 ro2Var2 = new ro2(2131231979, 0);
                ro2Var2.s = ul.M(f);
                spannableStringBuilder3.setSpan(ro2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131744842, null));
                g61Var.i(spannableStringBuilder3, false, true);
                g61Var.setOnClickListener(new View.OnClickListener() {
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
                            int i10 = (parseDouble > (qh7.s1(i9).n4.Y2.f() / 1.0E9d) ? 1 : (parseDouble == (qh7.s1(i9).n4.Y2.f() / 1.0E9d) ? 0 : -1));
                            x08 x08Var2 = x08Var;
                            int[] iArr2 = iArr;
                            if (i10 > 0) {
                                editTextBoldCursor2.setText(Double.toString(qh7.s1(i9).n4.Y2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i11 = -iArr2[0];
                                iArr2[0] = i11;
                                ul.C3(i11, x08Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < qh7.s1(i9).n4.X2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(qh7.s1(i9).n4.X2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                ul.C3(i12, x08Var2, null);
                            } else if (x4b.v(i9, true).f.toDouble() < parseDouble) {
                                new jpb(context, nvbVar, ck.j((long) (parseDouble * 1.0E9d), dk.b), new uc((byte) 10));
                            } else {
                                y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                gya.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(g61Var, n0f.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.s0;
                viewGroup.addView(frameLayout, n0f.f(-2.0f, -1, 87, i9, 0, i9, 0));
                ce9 ce9Var = this.j1;
                int i10 = this.s0;
                ce9Var.setPadding(i10, 0, i10, ul.M(68.0f));
                this.T1.O(false);
                return;
            }
        }
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, false, new hp8(this, (byte) 24), this.H0);
        this.T1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131744837, null);
    }

    @Override
    public final boolean R(float f, float f2) {
        lf0 lf0Var = this.O1;
        if (f >= lf0Var.getX() && f <= lf0Var.getX() + lf0Var.getWidth() && f2 >= lf0Var.getY() && f2 <= lf0Var.getY() + lf0Var.getHeight()) {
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
            lf0 lf0Var = this.O1;
            if (lf0Var != null) {
                lf0Var.setEnabled(z);
                lf0Var.setClickable(z);
                ViewPropertyAnimator animate = lf0Var.animate();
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
                er8.s(scaleY, f3, 180L);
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
