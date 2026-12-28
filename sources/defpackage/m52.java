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
public final class m52 extends j22 implements uv7 {
    public xxa A0;
    public float B0;
    public float C0;
    public final v61 D0;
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
    public final qzc N;
    public boolean N0;
    public final FrameLayout O;
    public float O0;
    public final wqf P;
    public boolean P0;
    public final r7 Q;
    public boolean Q0;
    public final r7 R;
    public boolean R0;
    public final ShapeDrawable S;
    public float S0;
    public final x97 T;
    public float T0;
    public so2 U;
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
    public wof e1;
    public final t1 f0;
    public asf f1;
    public final LinearLayout g0;
    public boolean g1;
    public final FrameLayout h0;
    public ze h1;
    public final TextView i0;
    public boolean i1;
    public final mrf j0;
    public DecimalFormat j1;
    public final EditTextBoldCursor k0;
    public boolean k1;
    public final vo l0;
    public boolean l1;
    public final TextView m0;
    public float m1;
    public final kd6 n0;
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
    public r45 x0;
    public final FrameLayout y0;
    public final FrameLayout z0;

    public m52(v22 v22Var, Context context, int i, qzc qzcVar, wie wieVar) {
        super(v22Var, wieVar, context);
        this.v0 = -1L;
        this.B0 = 1.0f;
        this.C0 = 1.0f;
        this.I0 = true;
        this.K0 = 6;
        this.M0 = new int[2];
        this.p1 = -1;
        this.M = i;
        this.N = qzcVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, nqh.e(-1, -1, 55));
        r7 a = this.d.j2.y().a(31, 2131231253);
        this.Q = a;
        a.setContentDescription(ki6.M0(2131754834, null));
        a.e(2, 2131232059, ki6.M0(2131742580, null));
        a.e(3, 2131231791, ki6.M0(2131742649, null));
        a.setVisibility(8);
        r7 r7Var = new r7(context, null, 0, aje.u0(aje.A6, this.c), false, wieVar);
        this.R = r7Var;
        r7Var.setIcon(2131231253);
        r7Var.setContentDescription(ki6.M0(2131754834, null));
        int i2 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i2, this.c), 1, -1);
        yje M = cke.M(i2);
        r7Var.setBackground(d0);
        cke.j(r7Var, d0, null, M, wieVar);
        r7Var.setOnClickListener(new yf(this, wieVar, i, (byte) 5));
        wqf wqfVar = new wqf(wieVar, context, new az1(this, qzcVar, (byte) 18), new az1(this, wieVar, (byte) 17));
        this.P = wqfVar;
        wqfVar.a(qzcVar, this.V);
        addView(wqfVar, nqh.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, nqh.e(-1, -1, 55));
        t1 t1Var = new t1((byte) 6, context, false);
        this.f0 = t1Var;
        t1Var.setOrientation(1);
        t1Var.setClipChildren(false);
        t1Var.setClipToPadding(false);
        t1Var.setOnClickListener(new View.OnClickListener(this) {
            public final m52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m52 m52Var = this.b;
                switch (b) {
                    case 0:
                        m52Var.r0();
                        return;
                    case 1:
                        m52Var.r0();
                        return;
                    case 2:
                        m52Var.r0();
                        return;
                    case 3:
                        m52Var.w0();
                        return;
                    case 4:
                        m52Var.r0();
                        return;
                    case 5:
                        m52Var.o0();
                        return;
                    default:
                        m52Var.s0();
                        return;
                }
            }
        });
        frameLayout2.addView(t1Var, nqh.e(-1, -2, 17));
        mrf mrfVar = new mrf(0, wieVar, context);
        this.j0 = mrfVar;
        mrfVar.setOnClickListener(new View.OnClickListener(this) {
            public final m52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m52 m52Var = this.b;
                switch (b) {
                    case 0:
                        m52Var.r0();
                        return;
                    case 1:
                        m52Var.r0();
                        return;
                    case 2:
                        m52Var.r0();
                        return;
                    case 3:
                        m52Var.w0();
                        return;
                    case 4:
                        m52Var.r0();
                        return;
                    case 5:
                        m52Var.o0();
                        return;
                    default:
                        m52Var.s0();
                        return;
                }
            }
        });
        t1Var.addView(mrfVar, nqh.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = mrfVar.getEditText();
        this.k0 = editText;
        editText.setFilters(new InputFilter[]{new e52(this, (byte) 0)});
        editText.setImeOptions(33554438);
        editText.setOnTouchListener(new b7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) {
            public final m52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m52 m52Var = this.b;
                switch (b) {
                    case 0:
                        m52Var.r0();
                        return;
                    case 1:
                        m52Var.r0();
                        return;
                    case 2:
                        m52Var.r0();
                        return;
                    case 3:
                        m52Var.w0();
                        return;
                    case 4:
                        m52Var.r0();
                        return;
                    case 5:
                        m52Var.o0();
                        return;
                    default:
                        m52Var.s0();
                        return;
                }
            }
        });
        editText.setOnEditorActionListener(new s6(this, (byte) 7));
        editText.addTextChangedListener(new u(this, (byte) 11));
        SpannableString spannableString = new SpannableString("⇅");
        this.F0 = spannableString;
        so2 so2Var = new so2(2131232855, 0);
        so2Var.x = 0.72f;
        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.G0 = spannableString2;
        so2 so2Var2 = new so2(2131232859, 0);
        so2Var2.d = false;
        spannableString2.setSpan(so2Var2, 0, spannableString2.length(), 33);
        vo voVar = new vo(context, false, true, true, true, true);
        this.l0 = voVar;
        voVar.c.m(0.35f, 320L, 3.5f, h63.h);
        voVar.setScaleProperty(0.35f);
        voVar.setText(h0(c.F(i), 0L));
        int i3 = aje.X5;
        int i4 = aje.t6;
        yje p = cke.p(i3, i4);
        cke.m(voVar, p.a, p.b, 4, 0.0f, wieVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.r1("fonts/gram.ttf"));
        voVar.setGravity(17);
        voVar.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        voVar.setAllowCancel(true);
        ShapeDrawable Z = aje.Z(nm.M(14.0f), aje.q1(0.08f, aje.u0(i4, this.c)));
        this.S = Z;
        voVar.setSizeableBackground(Z);
        t1Var.addView(voVar, nqh.t(-2, 28, 49, 0, 8, 0, 0));
        cxh.a(voVar);
        voVar.setOnClickListener(new View.OnClickListener(this) {
            public final m52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m52 m52Var = this.b;
                switch (b) {
                    case 0:
                        m52Var.r0();
                        return;
                    case 1:
                        m52Var.r0();
                        return;
                    case 2:
                        m52Var.r0();
                        return;
                    case 3:
                        m52Var.w0();
                        return;
                    case 4:
                        m52Var.r0();
                        return;
                    case 5:
                        m52Var.o0();
                        return;
                    default:
                        m52Var.s0();
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.h0 = frameLayout3;
        t1Var.addView(frameLayout3, nqh.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.g0 = linearLayout;
        linearLayout.setOrientation(1);
        frameLayout3.addView(linearLayout, nqh.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.i0 = textView;
        textView.setTextSize(1, 14.0f);
        cke.X(textView, i4, wieVar);
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        g59.p(textView, 17, null, 2131742367);
        frameLayout3.addView(textView, nqh.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        cxh.a(textView);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final m52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m52 m52Var = this.b;
                switch (b) {
                    case 0:
                        m52Var.r0();
                        return;
                    case 1:
                        m52Var.r0();
                        return;
                    case 2:
                        m52Var.r0();
                        return;
                    case 3:
                        m52Var.w0();
                        return;
                    case 4:
                        m52Var.r0();
                        return;
                    case 5:
                        m52Var.o0();
                        return;
                    default:
                        m52Var.s0();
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
        x97 x97Var = new x97(0, true, false, null);
        this.T = x97Var;
        x97Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = x97Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, nm.O(0.5f)));
        int i5 = aje.Tl;
        paint.setColor(aje.u0(i5, this.c));
        x97Var.w = Integer.valueOf(aje.u0(i5, this.c));
        textView2.setPadding(nm.M(15.0f), nm.M(7.0f), nm.M(19.0f), nm.M(8.0f));
        textView2.setBackground(x97Var);
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, i4, wieVar);
        textView2.setTypeface(nm.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout.addView(textView2, nqh.t(-2, -2, 49, 32, 12, 32, 0));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final m52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m52 m52Var = this.b;
                switch (b) {
                    case 0:
                        m52Var.r0();
                        return;
                    case 1:
                        m52Var.r0();
                        return;
                    case 2:
                        m52Var.r0();
                        return;
                    case 3:
                        m52Var.w0();
                        return;
                    case 4:
                        m52Var.r0();
                        return;
                    case 5:
                        m52Var.o0();
                        return;
                    default:
                        m52Var.s0();
                        return;
                }
            }
        });
        cxh.b(textView2, 0.02f, 1.2f);
        kd6 kd6Var = new kd6(context, wieVar);
        this.n0 = kd6Var;
        cke.X(kd6Var, aje.k7, wieVar);
        cke.G(kd6Var, aje.xi, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setGravity(17);
        kd6Var.setTypeface(nm.o());
        kd6Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        u0(false);
        linearLayout.addView(kd6Var, nqh.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.y0 = frameLayout4;
        frameLayout4.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.z0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, nqh.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.o0 = textView3;
        cke.X(textView3, i4, wieVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, nqh.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.p0 = textView4;
        cke.X(textView4, i4, wieVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, nqh.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(ki6.M0(2131748418, null));
        this.q0 = spannableString3;
        spannableString3.setSpan(new th6(nm.M(80.0f), textView4), 0, spannableString3.length(), 33);
        v61 h = emb.h(24, wieVar, context, true);
        this.D0 = h;
        h.setText(ki6.M0(2131742442, null));
        h.setEnabled(false);
        h.setOnClickListener(new View.OnClickListener(this) {
            public final m52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m52 m52Var = this.b;
                switch (b) {
                    case 0:
                        m52Var.r0();
                        return;
                    case 1:
                        m52Var.r0();
                        return;
                    case 2:
                        m52Var.r0();
                        return;
                    case 3:
                        m52Var.w0();
                        return;
                    case 4:
                        m52Var.r0();
                        return;
                    case 5:
                        m52Var.o0();
                        return;
                    default:
                        m52Var.s0();
                        return;
                }
            }
        });
        frameLayout5.addView(h, nqh.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, nqh.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        D0(false, false);
        yv7.f(i).b(this, yv7.i4);
        y0();
        this.a0 = true;
        c.F(i).p0(qzcVar, new i52(this, (byte) 1));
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
        uxb selectedCurrencyRate = getSelectedCurrencyRate();
        if (selectedCurrencyRate != null && !TextUtils.isEmpty(selectedCurrencyRate.decimalSeparator)) {
            return selectedCurrencyRate.decimalSeparator.charAt(0);
        }
        return '.';
    }

    private int getCurrencyFractionDigits() {
        uxb selectedCurrencyRate = getSelectedCurrencyRate();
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
        double d = gj7.w1(this.M).r4.k.i;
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

    private uxb getSelectedCurrencyRate() {
        p63 p63Var = c.F(this.M).h;
        ued f = p63Var.f();
        if (f == null) {
            return null;
        }
        ArrayList<uxb> arrayList = f.rates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            uxb uxbVar = arrayList.get(i);
            i++;
            uxb uxbVar2 = uxbVar;
            if (uxbVar2 != null && TextUtils.equals(uxbVar2.currency, p63Var.g())) {
                return uxbVar2;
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
                wqf wqfVar = this.P;
                if (wqfVar.getVisibility() == 0) {
                    f = Math.max(j0, (wqfVar.getScaleY() * (wqfVar.getContentBottom() - wqfVar.getPivotY())) + wqfVar.getPivotY() + j0(wqfVar));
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
        mrf mrfVar = this.j0;
        mrfVar.e(f2, max, z);
        mrfVar.setTranslationY((1.0f - this.B0) * (((this.f0.getHeight() / 2.0f) - mrfVar.getTop()) - (mrfVar.getHeight() / 2.0f)));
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
                tg4.g(e, true);
            }
            this.d0 = null;
        }
        v22 v22Var = this.d;
        v22Var.j2.setDrawGlassTitle(true);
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
        v22Var.j(editTextBoldCursor);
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
                float z2 = rh4.z(this.X0, f2, f, f2);
                float f3 = this.U0;
                float z3 = rh4.z(this.V0, f3, f, f3);
                frameLayout.setTranslationY(z2 - (getBottomYOnScreen() - frameLayout.getTranslationY()));
                wqf wqfVar = this.P;
                wqfVar.setTranslationY(z3 - (j0(wqfVar) - wqfVar.getTranslationY()));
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
        v61 v61Var = this.D0;
        v61Var.animate().cancel();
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
            v61Var.setVisibility(i);
            v61Var.setAlpha(f2);
            v61Var.setScaleX(f);
            v61Var.setScaleY(f);
            textView.setTranslationY(f3);
            textView2.setTranslationY(f3);
            return;
        }
        v61Var.setVisibility(0);
        ViewPropertyAnimator duration = v61Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
        h63 h63Var = h63.h;
        duration.setInterpolator(h63Var).withEndAction(new f52(this, (byte) 1)).start();
        textView.animate().translationY(f3).setDuration(320L).setInterpolator(h63Var).start();
        textView2.animate().translationY(f3).setDuration(320L).setInterpolator(h63Var).start();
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
            post(new f52(this, (byte) 6));
        }
        this.P0 = false;
        d0();
        float bottomYOnScreen = getBottomYOnScreen();
        FrameLayout frameLayout = this.y0;
        frameLayout.setTranslationY(this.X0 - (bottomYOnScreen - frameLayout.getTranslationY()));
        wqf wqfVar = this.P;
        wqfVar.setTranslationY(this.V0 - (j0(wqfVar) - wqfVar.getTranslationY()));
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
        wqf wqfVar = this.P;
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
                j0 = j0(wqfVar);
            }
            this.U0 = j0;
            int i = this.p1;
            if (i >= 0) {
                f2 = i - frameLayout.getTop();
            }
            this.q1 = f2;
        }
        this.X0 = getBottomYOnScreen() - this.y0.getTranslationY();
        this.V0 = j0(wqfVar) - wqfVar.getTranslationY();
        C0();
    }

    @Override
    public final void J(int i) {
        if (i == 2) {
            cof.Y0(this.M, this.c, getContext());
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
        v22 v22Var = this.d;
        if (v22Var.B2.J() > nm.M(20.0f)) {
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
            v22Var.M = false;
        } else if (v22Var.l()) {
            i3 = (int) (i2 / 3.5f);
            v22Var.M = true;
        } else {
            i3 = (i2 / 5) << 1;
            v22Var.M = true;
        }
        int d = h50.d(1.0f, i3, 0) + v22Var.W.c;
        FrameLayout frameLayout = this.O;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int e = ss6.e(4.0f, d - v22Var.W.c, 0);
        wqf wqfVar = this.P;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) wqfVar.getLayoutParams();
        if (this.N0) {
            M2 = nm.M(4.0f) + a.getCurrentActionBarHeight();
        } else {
            M2 = e - nm.M(4.0f);
        }
        int max = Math.max(0, M2);
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            wqfVar.setLayoutParams(layoutParams3);
        }
        z0();
    }

    @Override
    public final void T(j22 j22Var) {
        Activity X;
        e0();
        Activity activity = this.d0;
        v22 v22Var = this.d;
        if (activity == null && !v22Var.m() && Math.min(v22Var.j0, v22Var.k0) < nm.M(700.0f) && (X = nm.X(getContext())) != null) {
            try {
                this.e0 = X.getRequestedOrientation();
                X.setRequestedOrientation(1);
                this.d0 = X;
            } catch (Exception e) {
                tg4.g(e, true);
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
        wqf wqfVar = this.P;
        wqfVar.setTranslationY(0.0f);
        wqfVar.setAlpha(1.0f);
        this.R0 = false;
        v22Var.j2.setTitle(ki6.M0(2131742438, null));
        v22Var.j2.setDrawGlassTitle(false);
        this.Q.setVisibility(0);
        editTextBoldCursor.clearFocus();
        n0();
        mrf mrfVar = this.j0;
        if (mrfVar.getDiamondView().f == null) {
            f = 1.0f;
        }
        this.C0 = f;
        this.B0 = f;
        B0();
        if (this.B0 < 1.0f) {
            mrfVar.getDiamondView().l(new f52(this, (byte) 5));
        }
    }

    @Override
    public final void U() {
        this.Z0 = true;
        post(new f52(this, (byte) 0));
    }

    @Override
    public final boolean Y() {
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
        if (i == yv7.i4) {
            boolean z = this.w0;
            x0();
            if (z != this.w0) {
                n0();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        n52 n52Var = this.d.l2;
        A0();
        if (this.A0 != null || this.B0 < 1.0f) {
            B0();
        }
        super.dispatchDraw(canvas);
        q0();
    }

    public final void e0() {
        this.j0.getDiamondView().l(null);
        xxa xxaVar = this.A0;
        if (xxaVar != null) {
            xxaVar.d();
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
        return aje.u0(aje.X5, this.c);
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
            wie wieVar = this.c;
            if (r7Var != null) {
                r7Var.setIconColor(aje.u0(aje.A6, wieVar));
            }
            ShapeDrawable shapeDrawable = this.S;
            if (shapeDrawable != null) {
                aje.B1(aje.q1(0.08f, aje.u0(aje.t6, wieVar)), shapeDrawable);
                vo voVar = this.l0;
                if (voVar != null) {
                    voVar.invalidate();
                }
            }
            x97 x97Var = this.T;
            if (x97Var != null) {
                int u0 = aje.u0(aje.Tl, wieVar);
                x97Var.c.setColor(u0);
                x97Var.w = Integer.valueOf(u0);
                TextView textView = this.m0;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            so2 so2Var = this.U;
            if (so2Var != null) {
                so2Var.y = aje.u0(aje.xi, wieVar);
                kd6 kd6Var = this.n0;
                if (kd6Var != null) {
                    kd6Var.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
            r45 r45Var = this.x0;
            byte[] bArr = null;
            if (r45Var != null) {
                r45Var.run();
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
                this.x0 = F.n(str, max, str2, bArr, new i52(this, (byte) 0));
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
            v22 v22Var = this.d;
            if (!v22Var.Q) {
                if (!this.Z0) {
                    this.a1 = true;
                    return;
                }
                this.a1 = false;
                EditTextBoldCursor editTextBoldCursor = this.k0;
                editTextBoldCursor.setFocusableInTouchMode(true);
                editTextBoldCursor.setShowSoftInputOnFocus(true);
                v22Var.A0(editTextBoldCursor, true);
                editTextBoldCursor.requestFocus();
                v22Var.v(editTextBoldCursor);
                editTextBoldCursor.postDelayed(new f52(this, (byte) 3), 220L);
            }
        }
    }

    @Override
    public final boolean s() {
        v22 v22Var = this.d;
        if (v22Var.B2.J() <= nm.M(20.0f)) {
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
        v22Var.j(editTextBoldCursor);
        return true;
    }

    public final void s0() {
        boolean z;
        String i0;
        v61 v61Var = this.D0;
        if (v61Var.h0 && !v61Var.U) {
            c F = c.F(this.M);
            long gramNanoAmount = getGramNanoAmount();
            long C = F.C();
            if (WalletEngine2.isValidAddress(this.V) && gramNanoAmount > 0) {
                long f = gj7.w1(this.M).r4.E0.f();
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
                    kd6 kd6Var = this.n0;
                    int i2 = -this.K0;
                    this.K0 = i2;
                    nm.F3(i2, kd6Var, null);
                } else {
                    gj7 w1 = gj7.w1(this.M);
                    long Q1 = w1.Q1(this.N.id);
                    if (w1.r4.D0.f && Q1 > 0 && (gramNanoAmount / 1.0E9d) * w1.r4.k.i < (Q1 / 1000.0d) * w1.r4.I3.i) {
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
                    qzc qzcVar = this.N;
                    String str = this.V;
                    String str2 = this.H0;
                    if (this.I0) {
                        bArr = getPublicKey();
                    }
                    F.u0(qzcVar, str, gramNanoAmount, str2, bArr, null, null, new d8f(this) {
                        public final m52 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            m52 m52Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    v61 v61Var2 = m52Var.D0;
                                    v22 v22Var = m52Var.d;
                                    if (!m52Var.c0 && !v22Var.Q) {
                                        if (c.P(str3)) {
                                            v61Var2.setLoading(false);
                                            m52Var.b1 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            v22Var.dismiss();
                                            return;
                                        } else {
                                            v61Var2.setLoading(false);
                                            m52Var.b1 = false;
                                            u41.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    m52Var.d1 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    }, new d8f(this) {
                        public final m52 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            m52 m52Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    v61 v61Var2 = m52Var.D0;
                                    v22 v22Var = m52Var.d;
                                    if (!m52Var.c0 && !v22Var.Q) {
                                        if (c.P(str3)) {
                                            v61Var2.setLoading(false);
                                            m52Var.b1 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            v22Var.dismiss();
                                            return;
                                        } else {
                                            v61Var2.setLoading(false);
                                            m52Var.b1 = false;
                                            u41.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    m52Var.d1 = (TL_wallet.walletTransaction) obj;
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
        kd6 kd6Var = this.n0;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ki6.M0(2131742526, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ki6.M0(2131742580, null));
            spannableStringBuilder.append((CharSequence) " >");
            so2 so2Var = new so2(2131232728, 0);
            so2Var.y = aje.u0(aje.xi, this.c);
            float O = nm.O(0.66f);
            so2Var.r = 0.0f;
            so2Var.s = O;
            this.U = so2Var;
            spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new r41(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            kd6Var.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = kd6Var.animate();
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(h63.h).start();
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
        wof wofVar = this.e1;
        if (wofVar != null) {
            AnimatorSet animatorSet = wofVar.m;
            if (!wofVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    wofVar.a(false);
                }
            }
            this.e1 = null;
        }
        asf asfVar = this.f1;
        if (asfVar != null) {
            AnimatorSet animatorSet2 = asfVar.m;
            if (!asfVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    asfVar.b();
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
                tg4.g(e, true);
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
        r45 r45Var = this.x0;
        if (r45Var != null) {
            r45Var.run();
            this.x0 = null;
        }
        yv7.f(this.M).n(this, yv7.i4);
        v22 v22Var = this.d;
        v22Var.j2.y().removeView(this.Q);
        v22Var.j(this.k0);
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
        long f = gj7.w1(i).r4.E0.f();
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
        v61 v61Var = this.D0;
        v61Var.setLoading(z3);
        if (TextUtils.isEmpty(gramsText)) {
            V = ki6.M0(2131742442, null);
        } else {
            V = ki6.V(null, null, 2131742443, c.z(gramsText));
        }
        v61Var.i(V, true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z5 = !isEmpty;
        if (!isEmpty && z && !this.b0) {
            z4 = true;
        }
        v61Var.setEnabled(z4);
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
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749175, null));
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
        this.o0.setText(ki6.V(null, null, 2131742629, c.z(c.v(F.C(), true))));
        long f2 = gj7.w1(i).r4.E0.f();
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
                this.u0.setInterpolator(h63.h);
                this.u0.addUpdateListener(new ht1(this, (byte) 6));
                this.u0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.v0;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.p0;
        if (i2 >= 0) {
            textView.setText(ki6.V(null, null, 2131742514, c.y(j, false)));
        } else {
            textView.setText(ki6.V(null, null, 2131742514, this.q0));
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
                    public final m52 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        m52 m52Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = m52Var.g0;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = m52Var.i0;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                h63 h63Var = h63.h;
                duration.setInterpolator(h63Var).start();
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
                    public final m52 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        m52 m52Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = m52Var.g0;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = m52Var.i0;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(h63Var).start();
            }
        }
    }
}
