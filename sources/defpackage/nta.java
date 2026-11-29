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
public final class nta extends nz0 {
    public static final int Y1 = 0;
    public final if0 S1;
    public final LinearLayout T1;
    public final LinearLayout U1;
    public boolean V1;
    public boolean W1;
    public ncc X1;

    public nta(final Context context, final int i, final wqb wqbVar, final y0 y0Var) {
        super(1, wqbVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.u1 = 0.2f;
        this.Q0 = true;
        this.R0 = true;
        if0 if0Var = new if0(context, i, pk.b, wqbVar);
        this.S1 = if0Var;
        if0Var.setScaleX(0.6f);
        if0Var.setScaleY(0.6f);
        if0Var.setAlpha(0.0f);
        this.c.addView(if0Var, 0, dve.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        s1f.a(if0Var);
        if0Var.setOnClickListener(new kz(context, wqbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = ye7.t1(i).n5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231064);
        linearLayout.addView(imageView, dve.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = brb.j5;
        TextView b = k3f.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131744863, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) nd6.M0(2131744862, null));
        spannableStringBuilder.setSpan(new eb6(wqbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, dve.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = k3f.b(context, 14.0f, i4, false, null);
        mk9.q(b2, 17, null, 2131744864);
        linearLayout.addView(b2, dve.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = k3f.b(context, 14.0f, brb.L6, true, null);
        b3.setText(nd6.M0(2131744866, null));
        linearLayout2.addView(b3, dve.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        hmb hmbVar = new hmb(context, wqbVar);
        linearLayout2.addView(hmbVar, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        hmbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        hmbVar.addView(tableRow2);
        ou ouVar = new ou(context, new int[]{2131231059, 2131231060, 2131231061, 2131231062, 2131231063, 2131231064, 2131231064}, wqbVar, hmbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) ouVar.i(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ouVar.i(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ouVar.i(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) ouVar.i(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ouVar.i(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ouVar.i(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) ouVar.i(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = k3f.b(context, 14.0f, brb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        do2 do2Var = new do2(2131231064, 0);
        do2Var.d = false;
        do2Var.I = 0.8f;
        do2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(do2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(hm.I2(nd6.M0(2131744865, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, dve.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, dve.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.U1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(hm.L(42.0f), hm.L(0.0f), hm.L(42.0f), hm.L(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final qw7 qw7Var = new qw7(context, wqbVar);
        qw7Var.setForceForceUseCenter(true);
        qw7Var.setText(nd6.M0(2131744867, null));
        qw7Var.setLeftPadding(hm.L(36.0f));
        asb.X(editTextBoldCursor, brb.G6, wqbVar);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int L = hm.L(16.0f);
        editTextBoldCursor.setPadding(hm.L(6.0f), L, L, L);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        asb.C(editTextBoldCursor, brb.lg, wqbVar);
        asb.l(editTextBoldCursor, 36, brb.mg, wqbVar);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new ru0(qw7Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231057);
        linearLayout4.addView(imageView2, dve.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, dve.p(-1, -2, 1.0f, 119));
        qw7Var.e(editTextBoldCursor);
        qw7Var.addView(linearLayout4, dve.e(-1, -2, 48));
        linearLayout3.addView(qw7Var, dve.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.A6, null);
        qw7Var.addView(textView, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(h2b.K0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        dj0.h();
        sb.append(dj0.f("USD", 2, (long) ((j / 1.0E9d) * ye7.t1(i).m4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        qw7Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new mta(i, editTextBoldCursor, qw7Var, iArr, textView));
        r rVar = new r(context, wqbVar, editTextBoldCursor);
        long[] jArr = ye7.t1(i).V3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = mk9.j(context, 0);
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
                        j2.addView(view, dve.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.U1.addView(j2, dve.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                c61 c61Var = new c61(wqbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                do2 do2Var2 = new do2(2131231977, 0);
                do2Var2.s = hm.L(f);
                spannableStringBuilder3.setSpan(do2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) nd6.M0(2131744868, null));
                c61Var.i(spannableStringBuilder3, false, true);
                c61Var.setOnClickListener(new View.OnClickListener() {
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
                            int i10 = (parseDouble > (ye7.t1(i9).m4.V2.f() / 1.0E9d) ? 1 : (parseDouble == (ye7.t1(i9).m4.V2.f() / 1.0E9d) ? 0 : -1));
                            qw7 qw7Var2 = qw7Var;
                            int[] iArr2 = iArr;
                            if (i10 > 0) {
                                editTextBoldCursor2.setText(Double.toString(ye7.t1(i9).m4.V2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i11 = -iArr2[0];
                                iArr2[0] = i11;
                                hm.A3(i11, qw7Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < ye7.t1(i9).m4.U2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(ye7.t1(i9).m4.U2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                hm.A3(i12, qw7Var2, null);
                            } else if (e0b.v(i9, true).f.toDouble() < parseDouble) {
                                new skb(context, wqbVar, ok.j((long) (parseDouble * 1.0E9d), pk.b), new kd((byte) 10));
                            } else {
                                y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                nta.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(c61Var, dve.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.u0;
                viewGroup.addView(frameLayout, dve.f(-2.0f, -1, 87, i9, 0, i9, 0));
                u99 u99Var = this.n1;
                int i10 = this.u0;
                u99Var.setPadding(i10, 0, i10, hm.L(68.0f));
                this.X1.O(false);
                return;
            }
        }
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, false, new tl8(this, (byte) 22), this.J0);
        this.X1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131744863, null);
    }

    @Override
    public final boolean U(float f, float f2) {
        if0 if0Var = this.S1;
        if (f >= if0Var.getX() && f <= if0Var.getX() + if0Var.getWidth() && f2 >= if0Var.getY() && f2 <= if0Var.getY() + if0Var.getHeight()) {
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
            if0 if0Var = this.S1;
            if (if0Var != null) {
                if0Var.setEnabled(z);
                if0Var.setClickable(z);
                ViewPropertyAnimator animate = if0Var.animate();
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
                um8.s(scaleY, f3, 180L);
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
