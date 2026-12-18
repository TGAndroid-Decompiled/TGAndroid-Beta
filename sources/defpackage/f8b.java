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
public final class f8b extends k01 {
    public static final int X1 = 0;
    public final cg0 R1;
    public final LinearLayout S1;
    public final LinearLayout T1;
    public boolean U1;
    public boolean V1;
    public ksc W1;

    public f8b(final Context context, final int i, final f6c f6cVar, final x0 x0Var) {
        super(1, f6cVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.t1 = 0.2f;
        this.R0 = true;
        this.S0 = true;
        cg0 cg0Var = new cg0(context, i, kk.b, f6cVar);
        this.R1 = cg0Var;
        cg0Var.setScaleX(0.6f);
        cg0Var.setScaleY(0.6f);
        cg0Var.setAlpha(0.0f);
        this.c.addView(cg0Var, 0, zdf.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        nkf.a(cg0Var);
        cg0Var.setOnClickListener(new b00(context, f6cVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = ep7.s1(i).t5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231066);
        linearLayout.addView(imageView, zdf.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = j6c.d5;
        TextView b = ymf.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131744762, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) on6.M0(2131744761, null));
        spannableStringBuilder.setSpan(new el6(f6cVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, zdf.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = ymf.b(context, 14.0f, i4, false, null);
        le9.q(b2, 17, null, 2131744763);
        linearLayout.addView(b2, zdf.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = ymf.b(context, 14.0f, j6c.F6, true, null);
        b3.setText(on6.M0(2131744765, null));
        linearLayout2.addView(b3, zdf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        q1c q1cVar = new q1c(context, f6cVar);
        linearLayout2.addView(q1cVar, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        q1cVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        q1cVar.addView(tableRow2);
        ou ouVar = new ou(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, f6cVar, q1cVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) ouVar.i(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ouVar.i(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ouVar.i(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ouVar.i(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ouVar.i(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ouVar.i(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ouVar.i(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = ymf.b(context, 14.0f, j6c.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        mq2 mq2Var = new mq2(2131231066, 0);
        mq2Var.d = false;
        mq2Var.L = 0.8f;
        mq2Var.M = 0.8f;
        spannableStringBuilder2.setSpan(mq2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(cm.L2(on6.M0(2131744764, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, zdf.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, zdf.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(cm.M(42.0f), cm.M(0.0f), cm.M(42.0f), cm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final l98 l98Var = new l98(context, f6cVar);
        l98Var.setForceForceUseCenter(true);
        l98Var.setText(on6.M0(2131744766, null));
        l98Var.setLeftPadding(cm.M(36.0f));
        m7c.X(editTextBoldCursor, j6c.A6, f6cVar);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = cm.M(16.0f);
        editTextBoldCursor.setPadding(cm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        m7c.C(editTextBoldCursor, j6c.fg, f6cVar);
        m7c.l(editTextBoldCursor, 36, j6c.gg, f6cVar);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new ov0(l98Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, zdf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, zdf.p(-1, -2, 1.0f, 119));
        l98Var.e(editTextBoldCursor);
        l98Var.addView(linearLayout4, zdf.e(-1, -2, 48));
        linearLayout3.addView(l98Var, zdf.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.u6, null);
        l98Var.addView(textView, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(fhb.S0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        yj0.h();
        sb.append(yj0.f("USD", 2, (long) ((j / 1.0E9d) * ep7.s1(i).q4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        l98Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new e8b(i, editTextBoldCursor, l98Var, iArr, textView));
        q qVar = new q(context, f6cVar, editTextBoldCursor);
        long[] jArr = ep7.s1(i).a4;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout k = le9.k(context, 0);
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
                        k.addView(view, zdf.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.T1.addView(k, zdf.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                f71 f71Var = new f71(f6cVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                mq2 mq2Var2 = new mq2(2131231985, 0);
                mq2Var2.s = cm.M(f);
                spannableStringBuilder3.setSpan(mq2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) on6.M0(2131744767, null));
                f71Var.i(spannableStringBuilder3, false, true);
                f71Var.setOnClickListener(new View.OnClickListener() {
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
                            int i10 = (parseDouble > (ep7.s1(i9).q4.X2.f() / 1.0E9d) ? 1 : (parseDouble == (ep7.s1(i9).q4.X2.f() / 1.0E9d) ? 0 : -1));
                            l98 l98Var2 = l98Var;
                            int[] iArr2 = iArr;
                            if (i10 > 0) {
                                editTextBoldCursor2.setText(Double.toString(ep7.s1(i9).q4.X2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i11 = -iArr2[0];
                                iArr2[0] = i11;
                                cm.D3(i11, l98Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < ep7.s1(i9).q4.W2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(ep7.s1(i9).q4.W2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                cm.D3(i12, l98Var2, null);
                            } else if (afb.v(i9, true).f.toDouble() < parseDouble) {
                                new b0c(context, f6cVar, jk.j((long) (parseDouble * 1.0E9d), kk.b), new vc((byte) 10));
                            } else {
                                x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                f8b.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(f71Var, zdf.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.v0;
                viewGroup.addView(frameLayout, zdf.f(-2.0f, -1, 87, i9, 0, i9, 0));
                bn9 bn9Var = this.m1;
                int i10 = this.v0;
                bn9Var.setPadding(i10, 0, i10, cm.M(68.0f));
                this.W1.O(false);
                return;
            }
        }
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, false, new zx8(this, (byte) 24), this.K0);
        this.W1 = kscVar;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131744762, null);
    }

    @Override
    public final boolean P(float f, float f2) {
        cg0 cg0Var = this.R1;
        if (f >= cg0Var.getX() && f <= cg0Var.getX() + cg0Var.getWidth() && f2 >= cg0Var.getY() && f2 <= cg0Var.getY() + cg0Var.getHeight()) {
            return false;
        }
        return super.P(f, f2);
    }

    public final void T0() {
        boolean z;
        float f;
        if (this.U1 && !this.L && !this.d) {
            z = true;
        } else {
            z = false;
        }
        if (this.V1 != z) {
            this.V1 = z;
            cg0 cg0Var = this.R1;
            if (cg0Var != null) {
                cg0Var.setEnabled(z);
                cg0Var.setClickable(z);
                ViewPropertyAnimator animate = cg0Var.animate();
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
                wz8.t(scaleY, f3, 180L);
            }
        }
    }

    @Override
    public final void Z(float f) {
        super.Z(f);
        T0();
    }

    @Override
    public final void f0() {
        this.U1 = false;
        T0();
    }

    @Override
    public final void h0() {
        this.U1 = true;
        T0();
    }
}
