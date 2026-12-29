package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class n52 extends k22 implements ax7 {
    public sza A0;
    public float B0;
    public float C0;
    public final w61 D0;
    public boolean E0;
    public final SpannableString F0;
    public final SpannableString G0;
    public String H0;
    public boolean I0;
    public boolean J0;
    public int K0;
    public DecimalFormat L0;
    public final int M;
    public final int[] M0;
    public final k2d N;
    public boolean N0;
    public final FrameLayout O;
    public float O0;
    public final puf P;
    public boolean P0;
    public final r7 Q;
    public boolean Q0;
    public final r7 R;
    public boolean R0;
    public final ShapeDrawable S;
    public float S0;
    public final db7 T;
    public float T0;
    public to2 U;
    public float U0;
    public String V;
    public float V0;
    public byte[] W;
    public float W0;
    public float X0;
    public boolean Y0;
    public boolean Z0;
    public boolean a0;
    public boolean a1;
    public boolean b0;
    public boolean b1;
    public boolean c0;
    public tu c1;
    public Activity d0;
    public TL_wallet.walletTransaction d1;
    public int e0;
    public qsf e1;
    public final t1 f0;
    public tvf f1;
    public final LinearLayout g0;
    public boolean g1;
    public final FrameLayout h0;
    public ze h1;
    public final TextView i0;
    public boolean i1;
    public final fvf j0;
    public DecimalFormat j1;
    public final EditTextBoldCursor k0;
    public boolean k1;
    public final vo l0;
    public boolean l1;
    public final TextView m0;
    public float m1;
    public final od6 n0;
    public float n1;
    public final TextView o0;
    public float o1;
    public final TextView p0;
    public int p1;
    public final SpannableString q0;
    public float q1;
    public boolean r0;
    public boolean s0;
    public float t0;
    public ValueAnimator u0;
    public long v0;
    public boolean w0;
    public s45 x0;
    public final FrameLayout y0;
    public final FrameLayout z0;

    public n52(w22 w22Var, Context context, int i, k2d k2dVar, ule uleVar) {
        super(w22Var, uleVar, context);
        this.v0 = -1L;
        this.B0 = 1.0f;
        this.C0 = 1.0f;
        this.I0 = true;
        this.K0 = 6;
        this.M0 = new int[2];
        this.p1 = -1;
        this.M = i;
        this.N = k2dVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, euh.e(-1, -1, 55));
        r7 a = this.d.j2.y().a(31, 2131231253);
        this.Q = a;
        a.setContentDescription(fj6.M0(2131754834, null));
        a.e(2, 2131232059, fj6.M0(2131742545, null));
        a.e(3, 2131231791, fj6.M0(2131742614, null));
        a.setVisibility(8);
        r7 r7Var = new r7(context, null, 0, yle.u0(yle.A6, this.c), false, uleVar);
        this.R = r7Var;
        r7Var.setIcon(2131231253);
        r7Var.setContentDescription(fj6.M0(2131754834, null));
        int i2 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i2, this.c), 1, -1);
        wme M = ane.M(i2);
        r7Var.setBackground(d0);
        ane.j(r7Var, d0, null, M, uleVar);
        r7Var.setOnClickListener(new yf(this, uleVar, i, (byte) 5));
        puf pufVar = new puf(uleVar, context, new bz1(this, k2dVar, (byte) 18), new bz1(this, uleVar, (byte) 17));
        this.P = pufVar;
        pufVar.a(k2dVar, this.V);
        addView(pufVar, euh.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, euh.e(-1, -1, 55));
        t1 t1Var = new t1((byte) 6, context, false);
        this.f0 = t1Var;
        t1Var.setOrientation(1);
        t1Var.setClipChildren(false);
        t1Var.setClipToPadding(false);
        t1Var.setOnClickListener(new View.OnClickListener(this) {
            public final n52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n52 n52Var = this.b;
                switch (b) {
                    case 0:
                        n52Var.r0();
                        return;
                    case 1:
                        n52Var.r0();
                        return;
                    case 2:
                        n52Var.r0();
                        return;
                    case 3:
                        n52Var.w0();
                        return;
                    case 4:
                        n52Var.r0();
                        return;
                    case 5:
                        n52Var.o0();
                        return;
                    default:
                        n52Var.s0();
                        return;
                }
            }
        });
        frameLayout2.addView(t1Var, euh.e(-1, -2, 17));
        fvf fvfVar = new fvf(0, uleVar, context);
        this.j0 = fvfVar;
        fvfVar.setOnClickListener(new View.OnClickListener(this) {
            public final n52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n52 n52Var = this.b;
                switch (b) {
                    case 0:
                        n52Var.r0();
                        return;
                    case 1:
                        n52Var.r0();
                        return;
                    case 2:
                        n52Var.r0();
                        return;
                    case 3:
                        n52Var.w0();
                        return;
                    case 4:
                        n52Var.r0();
                        return;
                    case 5:
                        n52Var.o0();
                        return;
                    default:
                        n52Var.s0();
                        return;
                }
            }
        });
        t1Var.addView(fvfVar, euh.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = fvfVar.getEditText();
        this.k0 = editText;
        editText.setFilters(new InputFilter[]{new f52(this, (byte) 0)});
        editText.setImeOptions(33554438);
        editText.setOnTouchListener(new b7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) {
            public final n52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n52 n52Var = this.b;
                switch (b) {
                    case 0:
                        n52Var.r0();
                        return;
                    case 1:
                        n52Var.r0();
                        return;
                    case 2:
                        n52Var.r0();
                        return;
                    case 3:
                        n52Var.w0();
                        return;
                    case 4:
                        n52Var.r0();
                        return;
                    case 5:
                        n52Var.o0();
                        return;
                    default:
                        n52Var.s0();
                        return;
                }
            }
        });
        editText.setOnEditorActionListener(new s6(this, (byte) 7));
        editText.addTextChangedListener(new u(this, (byte) 11));
        SpannableString spannableString = new SpannableString("⇅");
        this.F0 = spannableString;
        to2 to2Var = new to2(2131232855, 0);
        to2Var.x = 0.72f;
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.G0 = spannableString2;
        to2 to2Var2 = new to2(2131232859, 0);
        to2Var2.d = false;
        spannableString2.setSpan(to2Var2, 0, spannableString2.length(), 33);
        vo voVar = new vo(context, false, true, true, true, true);
        this.l0 = voVar;
        voVar.c.m(0.35f, 320L, 3.5f, i63.h);
        voVar.setScaleProperty(0.35f);
        voVar.setText(h0(c.F(i), 0L));
        int i3 = yle.X5;
        int i4 = yle.t6;
        wme p = ane.p(i3, i4);
        ane.m(voVar, p.a, p.b, 4, 0.0f, uleVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.r1("fonts/gram.ttf"));
        voVar.setGravity(17);
        voVar.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        voVar.setAllowCancel(true);
        ShapeDrawable Z = yle.Z(nm.M(14.0f), yle.q1(0.08f, yle.u0(i4, this.c)));
        this.S = Z;
        voVar.setSizeableBackground(Z);
        t1Var.addView(voVar, euh.t(-2, 28, 49, 0, 8, 0, 0));
        u0i.a(voVar);
        voVar.setOnClickListener(new View.OnClickListener(this) {
            public final n52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n52 n52Var = this.b;
                switch (b) {
                    case 0:
                        n52Var.r0();
                        return;
                    case 1:
                        n52Var.r0();
                        return;
                    case 2:
                        n52Var.r0();
                        return;
                    case 3:
                        n52Var.w0();
                        return;
                    case 4:
                        n52Var.r0();
                        return;
                    case 5:
                        n52Var.o0();
                        return;
                    default:
                        n52Var.s0();
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.h0 = frameLayout3;
        t1Var.addView(frameLayout3, euh.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.g0 = linearLayout;
        linearLayout.setOrientation(1);
        frameLayout3.addView(linearLayout, euh.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.i0 = textView;
        textView.setTextSize(1, 14.0f);
        ane.X(textView, i4, uleVar);
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        y69.p(textView, 17, null, 2131742332);
        frameLayout3.addView(textView, euh.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        u0i.a(textView);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final n52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n52 n52Var = this.b;
                switch (b) {
                    case 0:
                        n52Var.r0();
                        return;
                    case 1:
                        n52Var.r0();
                        return;
                    case 2:
                        n52Var.r0();
                        return;
                    case 3:
                        n52Var.w0();
                        return;
                    case 4:
                        n52Var.r0();
                        return;
                    case 5:
                        n52Var.o0();
                        return;
                    default:
                        n52Var.s0();
                        return;
                }
            }
        });
        linearLayout.setVisibility(4);
        linearLayout.setAlpha(0.0f);
        linearLayout.setScaleX(0.8f);
        linearLayout.setScaleY(0.8f);
        textView.setVisibility(0);
        textView.setAlpha(1.0f);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        this.i1 = false;
        TextView textView2 = new TextView(context);
        this.m0 = textView2;
        db7 db7Var = new db7(0, true, false, null);
        this.T = db7Var;
        db7Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = db7Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, nm.O(0.5f)));
        int i5 = yle.Tl;
        paint.setColor(yle.u0(i5, this.c));
        db7Var.w = Integer.valueOf(yle.u0(i5, this.c));
        textView2.setPadding(nm.M(15.0f), nm.M(7.0f), nm.M(19.0f), nm.M(8.0f));
        textView2.setBackground(db7Var);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, i4, uleVar);
        textView2.setTypeface(nm.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout.addView(textView2, euh.t(-2, -2, 49, 32, 12, 32, 0));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final n52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n52 n52Var = this.b;
                switch (b) {
                    case 0:
                        n52Var.r0();
                        return;
                    case 1:
                        n52Var.r0();
                        return;
                    case 2:
                        n52Var.r0();
                        return;
                    case 3:
                        n52Var.w0();
                        return;
                    case 4:
                        n52Var.r0();
                        return;
                    case 5:
                        n52Var.o0();
                        return;
                    default:
                        n52Var.s0();
                        return;
                }
            }
        });
        u0i.b(textView2, 0.02f, 1.2f);
        od6 od6Var = new od6(context, uleVar);
        this.n0 = od6Var;
        ane.X(od6Var, yle.k7, uleVar);
        ane.G(od6Var, yle.xi, uleVar);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setGravity(17);
        od6Var.setTypeface(nm.o());
        od6Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        u0(false);
        linearLayout.addView(od6Var, euh.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.y0 = frameLayout4;
        frameLayout4.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.z0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, euh.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.o0 = textView3;
        ane.X(textView3, i4, uleVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, euh.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.p0 = textView4;
        ane.X(textView4, i4, uleVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, euh.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(fj6.M0(2131748415, null));
        this.q0 = spannableString3;
        spannableString3.setSpan(new xh6(nm.M(80.0f), textView4), 0, spannableString3.length(), 33);
        w61 h = mob.h(24, uleVar, context, true);
        this.D0 = h;
        h.setText(fj6.M0(2131742407, null));
        h.setEnabled(false);
        h.setOnClickListener(new View.OnClickListener(this) {
            public final n52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n52 n52Var = this.b;
                switch (b) {
                    case 0:
                        n52Var.r0();
                        return;
                    case 1:
                        n52Var.r0();
                        return;
                    case 2:
                        n52Var.r0();
                        return;
                    case 3:
                        n52Var.w0();
                        return;
                    case 4:
                        n52Var.r0();
                        return;
                    case 5:
                        n52Var.o0();
                        return;
                    default:
                        n52Var.s0();
                        return;
                }
            }
        });
        frameLayout5.addView(h, euh.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, euh.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        D0(false, false);
        ex7.f(i).b(this, ex7.i4);
        y0();
        this.a0 = true;
        c.F(i).p0(k2dVar, new j52(this, (byte) 1));
    }

    public static int g0(BigDecimal bigDecimal) {
        if (bigDecimal.signum() <= 0) {
            return 9;
        }
        BigDecimal movePointLeft = bigDecimal.movePointLeft(9);
        int i = 0;
        for (BigDecimal movePointLeft2 = BigDecimal.ONE.movePointLeft(1); movePointLeft2.compareTo(movePointLeft) >= 0; movePointLeft2 = movePointLeft2.movePointLeft(1)) {
            i++;
        }
        return i;
    }

    private float getBottomYOnScreen() {
        return j0(this.y0);
    }

    private char getCurrencyDecimalSeparator() {
        c0c selectedCurrencyRate = getSelectedCurrencyRate();
        if (selectedCurrencyRate != null && !TextUtils.isEmpty(selectedCurrencyRate.decimalSeparator)) {
            return selectedCurrencyRate.decimalSeparator.charAt(0);
        }
        return '.';
    }

    private int getCurrencyFractionDigits() {
        c0c selectedCurrencyRate = getSelectedCurrencyRate();
        if (selectedCurrencyRate != null) {
            return selectedCurrencyRate.exp;
        }
        if (TextUtils.equals(c.F(this.M).h.g(), "USD")) {
            return 2;
        }
        return 0;
    }

    private BigDecimal getCurrencyPerGram() {
        c F = c.F(this.M);
        F.h.f();
        double h = F.h.h();
        double d = mk7.w1(this.M).r4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    private long getGramNanoAmount() {
        BigDecimal p0 = p0(this.k0.getText().toString());
        if (this.J0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            if (currencyPerGram.signum() <= 0) {
                return 0L;
            }
            p0 = p0.divide(currencyPerGram, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = p0.movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    private String getGramsText() {
        long gramNanoAmount = getGramNanoAmount();
        DecimalFormat decimalFormat = this.j1;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.j1 = decimalFormat;
        }
        if (gramNanoAmount > 0) {
            return decimalFormat.format(BigDecimal.valueOf(gramNanoAmount, 9));
        }
        return "";
    }

    private c0c getSelectedCurrencyRate() {
        q63 q63Var = c.F(this.M).h;
        ohd f = q63Var.f();
        if (f == null) {
            return null;
        }
        ArrayList<c0c> arrayList = f.rates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            c0c c0cVar = arrayList.get(i);
            i++;
            c0c c0cVar2 = c0cVar;
            if (c0cVar2 != null && TextUtils.equals(c0cVar2.currency, q63Var.g())) {
                return c0cVar2;
            }
        }
        return null;
    }

    public static String i0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal p0(String str) {
        if (TextUtils.isEmpty(str)) {
            return BigDecimal.ZERO;
        }
        try {
            BigDecimal bigDecimal = new BigDecimal(str.replace(',', '.'));
            if (bigDecimal.signum() < 0) {
                return BigDecimal.ZERO;
            }
            return bigDecimal;
        } catch (NumberFormatException unused) {
            return BigDecimal.ZERO;
        }
    }

    private void setFeeVisibilityProgress(float f) {
        int i;
        this.t0 = f;
        TextView textView = this.p0;
        textView.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        requestLayout();
    }

    public static void t0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
        int i3 = i + 1;
        while (true) {
            int i4 = i3 + 1;
            if (i4 < i2) {
                if (spannableStringBuilder.charAt(i3) == c && Character.isDigit(spannableStringBuilder.charAt(i3 - 1)) && Character.isDigit(spannableStringBuilder.charAt(i4))) {
                    int i5 = i4;
                    while (i5 < i2 && Character.isDigit(spannableStringBuilder.charAt(i5))) {
                        i5++;
                    }
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), i4, i5, 33);
                    return;
                }
                i3 = i4;
            } else {
                return;
            }
        }
    }

    public final void A0() {
        float f;
        View view = this.f0;
        if (view.getHeight() > 0) {
            FrameLayout frameLayout = this.y0;
            if (frameLayout.getHeight() > 0) {
                View view2 = this.O;
                float j0 = j0(view2);
                puf pufVar = this.P;
                if (pufVar.getVisibility() == 0) {
                    f = Math.max(j0, (pufVar.getScaleY() * (pufVar.getContentBottom() - pufVar.getPivotY())) + pufVar.getPivotY() + j0(pufVar));
                } else {
                    f = j0;
                }
                float max = Math.max(0.0f, Math.min(Math.min(Math.min((j0 + view2.getHeight()) - ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin, k0(this.o0)), k0(this.p0)), k0(this.D0)) - f);
                float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(nm.M(12.0f), max / 4.0f) * 2.0f)) / view.getHeight());
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
                view.setScaleX(min);
                view.setScaleY(min);
                float f2 = (max / 2.0f) + f;
                view.setTranslationY(f2 - ((view.getHeight() / 2.0f) + (j0(view) - view.getTranslationY())));
            }
        }
    }

    public final void B0() {
        boolean z;
        float max = Math.max(this.C0, Math.max(0.0f, Math.min(1.0f, this.B0)));
        this.C0 = max;
        float f = 1.0f - max;
        float f2 = this.B0;
        if (this.A0 == null && f2 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        fvf fvfVar = this.j0;
        fvfVar.e(f2, max, z);
        fvfVar.setTranslationY((1.0f - this.B0) * (((this.f0.getHeight() / 2.0f) - fvfVar.getTop()) - (fvfVar.getHeight() / 2.0f)));
        float f3 = this.C0;
        vo voVar = this.l0;
        voVar.setAlpha(f3);
        voVar.setTranslationY(nm.M(16.0f) * f);
        float f4 = this.C0;
        FrameLayout frameLayout = this.h0;
        frameLayout.setAlpha(f4);
        frameLayout.setTranslationY(nm.M(16.0f) * f);
        float f5 = this.C0;
        FrameLayout frameLayout2 = this.z0;
        frameLayout2.setAlpha(f5);
        frameLayout2.setTranslationY(nm.M(24.0f) * f);
    }

    @Override
    public final void C() {
        e0();
        Activity activity = this.d0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.e0);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            this.d0 = null;
        }
        w22 w22Var = this.d;
        w22Var.j2.setDrawGlassTitle(true);
        this.Z0 = false;
        this.a1 = false;
        tu tuVar = this.c1;
        if (tuVar != null) {
            removeCallbacks(tuVar);
            this.c1 = null;
        }
        ze zeVar = this.h1;
        if (zeVar != null) {
            zeVar.dismiss();
        }
        this.Q.setVisibility(8);
        EditTextBoldCursor editTextBoldCursor = this.k0;
        w22Var.j(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void C0() {
        d0();
        if (this.P0 && this.f0.getHeight() > 0) {
            FrameLayout frameLayout = this.y0;
            if (frameLayout.getHeight() > 0) {
                boolean z = this.Q0;
                float f = this.O0;
                if (!z) {
                    f = 1.0f - f;
                }
                float f2 = this.W0;
                float z2 = sh4.z(this.X0, f2, f, f2);
                float f3 = this.U0;
                float z3 = sh4.z(this.V0, f3, f, f3);
                frameLayout.setTranslationY(z2 - (getBottomYOnScreen() - frameLayout.getTranslationY()));
                puf pufVar = this.P;
                pufVar.setTranslationY(z3 - (j0(pufVar) - pufVar.getTranslationY()));
                A0();
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2 && this.E0 == z) {
            return;
        }
        this.E0 = z;
        w61 w61Var = this.D0;
        w61Var.animate().cancel();
        TextView textView = this.o0;
        textView.animate().cancel();
        TextView textView2 = this.p0;
        textView2.animate().cancel();
        float f3 = 0.0f;
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.8f;
            f2 = 0.0f;
            f3 = nm.M(60.0f);
        }
        int i = 0;
        if (!z2) {
            if (!z) {
                i = 4;
            }
            w61Var.setVisibility(i);
            w61Var.setAlpha(f2);
            w61Var.setScaleX(f);
            w61Var.setScaleY(f);
            textView.setTranslationY(f3);
            textView2.setTranslationY(f3);
            return;
        }
        w61Var.setVisibility(0);
        ViewPropertyAnimator duration = w61Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
        i63 i63Var = i63.h;
        duration.setInterpolator(i63Var).withEndAction(new g52(this, (byte) 1)).start();
        textView.animate().translationY(f3).setDuration(320L).setInterpolator(i63Var).start();
        textView2.animate().translationY(f3).setDuration(320L).setInterpolator(i63Var).start();
    }

    @Override
    public final void F(float f, float f2) {
        this.O0 = f;
        C0();
        this.m1 = getBottomYOnScreen();
        this.n1 = j0(this.P);
        FrameLayout frameLayout = this.O;
        this.o1 = frameLayout.getTranslationY() + frameLayout.getTop();
        this.l1 = true;
    }

    @Override
    public final void H() {
        boolean z;
        if (!this.P0) {
            return;
        }
        boolean z2 = this.Q0;
        float f = this.O0;
        if (!z2) {
            f = 1.0f - f;
        }
        if (f < 0.999f && this.l1) {
            z = true;
        } else {
            z = false;
        }
        this.k1 = z;
        if (z) {
            post(new g52(this, (byte) 6));
        }
        this.P0 = false;
        d0();
        float bottomYOnScreen = getBottomYOnScreen();
        FrameLayout frameLayout = this.y0;
        frameLayout.setTranslationY(this.X0 - (bottomYOnScreen - frameLayout.getTranslationY()));
        puf pufVar = this.P;
        pufVar.setTranslationY(this.V0 - (j0(pufVar) - pufVar.getTranslationY()));
        this.Y0 = true;
        requestLayout();
    }

    @Override
    public final void I(boolean z) {
        float f;
        float bottomYOnScreen;
        float j0;
        this.P0 = true;
        this.Y0 = false;
        this.Q0 = z;
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.O0 = f;
        this.l1 = false;
        boolean z2 = this.k1;
        FrameLayout frameLayout = this.O;
        puf pufVar = this.P;
        if (z2) {
            this.k1 = false;
            this.W0 = this.m1;
            this.U0 = this.n1;
            this.q1 = this.o1 - frameLayout.getTop();
        } else {
            if (this.R0) {
                bottomYOnScreen = this.S0;
            } else {
                bottomYOnScreen = getBottomYOnScreen();
            }
            this.W0 = bottomYOnScreen;
            if (this.R0) {
                j0 = this.T0;
            } else {
                j0 = j0(pufVar);
            }
            this.U0 = j0;
            int i = this.p1;
            if (i >= 0) {
                f2 = i - frameLayout.getTop();
            }
            this.q1 = f2;
        }
        this.X0 = getBottomYOnScreen() - this.y0.getTranslationY();
        this.V0 = j0(pufVar) - pufVar.getTranslationY();
        C0();
    }

    @Override
    public final void J(int i) {
        if (i == 2) {
            wrf.Y0(this.M, this.c, getContext());
        } else if (i == 3) {
            o0();
        }
    }

    @Override
    public final void L() {
        e0();
        v0();
    }

    @Override
    public final void M(int i, int i2) {
        boolean z;
        int M;
        int i3;
        int M2;
        w22 w22Var = this.d;
        if (w22Var.B2.J() > nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.N0 = z;
        this.n = z;
        if (z) {
            M = 0;
        } else {
            M = nm.M(70.0f);
        }
        int round = Math.round(nm.M(32.0f) * this.t0) + nm.M(92.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y0.getLayoutParams();
        layoutParams.height = round;
        layoutParams.bottomMargin = M;
        if (this.N0) {
            i3 = nm.M(56.0f);
            w22Var.M = false;
        } else if (w22Var.l()) {
            i3 = (int) (i2 / 3.5f);
            w22Var.M = true;
        } else {
            i3 = (i2 / 5) << 1;
            w22Var.M = true;
        }
        int d = h50.d(1.0f, i3, 0) + w22Var.W.c;
        FrameLayout frameLayout = this.O;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int e = zt6.e(4.0f, d - w22Var.W.c, 0);
        puf pufVar = this.P;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) pufVar.getLayoutParams();
        if (this.N0) {
            M2 = nm.M(4.0f) + a.getCurrentActionBarHeight();
        } else {
            M2 = e - nm.M(4.0f);
        }
        int max = Math.max(0, M2);
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            pufVar.setLayoutParams(layoutParams3);
        }
        z0();
    }

    @Override
    public final void T(k22 k22Var) {
        Activity X;
        e0();
        Activity activity = this.d0;
        w22 w22Var = this.d;
        if (activity == null && !w22Var.m() && Math.min(w22Var.j0, w22Var.k0) < nm.M(700.0f) && (X = nm.X(getContext())) != null) {
            try {
                this.e0 = X.getRequestedOrientation();
                X.setRequestedOrientation(1);
                this.d0 = X;
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        this.Z0 = false;
        this.b1 = false;
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        this.a1 = false;
        this.P0 = false;
        this.k1 = false;
        this.l1 = false;
        this.Y0 = false;
        float f = 0.0f;
        this.f0.setTranslationY(0.0f);
        this.y0.setTranslationY(0.0f);
        puf pufVar = this.P;
        pufVar.setTranslationY(0.0f);
        pufVar.setAlpha(1.0f);
        this.R0 = false;
        w22Var.j2.setTitle(fj6.M0(2131742403, null));
        w22Var.j2.setDrawGlassTitle(false);
        this.Q.setVisibility(0);
        editTextBoldCursor.clearFocus();
        n0();
        fvf fvfVar = this.j0;
        if (fvfVar.getDiamondView().f == null) {
            f = 1.0f;
        }
        this.C0 = f;
        this.B0 = f;
        B0();
        if (this.B0 < 1.0f) {
            fvfVar.getDiamondView().l(new g52(this, (byte) 5));
        }
    }

    @Override
    public final void U() {
        this.Z0 = true;
        post(new g52(this, (byte) 0));
    }

    @Override
    public final boolean Z() {
        return !this.b1;
    }

    public final void d0() {
        float f;
        boolean z = this.Q0;
        float f2 = this.O0;
        if (!z) {
            f2 = 1.0f - f2;
        }
        if (this.P0) {
            f = (1.0f - f2) * this.q1;
        } else {
            f = 0.0f;
        }
        FrameLayout frameLayout = this.O;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            this.d.q1(this, 0);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.i4) {
            boolean z = this.w0;
            x0();
            if (z != this.w0) {
                n0();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        o52 o52Var = this.d.l2;
        A0();
        if (this.A0 != null || this.B0 < 1.0f) {
            B0();
        }
        super.dispatchDraw(canvas);
        q0();
    }

    public final void e0() {
        this.j0.getDiamondView().l(null);
        sza szaVar = this.A0;
        if (szaVar != null) {
            szaVar.d();
        }
        this.B0 = 1.0f;
        B0();
    }

    public final String f0(long j, BigDecimal bigDecimal) {
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        int max = Math.max(0, Math.min(getCurrencyFractionDigits(), 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int g0 = g0(bigDecimal);
        if (scale.scale() > g0) {
            scale = scale.setScale(g0, RoundingMode.DOWN);
        }
        BigDecimal multiply = BigDecimal.valueOf(Long.MAX_VALUE, 9).multiply(bigDecimal);
        if (scale.compareTo(multiply) > 0) {
            scale = multiply.setScale(scale.scale(), RoundingMode.DOWN);
        }
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    @Override
    public int getButtonsHideOffset() {
        return nm.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        FrameLayout frameLayout = this.O;
        int top = frameLayout.getTop() + ((int) frameLayout.getTranslationY());
        if (top <= 0) {
            top = getListTopPadding();
        }
        return nm.M(13.0f) + Math.max(0, top - (nm.M(12.0f) + this.d.W.c));
    }

    @Override
    public int getCustomBackground() {
        return yle.u0(yle.X5, this.c);
    }

    @Override
    public int getFirstOffset() {
        return nm.M(5.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
        if (layoutParams == null) {
            return 0;
        }
        return layoutParams.topMargin;
    }

    public byte[] getPublicKey() {
        if (this.W == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.W;
            if (i >= bArr.length) {
                return null;
            }
            if (bArr[i] != 0) {
                return bArr;
            }
            i++;
        }
    }

    public final SpannableStringBuilder h0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        t0(spannableStringBuilder, length, spannableStringBuilder.length(), getCurrencyDecimalSeparator());
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.F0);
    }

    @Override
    public final void i() {
        try {
            r7 r7Var = this.R;
            ule uleVar = this.c;
            if (r7Var != null) {
                r7Var.setIconColor(yle.u0(yle.A6, uleVar));
            }
            ShapeDrawable shapeDrawable = this.S;
            if (shapeDrawable != null) {
                yle.B1(yle.q1(0.08f, yle.u0(yle.t6, uleVar)), shapeDrawable);
                vo voVar = this.l0;
                if (voVar != null) {
                    voVar.invalidate();
                }
            }
            db7 db7Var = this.T;
            if (db7Var != null) {
                int u0 = yle.u0(yle.Tl, uleVar);
                db7Var.c.setColor(u0);
                db7Var.w = Integer.valueOf(u0);
                TextView textView = this.m0;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            to2 to2Var = this.U;
            if (to2Var != null) {
                to2Var.y = yle.u0(yle.xi, uleVar);
                od6 od6Var = this.n0;
                if (od6Var != null) {
                    od6Var.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.P);
    }

    public final float j0(View view) {
        float f = 0.0f;
        while (view.getParent() instanceof View) {
            View view2 = (View) view.getParent();
            f += view.getY() - view2.getScrollY();
            view = view2;
        }
        int[] iArr = this.M0;
        view.getLocationOnScreen(iArr);
        return (f + iArr[1]) - this.d.H1;
    }

    public final float k0(View view) {
        if (view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            return ((1.0f - view.getScaleY()) * view.getPivotY()) + (j0(view) - this.z0.getTranslationY());
        }
        return Float.POSITIVE_INFINITY;
    }

    public final CharSequence l0(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(spanned.subSequence(0, i3).toString());
        sb.append((Object) charSequence.subSequence(i, i2));
        sb.append((Object) spanned.subSequence(i4, spanned.length()));
        String sb2 = sb.toString();
        int i5 = 9;
        BigDecimal valueOf = BigDecimal.valueOf(Long.MAX_VALUE, 9);
        if (this.J0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            valueOf = valueOf.multiply(currencyPerGram);
            i5 = g0(currencyPerGram);
        }
        int max = Math.max(sb2.indexOf(46), sb2.indexOf(44));
        if (max >= 0 && (sb2.length() - max) - 1 > i5) {
            return spanned.subSequence(i3, i4);
        }
        if (p0(sb2).compareTo(valueOf) > 0) {
            return spanned.subSequence(i3, i4);
        }
        if (i != i2) {
            boolean z = false;
            for (int i6 = 0; i6 < sb2.length(); i6++) {
                char charAt = sb2.charAt(i6);
                if (charAt == '.' || charAt == ',') {
                    if (z) {
                        return spanned.subSequence(i3, i4);
                    }
                    z = true;
                }
            }
            if (i3 == 0 && (sb2.startsWith(".") || sb2.startsWith(","))) {
                return "0" + ((Object) charSequence.subSequence(i, i2));
            } else if (sb2.startsWith("00")) {
                return spanned.subSequence(i3, i4);
            } else {
                return null;
            }
        }
        return null;
    }

    public final void m0(ValueAnimator valueAnimator) {
        setFeeVisibilityProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void n0() {
        if (!this.c0 && !TextUtils.isEmpty(this.V)) {
            s45 s45Var = this.x0;
            byte[] bArr = null;
            if (s45Var != null) {
                s45Var.run();
                this.x0 = null;
            }
            this.v0 = -1L;
            y0();
            c F = c.F(this.M);
            if (this.w0) {
                String str = this.V;
                long max = Math.max(100000000L, getGramNanoAmount());
                String str2 = this.H0;
                if (this.I0) {
                    bArr = getPublicKey();
                }
                this.x0 = F.n(str, max, str2, bArr, new j52(this, (byte) 0));
            }
        }
    }

    public final void o0() {
        if (!this.c0 && !this.b1 && this.c1 == null && this.h1 == null) {
            r0();
            tu tuVar = new tu(this, SystemClock.uptimeMillis() + 1500, (byte) 7);
            this.c1 = tuVar;
            post(tuVar);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.Y0) {
            this.Y0 = false;
            this.f0.setTranslationY(0.0f);
            this.y0.setTranslationY(0.0f);
            this.P.setTranslationY(0.0f);
            q0();
        } else if (this.P0) {
            C0();
        }
        A0();
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        if (!z) {
            v0();
        }
        super.onWindowFocusChanged(z);
    }

    public final void q0() {
        if (this.Z0 && !this.P0 && !this.Y0 && isAttachedToWindow() && Math.abs(getTranslationY()) < 0.5f && this.f0.getHeight() > 0 && this.y0.getHeight() > 0) {
            this.S0 = getBottomYOnScreen();
            this.T0 = j0(this.P);
            this.p1 = this.O.getTop();
            this.R0 = true;
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0() {
        if (!this.c0 && !this.b1) {
            w22 w22Var = this.d;
            if (!w22Var.Q) {
                if (!this.Z0) {
                    this.a1 = true;
                    return;
                }
                this.a1 = false;
                EditTextBoldCursor editTextBoldCursor = this.k0;
                editTextBoldCursor.setFocusableInTouchMode(true);
                editTextBoldCursor.setShowSoftInputOnFocus(true);
                w22Var.A0(editTextBoldCursor, true);
                editTextBoldCursor.requestFocus();
                w22Var.v(editTextBoldCursor);
                editTextBoldCursor.postDelayed(new g52(this, (byte) 3), 220L);
            }
        }
    }

    @Override
    public final boolean s() {
        w22 w22Var = this.d;
        if (w22Var.B2.J() <= nm.M(20.0f)) {
            return false;
        }
        this.a1 = false;
        tu tuVar = this.c1;
        if (tuVar != null) {
            removeCallbacks(tuVar);
            this.c1 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.clearFocus();
        w22Var.j(editTextBoldCursor);
        return true;
    }

    public final void s0() {
        boolean z;
        String i0;
        w61 w61Var = this.D0;
        if (w61Var.h0 && !w61Var.U) {
            c F = c.F(this.M);
            long gramNanoAmount = getGramNanoAmount();
            long C = F.C();
            if (WalletEngine2.isValidAddress(this.V) && gramNanoAmount > 0) {
                long f = mk7.w1(this.M).r4.F0.f();
                byte[] bArr = null;
                if (gramNanoAmount < f) {
                    if (this.J0) {
                        i0 = f0(f, getCurrencyPerGram());
                    } else {
                        i0 = i0(f);
                    }
                    this.k0.setText(i0);
                    this.k0.setSelection(i0.length());
                    EditTextBoldCursor editTextBoldCursor = this.k0;
                    int i = -this.K0;
                    this.K0 = i;
                    nm.F3(i, editTextBoldCursor, null);
                } else if (gramNanoAmount > C) {
                    oy0.APP_ERROR.a();
                    od6 od6Var = this.n0;
                    int i2 = -this.K0;
                    this.K0 = i2;
                    nm.F3(i2, od6Var, null);
                } else {
                    mk7 w1 = mk7.w1(this.M);
                    long Q1 = w1.Q1(this.N.id);
                    if (w1.r4.E0.f && Q1 > 0 && (gramNanoAmount / 1.0E9d) * w1.r4.k.i < (Q1 / 1000.0d) * w1.r4.K3.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g1 = z;
                    this.D0.setLoading(true);
                    this.b1 = true;
                    this.a1 = false;
                    tu tuVar = this.c1;
                    if (tuVar != null) {
                        removeCallbacks(tuVar);
                        this.c1 = null;
                    }
                    this.d1 = null;
                    k2d k2dVar = this.N;
                    String str = this.V;
                    String str2 = this.H0;
                    if (this.I0) {
                        bArr = getPublicKey();
                    }
                    F.u0(k2dVar, str, gramNanoAmount, str2, bArr, null, null, new ubf(this) {
                        public final n52 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            n52 n52Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    w61 w61Var2 = n52Var.D0;
                                    w22 w22Var = n52Var.d;
                                    if (!n52Var.c0 && !w22Var.Q) {
                                        if (c.P(str3)) {
                                            w61Var2.setLoading(false);
                                            n52Var.b1 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            w22Var.dismiss();
                                            return;
                                        } else {
                                            w61Var2.setLoading(false);
                                            n52Var.b1 = false;
                                            v41.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    n52Var.d1 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    }, new ubf(this) {
                        public final n52 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            n52 n52Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    w61 w61Var2 = n52Var.D0;
                                    w22 w22Var = n52Var.d;
                                    if (!n52Var.c0 && !w22Var.Q) {
                                        if (c.P(str3)) {
                                            w61Var2.setLoading(false);
                                            n52Var.b1 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            w22Var.dismiss();
                                            return;
                                        } else {
                                            w61Var2.setLoading(false);
                                            n52Var.b1 = false;
                                            v41.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    n52Var.d1 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    });
                }
            }
        }
    }

    public void setSendTransitionProgress(float f) {
        this.P.setAlpha(1.0f - f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void u0(boolean z) {
        float f;
        float f2 = 0.0f;
        od6 od6Var = this.n0;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131742491, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131742545, null));
            spannableStringBuilder.append((CharSequence) " >");
            to2 to2Var = new to2(2131232728, 0);
            to2Var.y = yle.u0(yle.xi, this.c);
            float O = nm.O(0.66f);
            to2Var.r = 0.0f;
            to2Var.s = O;
            this.U = to2Var;
            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new s41(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            od6Var.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = od6Var.animate();
        float f3 = 1.0f;
        if (z) {
            f2 = 1.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f2);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f);
        if (!z) {
            f3 = 0.6f;
        }
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(i63.h).start();
    }

    public final void v0() {
        if (this.b1 && !this.c0) {
            this.a1 = false;
            EditTextBoldCursor editTextBoldCursor = this.k0;
            editTextBoldCursor.setShowSoftInputOnFocus(false);
            editTextBoldCursor.setFocusable(false);
            editTextBoldCursor.clearFocus();
            setFocusableInTouchMode(true);
            requestFocus();
        }
    }

    @Override
    public final void w() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        e0();
        qsf qsfVar = this.e1;
        if (qsfVar != null) {
            AnimatorSet animatorSet = qsfVar.m;
            if (!qsfVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    qsfVar.a(false);
                }
            }
            this.e1 = null;
        }
        tvf tvfVar = this.f1;
        if (tvfVar != null) {
            AnimatorSet animatorSet2 = tvfVar.m;
            if (!tvfVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    tvfVar.b();
                }
            }
            this.f1 = null;
        }
        ValueAnimator valueAnimator = this.u0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.u0 = null;
        }
        Activity activity = this.d0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.e0);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            this.d0 = null;
        }
        this.g0.animate().cancel();
        this.i0.animate().cancel();
        this.n0.animate().cancel();
        this.D0.animate().cancel();
        this.o0.animate().cancel();
        this.p0.animate().cancel();
        tu tuVar = this.c1;
        if (tuVar != null) {
            removeCallbacks(tuVar);
            this.c1 = null;
        }
        ze zeVar = this.h1;
        if (zeVar != null) {
            zeVar.dismiss();
        }
        s45 s45Var = this.x0;
        if (s45Var != null) {
            s45Var.run();
            this.x0 = null;
        }
        ex7.f(this.M).n(this, ex7.i4);
        w22 w22Var = this.d;
        w22Var.j2.y().removeView(this.Q);
        w22Var.j(this.k0);
    }

    public final void w0() {
        String i0;
        BigDecimal currencyPerGram = getCurrencyPerGram();
        if (!this.J0 && currencyPerGram.signum() <= 0) {
            return;
        }
        long gramNanoAmount = getGramNanoAmount();
        this.J0 = !this.J0;
        this.j0.d(c.F(this.M), this.J0);
        if (gramNanoAmount <= 0) {
            i0 = "";
        } else if (this.J0) {
            i0 = f0(gramNanoAmount, currencyPerGram);
        } else {
            i0 = i0(gramNanoAmount);
        }
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setText(i0);
        editTextBoldCursor.setSelection(i0.length());
    }

    public final void x0() {
        boolean z;
        boolean z2;
        boolean z3;
        CharSequence V;
        SpannableStringBuilder h0;
        String i0;
        z0();
        int i = this.M;
        c F = c.F(i);
        long C = F.C();
        long gramNanoAmount = getGramNanoAmount();
        long f = mk7.w1(i).r4.F0.f();
        int i2 = (gramNanoAmount > 0L ? 1 : (gramNanoAmount == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.k0;
        if (i2 > 0 && gramNanoAmount < f) {
            if (this.J0) {
                i0 = f0(f, getCurrencyPerGram());
            } else {
                i0 = i0(f);
            }
            editTextBoldCursor.setText(i0);
            editTextBoldCursor.setSelection(i0.length());
            int i3 = -this.K0;
            this.K0 = i3;
            nm.F3(i3, editTextBoldCursor, null);
            return;
        }
        boolean z4 = false;
        if (WalletEngine2.isValidAddress(this.V) && gramNanoAmount <= C) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(editTextBoldCursor.getText()) && gramNanoAmount > C) {
            z2 = true;
        } else {
            z2 = false;
        }
        u0(z2);
        String gramsText = getGramsText();
        if (this.V == null && this.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        w61 w61Var = this.D0;
        w61Var.setLoading(z3);
        if (TextUtils.isEmpty(gramsText)) {
            V = fj6.M0(2131742407, null);
        } else {
            V = fj6.V(null, null, 2131742408, c.z(gramsText));
        }
        w61Var.i(V, true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z5 = !isEmpty;
        if (!isEmpty && z && !this.b0) {
            z4 = true;
        }
        w61Var.setEnabled(z4);
        D0(z5, this.Z0);
        y0();
        this.j0.d(c.F(i), this.J0);
        if (this.J0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.G0).append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            if (this.L0 == null) {
                DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                this.L0 = decimalFormat;
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            }
            spannableStringBuilder.append((CharSequence) this.L0.format(BigDecimal.valueOf(gramNanoAmount).movePointLeft(9)));
            t0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
            spannableStringBuilder.append((CharSequence) " ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749175, null));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
            h0 = spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.F0);
        } else {
            h0 = h0(F, gramNanoAmount);
        }
        this.l0.setText(h0);
    }

    public final void y0() {
        boolean z;
        boolean z2;
        float f;
        int i = this.M;
        c F = c.F(i);
        this.o0.setText(fj6.V(null, null, 2131742594, c.z(c.v(F.C(), true))));
        long f2 = mk7.w1(i).r4.F0.f();
        if (!F.Q() && F.C() >= f2) {
            z = true;
        } else {
            z = false;
        }
        this.w0 = z;
        boolean z3 = this.s0 | (!TextUtils.isEmpty(this.k0.getText()));
        this.s0 = z3;
        if (this.w0 && z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.r0 != z2) {
            this.r0 = z2;
            ValueAnimator valueAnimator = this.u0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.u0 = null;
            }
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.Z0 && isAttachedToWindow()) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.t0, f);
                this.u0 = ofFloat;
                ofFloat.setDuration(320L);
                this.u0.setInterpolator(i63.h);
                this.u0.addUpdateListener(new jt1(this, (byte) 6));
                this.u0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.v0;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.p0;
        if (i2 >= 0) {
            textView.setText(fj6.V(null, null, 2131742479, c.y(j, false)));
        } else {
            textView.setText(fj6.V(null, null, 2131742479, this.q0));
        }
    }

    public final void z0() {
        TextView textView;
        final boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        LinearLayout linearLayout = this.g0;
        if (linearLayout != null && (textView = this.i0) != null) {
            if (getGramNanoAmount() <= 0 && this.m0.getVisibility() != 0 && !this.N0) {
                z = false;
            } else {
                z = true;
            }
            if (z != this.i1) {
                this.i1 = z;
                linearLayout.setVisibility(0);
                textView.setVisibility(0);
                ViewPropertyAnimator animate = linearLayout.animate();
                float f5 = 0.0f;
                float f6 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.8f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.8f;
                }
                ViewPropertyAnimator duration = scaleX.scaleY(f3).withEndAction(new Runnable(this) {
                    public final n52 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        n52 n52Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = n52Var.g0;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = n52Var.i0;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                i63 i63Var = i63.h;
                duration.setInterpolator(i63Var).start();
                ViewPropertyAnimator animate2 = textView.animate();
                if (!z) {
                    f5 = 1.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (!z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.8f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
                if (z) {
                    f6 = 0.8f;
                }
                scaleX2.scaleY(f6).withEndAction(new Runnable(this) {
                    public final n52 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        n52 n52Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = n52Var.g0;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = n52Var.i0;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(i63Var).start();
            }
        }
    }
}
