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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class r72 extends m42 implements r28 {
    public h8b A0;
    public float B0;
    public float C0;
    public final d81 D0;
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
    public final TLRPC.User N;
    public boolean N0;
    public final FrameLayout O;
    public float O0;
    public final tfd P;
    public boolean P0;
    public final t7 Q;
    public boolean Q0;
    public final t7 R;
    public boolean R0;
    public final ShapeDrawable S;
    public float S0;
    public final qg7 T;
    public float T0;
    public nr2 U;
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
    public jv c1;
    public Activity d0;
    public TL_wallet.walletTransaction d1;
    public int e0;
    public sdd e1;
    public final n72 f0;
    public xgd f1;
    public final LinearLayout g0;
    public boolean g1;
    public final FrameLayout h0;
    public ef h1;
    public final TextView i0;
    public boolean i1;
    public final jgd j0;
    public DecimalFormat j1;
    public final EditTextBoldCursor k0;
    public boolean k1;
    public final kp l0;
    public boolean l1;
    public final TextView m0;
    public float m1;
    public final tj6 n0;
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
    public w85 x0;
    public final FrameLayout y0;
    public final FrameLayout z0;

    public r72(y42 y42Var, Context context, int i, TLRPC.User user, z6c z6cVar) {
        super(y42Var, z6cVar, context);
        this.v0 = -1L;
        this.B0 = 1.0f;
        this.C0 = 1.0f;
        this.I0 = true;
        this.K0 = 6;
        this.M0 = new int[2];
        this.p1 = -1;
        this.M = i;
        this.N = user;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, eff.e(-1, -1, 55));
        t7 a = this.d.j2.z().a(31, 2131231253);
        this.Q = a;
        a.setContentDescription(uo6.M0(2131754834, null));
        a.e(2, 2131232059, uo6.M0(2131742580, null));
        a.e(3, 2131231791, uo6.M0(2131742649, null));
        a.setVisibility(8);
        t7 t7Var = new t7(context, null, 0, d7c.u0(d7c.A6, this.c), false, z6cVar);
        this.R = t7Var;
        t7Var.setIcon(2131231253);
        t7Var.setContentDescription(uo6.M0(2131754834, null));
        int i2 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i2, this.c), 1, -1);
        b8c M = f8c.M(i2);
        t7Var.setBackground(d0);
        f8c.j(t7Var, d0, null, M, z6cVar);
        t7Var.setOnClickListener(new wf(this, z6cVar, i, (byte) 5));
        tfd tfdVar = new tfd(z6cVar, context, new a12(this, user, (byte) 17), new a12(this, z6cVar, (byte) 18));
        this.P = tfdVar;
        tfdVar.a(this.V, user);
        addView(tfdVar, eff.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, eff.e(-1, -1, 55));
        ?? linearLayout = new LinearLayout(context);
        this.f0 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final r72 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r72 r72Var = this.b;
                switch (b) {
                    case 0:
                        r72Var.q0();
                        return;
                    case 1:
                        r72Var.n0();
                        return;
                    case 2:
                        r72Var.r0();
                        return;
                    case 3:
                        r72Var.q0();
                        return;
                    case 4:
                        r72Var.q0();
                        return;
                    case 5:
                        r72Var.q0();
                        return;
                    default:
                        r72Var.w0();
                        return;
                }
            }
        });
        frameLayout2.addView((View) linearLayout, eff.e(-1, -2, 17));
        jgd jgdVar = new jgd(0, z6cVar, context);
        this.j0 = jgdVar;
        jgdVar.setOnClickListener(new View.OnClickListener(this) {
            public final r72 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r72 r72Var = this.b;
                switch (b) {
                    case 0:
                        r72Var.q0();
                        return;
                    case 1:
                        r72Var.n0();
                        return;
                    case 2:
                        r72Var.r0();
                        return;
                    case 3:
                        r72Var.q0();
                        return;
                    case 4:
                        r72Var.q0();
                        return;
                    case 5:
                        r72Var.q0();
                        return;
                    default:
                        r72Var.w0();
                        return;
                }
            }
        });
        linearLayout.addView(jgdVar, eff.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = jgdVar.getEditText();
        this.k0 = editText;
        editText.setFilters(new InputFilter[]{new i72(this, (byte) 0)});
        editText.setImeOptions(33554438);
        editText.setOnTouchListener(new c7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) {
            public final r72 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r72 r72Var = this.b;
                switch (b) {
                    case 0:
                        r72Var.q0();
                        return;
                    case 1:
                        r72Var.n0();
                        return;
                    case 2:
                        r72Var.r0();
                        return;
                    case 3:
                        r72Var.q0();
                        return;
                    case 4:
                        r72Var.q0();
                        return;
                    case 5:
                        r72Var.q0();
                        return;
                    default:
                        r72Var.w0();
                        return;
                }
            }
        });
        editText.setOnEditorActionListener(new t6(this, (byte) 7));
        editText.addTextChangedListener(new o72(this));
        SpannableString spannableString = new SpannableString("⇅");
        this.F0 = spannableString;
        nr2 nr2Var = new nr2(2131232855, 0);
        nr2Var.x = 0.72f;
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.G0 = spannableString2;
        nr2 nr2Var2 = new nr2(2131232859, 0);
        nr2Var2.d = false;
        spannableString2.setSpan(nr2Var2, 0, spannableString2.length(), 33);
        kp kpVar = new kp(context, false, true, true, true, true);
        this.l0 = kpVar;
        kpVar.c.m(0.35f, 320L, 3.5f, k93.h);
        kpVar.setScaleProperty(0.35f);
        kpVar.setText(g0(c.F(i), 0L));
        int i3 = d7c.X5;
        int i4 = d7c.t6;
        b8c p = f8c.p(i3, i4);
        f8c.m(kpVar, p.a, p.b, 4, 0.0f, z6cVar);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.r1("fonts/gram.ttf"));
        kpVar.setGravity(17);
        kpVar.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        kpVar.setAllowCancel(true);
        ShapeDrawable Z = d7c.Z(cn.M(14.0f), d7c.q1(0.08f, d7c.u0(i4, this.c)));
        this.S = Z;
        kpVar.setSizeableBackground(Z);
        linearLayout.addView(kpVar, eff.t(-2, 28, 49, 0, 8, 0, 0));
        slf.a(kpVar);
        kpVar.setOnClickListener(new View.OnClickListener(this) {
            public final r72 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r72 r72Var = this.b;
                switch (b) {
                    case 0:
                        r72Var.q0();
                        return;
                    case 1:
                        r72Var.n0();
                        return;
                    case 2:
                        r72Var.r0();
                        return;
                    case 3:
                        r72Var.q0();
                        return;
                    case 4:
                        r72Var.q0();
                        return;
                    case 5:
                        r72Var.q0();
                        return;
                    default:
                        r72Var.w0();
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.h0 = frameLayout3;
        linearLayout.addView(frameLayout3, eff.r(-2, -2, 49));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.g0 = linearLayout2;
        linearLayout2.setOrientation(1);
        frameLayout3.addView(linearLayout2, eff.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.i0 = textView;
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, i4, z6cVar);
        textView.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        hd9.p(textView, 17, null, 2131742367);
        frameLayout3.addView(textView, eff.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        slf.a(textView);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final r72 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r72 r72Var = this.b;
                switch (b) {
                    case 0:
                        r72Var.q0();
                        return;
                    case 1:
                        r72Var.n0();
                        return;
                    case 2:
                        r72Var.r0();
                        return;
                    case 3:
                        r72Var.q0();
                        return;
                    case 4:
                        r72Var.q0();
                        return;
                    case 5:
                        r72Var.q0();
                        return;
                    default:
                        r72Var.w0();
                        return;
                }
            }
        });
        linearLayout2.setVisibility(4);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setScaleX(0.8f);
        linearLayout2.setScaleY(0.8f);
        textView.setVisibility(0);
        textView.setAlpha(1.0f);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        this.i1 = false;
        TextView textView2 = new TextView(context);
        this.m0 = textView2;
        qg7 qg7Var = new qg7(0, true, false, null);
        this.T = qg7Var;
        qg7Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = qg7Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, cn.O(0.5f)));
        int i5 = d7c.Tl;
        paint.setColor(d7c.u0(i5, this.c));
        qg7Var.w = Integer.valueOf(d7c.u0(i5, this.c));
        textView2.setPadding(cn.M(15.0f), cn.M(7.0f), cn.M(19.0f), cn.M(8.0f));
        textView2.setBackground(qg7Var);
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, i4, z6cVar);
        textView2.setTypeface(cn.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout2.addView(textView2, eff.t(-2, -2, 49, 32, 12, 32, 0));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final r72 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r72 r72Var = this.b;
                switch (b) {
                    case 0:
                        r72Var.q0();
                        return;
                    case 1:
                        r72Var.n0();
                        return;
                    case 2:
                        r72Var.r0();
                        return;
                    case 3:
                        r72Var.q0();
                        return;
                    case 4:
                        r72Var.q0();
                        return;
                    case 5:
                        r72Var.q0();
                        return;
                    default:
                        r72Var.w0();
                        return;
                }
            }
        });
        slf.b(textView2, 0.02f, 1.2f);
        tj6 tj6Var = new tj6(context, z6cVar);
        this.n0 = tj6Var;
        f8c.X(tj6Var, d7c.k7, z6cVar);
        f8c.G(tj6Var, d7c.xi, z6cVar);
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setGravity(17);
        tj6Var.setTypeface(cn.o());
        tj6Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        t0(false);
        linearLayout2.addView(tj6Var, eff.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.y0 = frameLayout4;
        frameLayout4.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.z0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, eff.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.o0 = textView3;
        f8c.X(textView3, i4, z6cVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, eff.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.p0 = textView4;
        f8c.X(textView4, i4, z6cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, eff.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(uo6.M0(2131748418, null));
        this.q0 = spannableString3;
        spannableString3.setSpan(new do6(cn.M(80.0f), textView4), 0, spannableString3.length(), 33);
        d81 g = bxb.g(24, z6cVar, context, true);
        this.D0 = g;
        g.setText(uo6.M0(2131742442, null));
        g.setEnabled(false);
        g.setOnClickListener(new View.OnClickListener(this) {
            public final r72 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r72 r72Var = this.b;
                switch (b) {
                    case 0:
                        r72Var.q0();
                        return;
                    case 1:
                        r72Var.n0();
                        return;
                    case 2:
                        r72Var.r0();
                        return;
                    case 3:
                        r72Var.q0();
                        return;
                    case 4:
                        r72Var.q0();
                        return;
                    case 5:
                        r72Var.q0();
                        return;
                    default:
                        r72Var.w0();
                        return;
                }
            }
        });
        frameLayout5.addView(g, eff.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, eff.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        D0(false, false);
        v28.f(i).b(this, v28.i4);
        y0();
        this.a0 = true;
        c.F(i).q0(user, new k72(this, (byte) 0));
    }

    public static int f0(BigDecimal bigDecimal) {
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
        return i0(this.y0);
    }

    private char getCurrencyDecimalSeparator() {
        TL_wallet.currencyRate selectedCurrencyRate = getSelectedCurrencyRate();
        if (selectedCurrencyRate != null && !TextUtils.isEmpty(selectedCurrencyRate.decimalSeparator)) {
            return selectedCurrencyRate.decimalSeparator.charAt(0);
        }
        return '.';
    }

    private int getCurrencyFractionDigits() {
        TL_wallet.currencyRate selectedCurrencyRate = getSelectedCurrencyRate();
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
        double d = cq7.w1(this.M).r4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    private long getGramNanoAmount() {
        BigDecimal o0 = o0(this.k0.getText().toString());
        if (this.J0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            if (currencyPerGram.signum() <= 0) {
                return 0L;
            }
            o0 = o0.divide(currencyPerGram, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = o0.movePointRight(9).toBigInteger();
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

    private TL_wallet.currencyRate getSelectedCurrencyRate() {
        s93 s93Var = c.F(this.M).h;
        TL_wallet.currencyRates f = s93Var.f();
        if (f == null) {
            return null;
        }
        ArrayList<TL_wallet.currencyRate> arrayList = f.rates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_wallet.currencyRate currencyrate = arrayList.get(i);
            i++;
            TL_wallet.currencyRate currencyrate2 = currencyrate;
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, s93Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public static String h0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal o0(String str) {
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

    public static void s0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    public final void A0() {
        float f;
        View view = this.f0;
        if (view.getHeight() > 0) {
            FrameLayout frameLayout = this.y0;
            if (frameLayout.getHeight() > 0) {
                View view2 = this.O;
                float i0 = i0(view2);
                tfd tfdVar = this.P;
                if (tfdVar.getVisibility() == 0) {
                    f = Math.max(i0, (tfdVar.getScaleY() * (tfdVar.getContentBottom() - tfdVar.getPivotY())) + tfdVar.getPivotY() + i0(tfdVar));
                } else {
                    f = i0;
                }
                float max = Math.max(0.0f, Math.min(Math.min(Math.min((i0 + view2.getHeight()) - ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin, j0(this.o0)), j0(this.p0)), j0(this.D0)) - f);
                float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(cn.M(12.0f), max / 4.0f) * 2.0f)) / view.getHeight());
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
                view.setScaleX(min);
                view.setScaleY(min);
                float f2 = (max / 2.0f) + f;
                view.setTranslationY(f2 - ((view.getHeight() / 2.0f) + (i0(view) - view.getTranslationY())));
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
        jgd jgdVar = this.j0;
        jgdVar.e(f2, max, z);
        jgdVar.setTranslationY((1.0f - this.B0) * (((this.f0.getHeight() / 2.0f) - jgdVar.getTop()) - (jgdVar.getHeight() / 2.0f)));
        float f3 = this.C0;
        kp kpVar = this.l0;
        kpVar.setAlpha(f3);
        kpVar.setTranslationY(cn.M(16.0f) * f);
        float f4 = this.C0;
        FrameLayout frameLayout = this.h0;
        frameLayout.setAlpha(f4);
        frameLayout.setTranslationY(cn.M(16.0f) * f);
        float f5 = this.C0;
        FrameLayout frameLayout2 = this.z0;
        frameLayout2.setAlpha(f5);
        frameLayout2.setTranslationY(cn.M(24.0f) * f);
    }

    public final void C0() {
        c0();
        if (this.P0 && this.f0.getHeight() > 0) {
            FrameLayout frameLayout = this.y0;
            if (frameLayout.getHeight() > 0) {
                boolean z = this.Q0;
                float f = this.O0;
                if (!z) {
                    f = 1.0f - f;
                }
                float f2 = this.W0;
                float z2 = pl4.z(this.X0, f2, f, f2);
                float f3 = this.U0;
                float z3 = pl4.z(this.V0, f3, f, f3);
                frameLayout.setTranslationY(z2 - (getBottomYOnScreen() - frameLayout.getTranslationY()));
                tfd tfdVar = this.P;
                tfdVar.setTranslationY(z3 - (i0(tfdVar) - tfdVar.getTranslationY()));
                A0();
            }
        }
    }

    @Override
    public final void D() {
        d0();
        Activity activity = this.d0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.e0);
            } catch (Exception e) {
                rk4.g(e, true);
            }
            this.d0 = null;
        }
        y42 y42Var = this.d;
        y42Var.j2.setDrawGlassTitle(true);
        this.Z0 = false;
        this.a1 = false;
        jv jvVar = this.c1;
        if (jvVar != null) {
            removeCallbacks(jvVar);
            this.c1 = null;
        }
        ef efVar = this.h1;
        if (efVar != null) {
            efVar.dismiss();
        }
        this.Q.setVisibility(8);
        EditTextBoldCursor editTextBoldCursor = this.k0;
        y42Var.j(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void D0(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2 && this.E0 == z) {
            return;
        }
        this.E0 = z;
        d81 d81Var = this.D0;
        d81Var.animate().cancel();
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
            f3 = cn.M(60.0f);
        }
        int i = 0;
        if (!z2) {
            if (!z) {
                i = 4;
            }
            d81Var.setVisibility(i);
            d81Var.setAlpha(f2);
            d81Var.setScaleX(f);
            d81Var.setScaleY(f);
            textView.setTranslationY(f3);
            textView2.setTranslationY(f3);
            return;
        }
        d81Var.setVisibility(0);
        ViewPropertyAnimator duration = d81Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
        k93 k93Var = k93.h;
        duration.setInterpolator(k93Var).withEndAction(new g72(this, (byte) 0)).start();
        textView.animate().translationY(f3).setDuration(320L).setInterpolator(k93Var).start();
        textView2.animate().translationY(f3).setDuration(320L).setInterpolator(k93Var).start();
    }

    @Override
    public final void G(float f, float f2) {
        this.O0 = f;
        C0();
        this.m1 = getBottomYOnScreen();
        this.n1 = i0(this.P);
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
            post(new g72(this, (byte) 5));
        }
        this.P0 = false;
        c0();
        float bottomYOnScreen = getBottomYOnScreen();
        FrameLayout frameLayout = this.y0;
        frameLayout.setTranslationY(this.X0 - (bottomYOnScreen - frameLayout.getTranslationY()));
        tfd tfdVar = this.P;
        tfdVar.setTranslationY(this.V0 - (i0(tfdVar) - tfdVar.getTranslationY()));
        this.Y0 = true;
        requestLayout();
    }

    @Override
    public final void I(boolean z) {
        float f;
        float bottomYOnScreen;
        float i0;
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
        tfd tfdVar = this.P;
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
                i0 = this.T0;
            } else {
                i0 = i0(tfdVar);
            }
            this.U0 = i0;
            int i = this.p1;
            if (i >= 0) {
                f2 = i - frameLayout.getTop();
            }
            this.q1 = f2;
        }
        this.X0 = getBottomYOnScreen() - this.y0.getTranslationY();
        this.V0 = i0(tfdVar) - tfdVar.getTranslationY();
        C0();
    }

    @Override
    public final void J(int i) {
        if (i == 2) {
            ycd.Y0(this.M, this.c, getContext());
        } else if (i == 3) {
            n0();
        }
    }

    @Override
    public final void L() {
        d0();
        v0();
    }

    @Override
    public final void M(int i, int i2) {
        boolean z;
        int M;
        int i3;
        int M2;
        y42 y42Var = this.d;
        if (y42Var.B2.J() > cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.N0 = z;
        this.n = z;
        if (z) {
            M = 0;
        } else {
            M = cn.M(70.0f);
        }
        int round = Math.round(cn.M(32.0f) * this.t0) + cn.M(92.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y0.getLayoutParams();
        layoutParams.height = round;
        layoutParams.bottomMargin = M;
        if (this.N0) {
            i3 = cn.M(56.0f);
            y42Var.M = false;
        } else if (y42Var.l()) {
            i3 = (int) (i2 / 3.5f);
            y42Var.M = true;
        } else {
            i3 = (i2 / 5) << 1;
            y42Var.M = true;
        }
        int d = y50.d(1.0f, i3, 0) + y42Var.W.c;
        FrameLayout frameLayout = this.O;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int d2 = jz6.d(4.0f, d - y42Var.W.c, 0);
        tfd tfdVar = this.P;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) tfdVar.getLayoutParams();
        if (this.N0) {
            M2 = cn.M(4.0f) + a.getCurrentActionBarHeight();
        } else {
            M2 = d2 - cn.M(4.0f);
        }
        int max = Math.max(0, M2);
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            tfdVar.setLayoutParams(layoutParams3);
        }
        z0();
    }

    @Override
    public final void T(m42 m42Var) {
        Activity X;
        d0();
        Activity activity = this.d0;
        y42 y42Var = this.d;
        if (activity == null && !y42Var.m() && Math.min(y42Var.j0, y42Var.k0) < cn.M(700.0f) && (X = cn.X(getContext())) != null) {
            try {
                this.e0 = X.getRequestedOrientation();
                X.setRequestedOrientation(1);
                this.d0 = X;
            } catch (Exception e) {
                rk4.g(e, true);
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
        tfd tfdVar = this.P;
        tfdVar.setTranslationY(0.0f);
        tfdVar.setAlpha(1.0f);
        this.R0 = false;
        y42Var.j2.setTitle(uo6.M0(2131742438, null));
        y42Var.j2.setDrawGlassTitle(false);
        this.Q.setVisibility(0);
        editTextBoldCursor.clearFocus();
        m0();
        jgd jgdVar = this.j0;
        if (jgdVar.getDiamondView().f == null) {
            f = 1.0f;
        }
        this.C0 = f;
        this.B0 = f;
        B0();
        if (this.B0 < 1.0f) {
            jgdVar.getDiamondView().l(new g72(this, (byte) 4));
        }
    }

    @Override
    public final void U() {
        this.Z0 = true;
        post(new g72(this, (byte) 6));
    }

    @Override
    public final boolean Y() {
        return !this.b1;
    }

    public final void c0() {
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

    public final void d0() {
        this.j0.getDiamondView().l(null);
        h8b h8bVar = this.A0;
        if (h8bVar != null) {
            h8bVar.d();
        }
        this.B0 = 1.0f;
        B0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.i4) {
            boolean z = this.w0;
            x0();
            if (z != this.w0) {
                m0();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s72 s72Var = this.d.l2;
        A0();
        if (this.A0 != null || this.B0 < 1.0f) {
            B0();
        }
        super.dispatchDraw(canvas);
        p0();
    }

    public final String e0(long j, BigDecimal bigDecimal) {
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        int max = Math.max(0, Math.min(getCurrencyFractionDigits(), 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int f0 = f0(bigDecimal);
        if (scale.scale() > f0) {
            scale = scale.setScale(f0, RoundingMode.DOWN);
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

    public final SpannableStringBuilder g0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        s0(spannableStringBuilder, length, spannableStringBuilder.length(), getCurrencyDecimalSeparator());
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.F0);
    }

    @Override
    public int getButtonsHideOffset() {
        return cn.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        FrameLayout frameLayout = this.O;
        int top = frameLayout.getTop() + ((int) frameLayout.getTranslationY());
        if (top <= 0) {
            top = getListTopPadding();
        }
        return cn.M(13.0f) + Math.max(0, top - (cn.M(12.0f) + this.d.W.c));
    }

    @Override
    public int getCustomBackground() {
        return d7c.u0(d7c.X5, this.c);
    }

    @Override
    public int getFirstOffset() {
        return cn.M(5.0f) + getListTopPadding();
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

    @Override
    public final void i() {
        try {
            t7 t7Var = this.R;
            z6c z6cVar = this.c;
            if (t7Var != null) {
                t7Var.setIconColor(d7c.u0(d7c.A6, z6cVar));
            }
            ShapeDrawable shapeDrawable = this.S;
            if (shapeDrawable != null) {
                d7c.B1(d7c.q1(0.08f, d7c.u0(d7c.t6, z6cVar)), shapeDrawable);
                kp kpVar = this.l0;
                if (kpVar != null) {
                    kpVar.invalidate();
                }
            }
            qg7 qg7Var = this.T;
            if (qg7Var != null) {
                int u0 = d7c.u0(d7c.Tl, z6cVar);
                qg7Var.c.setColor(u0);
                qg7Var.w = Integer.valueOf(u0);
                TextView textView = this.m0;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            nr2 nr2Var = this.U;
            if (nr2Var != null) {
                nr2Var.y = d7c.u0(d7c.xi, z6cVar);
                tj6 tj6Var = this.n0;
                if (tj6Var != null) {
                    tj6Var.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final float i0(View view) {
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

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.P);
    }

    public final float j0(View view) {
        if (view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            return ((1.0f - view.getScaleY()) * view.getPivotY()) + (i0(view) - this.z0.getTranslationY());
        }
        return Float.POSITIVE_INFINITY;
    }

    public final CharSequence k0(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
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
            i5 = f0(currencyPerGram);
        }
        int max = Math.max(sb2.indexOf(46), sb2.indexOf(44));
        if (max >= 0 && (sb2.length() - max) - 1 > i5) {
            return spanned.subSequence(i3, i4);
        }
        if (o0(sb2).compareTo(valueOf) > 0) {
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

    public final void l0(ValueAnimator valueAnimator) {
        setFeeVisibilityProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void m0() {
        if (!this.c0 && !TextUtils.isEmpty(this.V)) {
            w85 w85Var = this.x0;
            byte[] bArr = null;
            if (w85Var != null) {
                w85Var.run();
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
                this.x0 = F.n(str, max, str2, bArr, new k72(this, (byte) 1));
            }
        }
    }

    public final void n0() {
        if (!this.c0 && !this.b1 && this.c1 == null && this.h1 == null) {
            q0();
            jv jvVar = new jv(this, SystemClock.uptimeMillis() + 1500, (byte) 7);
            this.c1 = jvVar;
            post(jvVar);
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
            p0();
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

    public final void p0() {
        if (this.Z0 && !this.P0 && !this.Y0 && isAttachedToWindow() && Math.abs(getTranslationY()) < 0.5f && this.f0.getHeight() > 0 && this.y0.getHeight() > 0) {
            this.S0 = getBottomYOnScreen();
            this.T0 = i0(this.P);
            this.p1 = this.O.getTop();
            this.R0 = true;
        }
    }

    public final void q0() {
        if (!this.c0 && !this.b1) {
            y42 y42Var = this.d;
            if (!y42Var.Q) {
                if (!this.Z0) {
                    this.a1 = true;
                    return;
                }
                this.a1 = false;
                EditTextBoldCursor editTextBoldCursor = this.k0;
                editTextBoldCursor.setFocusableInTouchMode(true);
                editTextBoldCursor.setShowSoftInputOnFocus(true);
                y42Var.A0(editTextBoldCursor, true);
                editTextBoldCursor.requestFocus();
                y42Var.v(editTextBoldCursor);
                editTextBoldCursor.postDelayed(new g72(this, (byte) 2), 220L);
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0() {
        boolean z;
        String h0;
        d81 d81Var = this.D0;
        if (d81Var.h0 && !d81Var.U) {
            c F = c.F(this.M);
            long gramNanoAmount = getGramNanoAmount();
            long C = F.C();
            if (WalletEngine2.isValidAddress(this.V) && gramNanoAmount > 0) {
                long f = cq7.w1(this.M).r4.D0.f();
                byte[] bArr = null;
                if (gramNanoAmount < f) {
                    if (this.J0) {
                        h0 = e0(f, getCurrencyPerGram());
                    } else {
                        h0 = h0(f);
                    }
                    this.k0.setText(h0);
                    this.k0.setSelection(h0.length());
                    EditTextBoldCursor editTextBoldCursor = this.k0;
                    int i = -this.K0;
                    this.K0 = i;
                    cn.E3(i, editTextBoldCursor, null);
                } else if (gramNanoAmount > C) {
                    sz0.APP_ERROR.a();
                    tj6 tj6Var = this.n0;
                    int i2 = -this.K0;
                    this.K0 = i2;
                    cn.E3(i2, tj6Var, null);
                } else {
                    cq7 w1 = cq7.w1(this.M);
                    long Q1 = w1.Q1(this.N.id);
                    if (w1.r4.C0.f && Q1 > 0 && (gramNanoAmount / 1.0E9d) * w1.r4.k.i < (Q1 / 1000.0d) * w1.r4.H3.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g1 = z;
                    this.D0.setLoading(true);
                    this.b1 = true;
                    this.a1 = false;
                    jv jvVar = this.c1;
                    if (jvVar != null) {
                        removeCallbacks(jvVar);
                        this.c1 = null;
                    }
                    this.d1 = null;
                    TLRPC.User user = this.N;
                    String str = this.V;
                    String str2 = this.H0;
                    if (this.I0) {
                        bArr = getPublicKey();
                    }
                    F.u0(user, str, gramNanoAmount, str2, bArr, null, null, new cxc(this) {
                        public final r72 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            r72 r72Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    d81 d81Var2 = r72Var.D0;
                                    y42 y42Var = r72Var.d;
                                    if (!r72Var.c0 && !y42Var.Q) {
                                        if (c.P(str3)) {
                                            d81Var2.setLoading(false);
                                            r72Var.b1 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            y42Var.dismiss();
                                            return;
                                        } else {
                                            d81Var2.setLoading(false);
                                            r72Var.b1 = false;
                                            b61.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    r72Var.d1 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    }, new cxc(this) {
                        public final r72 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            r72 r72Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    d81 d81Var2 = r72Var.D0;
                                    y42 y42Var = r72Var.d;
                                    if (!r72Var.c0 && !y42Var.Q) {
                                        if (c.P(str3)) {
                                            d81Var2.setLoading(false);
                                            r72Var.b1 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            y42Var.dismiss();
                                            return;
                                        } else {
                                            d81Var2.setLoading(false);
                                            r72Var.b1 = false;
                                            b61.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    r72Var.d1 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    });
                }
            }
        }
    }

    @Override
    public final boolean s() {
        y42 y42Var = this.d;
        if (y42Var.B2.J() <= cn.M(20.0f)) {
            return false;
        }
        this.a1 = false;
        jv jvVar = this.c1;
        if (jvVar != null) {
            removeCallbacks(jvVar);
            this.c1 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.clearFocus();
        y42Var.j(editTextBoldCursor);
        return true;
    }

    public void setSendTransitionProgress(float f) {
        this.P.setAlpha(1.0f - f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(boolean z) {
        float f;
        float f2 = 0.0f;
        tj6 tj6Var = this.n0;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131742526, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131742580, null));
            spannableStringBuilder.append((CharSequence) " >");
            nr2 nr2Var = new nr2(2131232728, 0);
            nr2Var.y = d7c.u0(d7c.xi, this.c);
            float O = cn.O(0.66f);
            nr2Var.r = 0.0f;
            nr2Var.s = O;
            this.U = nr2Var;
            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new y51(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            tj6Var.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = tj6Var.animate();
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(k93.h).start();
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

    public final void w0() {
        String h0;
        BigDecimal currencyPerGram = getCurrencyPerGram();
        if (!this.J0 && currencyPerGram.signum() <= 0) {
            return;
        }
        long gramNanoAmount = getGramNanoAmount();
        this.J0 = !this.J0;
        this.j0.d(c.F(this.M), this.J0);
        if (gramNanoAmount <= 0) {
            h0 = "";
        } else if (this.J0) {
            h0 = e0(gramNanoAmount, currencyPerGram);
        } else {
            h0 = h0(gramNanoAmount);
        }
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setText(h0);
        editTextBoldCursor.setSelection(h0.length());
    }

    @Override
    public final void x() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        d0();
        sdd sddVar = this.e1;
        if (sddVar != null) {
            AnimatorSet animatorSet = sddVar.m;
            if (!sddVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    sddVar.a(false);
                }
            }
            this.e1 = null;
        }
        xgd xgdVar = this.f1;
        if (xgdVar != null) {
            AnimatorSet animatorSet2 = xgdVar.m;
            if (!xgdVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    xgdVar.b();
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
                rk4.g(e, true);
            }
            this.d0 = null;
        }
        this.g0.animate().cancel();
        this.i0.animate().cancel();
        this.n0.animate().cancel();
        this.D0.animate().cancel();
        this.o0.animate().cancel();
        this.p0.animate().cancel();
        jv jvVar = this.c1;
        if (jvVar != null) {
            removeCallbacks(jvVar);
            this.c1 = null;
        }
        ef efVar = this.h1;
        if (efVar != null) {
            efVar.dismiss();
        }
        w85 w85Var = this.x0;
        if (w85Var != null) {
            w85Var.run();
            this.x0 = null;
        }
        v28.f(this.M).n(this, v28.i4);
        y42 y42Var = this.d;
        y42Var.j2.z().removeView(this.Q);
        y42Var.j(this.k0);
    }

    public final void x0() {
        boolean z;
        boolean z2;
        boolean z3;
        CharSequence V;
        SpannableStringBuilder g0;
        String h0;
        z0();
        int i = this.M;
        c F = c.F(i);
        long C = F.C();
        long gramNanoAmount = getGramNanoAmount();
        long f = cq7.w1(i).r4.D0.f();
        int i2 = (gramNanoAmount > 0L ? 1 : (gramNanoAmount == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.k0;
        if (i2 > 0 && gramNanoAmount < f) {
            if (this.J0) {
                h0 = e0(f, getCurrencyPerGram());
            } else {
                h0 = h0(f);
            }
            editTextBoldCursor.setText(h0);
            editTextBoldCursor.setSelection(h0.length());
            int i3 = -this.K0;
            this.K0 = i3;
            cn.E3(i3, editTextBoldCursor, null);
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
        t0(z2);
        String gramsText = getGramsText();
        if (this.V == null && this.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        d81 d81Var = this.D0;
        d81Var.setLoading(z3);
        if (TextUtils.isEmpty(gramsText)) {
            V = uo6.M0(2131742442, null);
        } else {
            V = uo6.V(null, null, 2131742443, c.z(gramsText));
        }
        d81Var.i(V, true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z5 = !isEmpty;
        if (!isEmpty && z && !this.b0) {
            z4 = true;
        }
        d81Var.setEnabled(z4);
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
            s0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
            spannableStringBuilder.append((CharSequence) " ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749175, null));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
            g0 = spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.F0);
        } else {
            g0 = g0(F, gramNanoAmount);
        }
        this.l0.setText(g0);
    }

    public final void y0() {
        boolean z;
        boolean z2;
        float f;
        int i = this.M;
        c F = c.F(i);
        this.o0.setText(uo6.V(null, null, 2131742629, c.z(c.v(F.C(), true))));
        long f2 = cq7.w1(i).r4.D0.f();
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
                this.u0.setInterpolator(k93.h);
                this.u0.addUpdateListener(new av1(this, (byte) 6));
                this.u0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.v0;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.p0;
        if (i2 >= 0) {
            textView.setText(uo6.V(null, null, 2131742514, c.y(j, false)));
        } else {
            textView.setText(uo6.V(null, null, 2131742514, this.q0));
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
                    public final r72 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        r72 r72Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = r72Var.g0;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = r72Var.i0;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                k93 k93Var = k93.h;
                duration.setInterpolator(k93Var).start();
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
                    public final r72 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        r72 r72Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = r72Var.g0;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = r72Var.i0;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(k93Var).start();
            }
        }
    }
}
