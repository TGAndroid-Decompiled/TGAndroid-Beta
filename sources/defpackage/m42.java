package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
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
public final class m42 extends k12 implements ap7 {
    public float A0;
    public float B0;
    public boolean C0;
    public boolean D0;
    public final ShapeDrawable E;
    public boolean E0;
    public final y47 F;
    public float F0;
    public fn2 G;
    public float G0;
    public String H;
    public float H0;
    public byte[] I;
    public float I0;
    public boolean J;
    public float J0;
    public boolean K;
    public float K0;
    public boolean L;
    public boolean L0;
    public Activity M;
    public boolean M0;
    public int N;
    public boolean N0;
    public final i42 O;
    public boolean O0;
    public final LinearLayout P;
    public jt P0;
    public final FrameLayout Q;
    public TL_wallet.walletTransaction Q0;
    public final TextView R;
    public iuc R0;
    public final ywc S;
    public lxc S0;
    public final EditTextBoldCursor T;
    public boolean T0;
    public final hn U;
    public hd U0;
    public final TextView V;
    public boolean V0;
    public final s76 W;
    public DecimalFormat W0;
    public final TextView a0;
    public final TextView b0;
    public final SpannableString c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public ValueAnimator g0;
    public long h0;
    public boolean i0;
    public lm4 j0;
    public final FrameLayout k0;
    public final FrameLayout l0;
    public hsa m0;
    public final int n;
    public float n0;
    public float o0;
    public final d51 p0;
    public boolean q0;
    public final TLRPC.User r;
    public final SpannableString r0;
    public final FrameLayout s;
    public final SpannableString s0;
    public String t0;
    public boolean u0;
    public boolean v0;
    public final gwc w;
    public int w0;
    public final r7 x;
    public DecimalFormat x0;
    public final r7 y;
    public final int[] y0;
    public boolean z0;

    public m42(s12 s12Var, Context context, int i, TLRPC.User user, kqb kqbVar) {
        super(s12Var, kqbVar, context);
        this.h0 = -1L;
        this.n0 = 1.0f;
        this.o0 = 1.0f;
        this.u0 = true;
        this.w0 = 6;
        this.y0 = new int[2];
        this.n = i;
        this.r = user;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, que.e(-1, -1, 55));
        r7 a = this.b.U2.u().a(31, 2131231250);
        this.x = a;
        a.setContentDescription(sc6.M0(2131754834, null));
        a.e(2, 2131232052, sc6.M0(2131742780, null));
        a.e(3, 2131231785, sc6.M0(2131742848, null));
        a.setVisibility(8);
        r7 r7Var = new r7(context, null, 0, pqb.v0(pqb.G6, this.a), false, kqbVar);
        this.y = r7Var;
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(sc6.M0(2131754834, null));
        int i2 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i2, this.a), 1, -1);
        jrb M = nrb.M(i2);
        r7Var.setBackground(f0);
        nrb.j(r7Var, f0, null, M, kqbVar);
        r7Var.setOnClickListener(new zd(this, kqbVar, i, (byte) 5));
        gwc gwcVar = new gwc(kqbVar, context, new gy1(this, user, (byte) 16), new gy1(this, kqbVar, (byte) 17));
        this.w = gwcVar;
        gwcVar.a(this.H, user);
        addView(gwcVar, que.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, que.e(-1, -1, 55));
        ?? linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final m42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m42 m42Var = this.b;
                switch (b) {
                    case 0:
                        m42Var.b0();
                        return;
                    case 1:
                        m42Var.Y();
                        return;
                    case 2:
                        m42Var.c0();
                        return;
                    case 3:
                        m42Var.b0();
                        return;
                    case 4:
                        m42Var.b0();
                        return;
                    case 5:
                        m42Var.b0();
                        return;
                    default:
                        m42Var.g0();
                        return;
                }
            }
        });
        frameLayout2.addView((View) linearLayout, que.e(-1, -2, 17));
        ywc ywcVar = new ywc(context, kqbVar);
        this.S = ywcVar;
        ywcVar.setOnClickListener(new View.OnClickListener(this) {
            public final m42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m42 m42Var = this.b;
                switch (b) {
                    case 0:
                        m42Var.b0();
                        return;
                    case 1:
                        m42Var.Y();
                        return;
                    case 2:
                        m42Var.c0();
                        return;
                    case 3:
                        m42Var.b0();
                        return;
                    case 4:
                        m42Var.b0();
                        return;
                    case 5:
                        m42Var.b0();
                        return;
                    default:
                        m42Var.g0();
                        return;
                }
            }
        });
        linearLayout.addView(ywcVar, que.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = ywcVar.getEditText();
        this.T = editText;
        editText.setFilters(new InputFilter[]{new c42(this, (byte) 0)});
        editText.setImeOptions(33554438);
        editText.setOnTouchListener(new a7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) {
            public final m42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m42 m42Var = this.b;
                switch (b) {
                    case 0:
                        m42Var.b0();
                        return;
                    case 1:
                        m42Var.Y();
                        return;
                    case 2:
                        m42Var.c0();
                        return;
                    case 3:
                        m42Var.b0();
                        return;
                    case 4:
                        m42Var.b0();
                        return;
                    case 5:
                        m42Var.b0();
                        return;
                    default:
                        m42Var.g0();
                        return;
                }
            }
        });
        editText.setOnEditorActionListener(new j(this, (byte) 6));
        editText.addTextChangedListener(new j42(this));
        SpannableString spannableString = new SpannableString("⇅");
        this.r0 = spannableString;
        fn2 fn2Var = new fn2(2131232842, 0);
        fn2Var.x = 0.72f;
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.s0 = spannableString2;
        fn2 fn2Var2 = new fn2(2131232846, 0);
        fn2Var2.d = false;
        spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
        hn hnVar = new hn(context, false, true, true, true, true);
        this.U = hnVar;
        hnVar.c.m(0.35f, 320L, 3.5f, t43.h);
        hnVar.setScaleProperty(0.35f);
        hnVar.setText(R(c.C(i), 0L));
        int i3 = pqb.d6;
        int i4 = pqb.z6;
        jrb p = nrb.p(i3, i4);
        nrb.m(hnVar, p.a, p.b, 4, 0.0f, kqbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o1("fonts/gram.ttf"));
        hnVar.setGravity(17);
        hnVar.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        hnVar.setAllowCancel(true);
        ShapeDrawable b0 = pqb.b0(gl.M(14.0f), pqb.p1(0.08f, pqb.v0(i4, this.a)));
        this.E = b0;
        hnVar.setSizeableBackground(b0);
        linearLayout.addView(hnVar, que.t(-2, 28, 49, 0, 8, 0, 0));
        g1f.a(hnVar);
        hnVar.setOnClickListener(new View.OnClickListener(this) {
            public final m42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m42 m42Var = this.b;
                switch (b) {
                    case 0:
                        m42Var.b0();
                        return;
                    case 1:
                        m42Var.Y();
                        return;
                    case 2:
                        m42Var.c0();
                        return;
                    case 3:
                        m42Var.b0();
                        return;
                    case 4:
                        m42Var.b0();
                        return;
                    case 5:
                        m42Var.b0();
                        return;
                    default:
                        m42Var.g0();
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        linearLayout.addView(frameLayout3, que.r(-2, -2, 49));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.P = linearLayout2;
        linearLayout2.setOrientation(1);
        frameLayout3.addView(linearLayout2, que.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, i4, kqbVar);
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        ck9.q(textView, 17, null, 2131742630);
        frameLayout3.addView(textView, que.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        g1f.a(textView);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final m42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m42 m42Var = this.b;
                switch (b) {
                    case 0:
                        m42Var.b0();
                        return;
                    case 1:
                        m42Var.Y();
                        return;
                    case 2:
                        m42Var.c0();
                        return;
                    case 3:
                        m42Var.b0();
                        return;
                    case 4:
                        m42Var.b0();
                        return;
                    case 5:
                        m42Var.b0();
                        return;
                    default:
                        m42Var.g0();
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
        this.V0 = false;
        TextView textView2 = new TextView(context);
        this.V = textView2;
        y47 y47Var = new y47(0, true, false, null);
        this.F = y47Var;
        y47Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = y47Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, gl.O(0.5f)));
        int i5 = pqb.bm;
        paint.setColor(pqb.v0(i5, this.a));
        y47Var.w = Integer.valueOf(pqb.v0(i5, this.a));
        textView2.setPadding(gl.M(15.0f), gl.M(7.0f), gl.M(19.0f), gl.M(8.0f));
        textView2.setBackground(y47Var);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, i4, kqbVar);
        textView2.setTypeface(gl.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout2.addView(textView2, que.t(-2, -2, 49, 32, 12, 32, 0));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final m42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m42 m42Var = this.b;
                switch (b) {
                    case 0:
                        m42Var.b0();
                        return;
                    case 1:
                        m42Var.Y();
                        return;
                    case 2:
                        m42Var.c0();
                        return;
                    case 3:
                        m42Var.b0();
                        return;
                    case 4:
                        m42Var.b0();
                        return;
                    case 5:
                        m42Var.b0();
                        return;
                    default:
                        m42Var.g0();
                        return;
                }
            }
        });
        g1f.b(textView2, 0.02f, 1.2f);
        s76 s76Var = new s76(context, kqbVar);
        this.W = s76Var;
        nrb.X(s76Var, pqb.q7, kqbVar);
        nrb.G(s76Var, pqb.Fi, kqbVar);
        s76Var.setTextSize(1, 14.0f);
        s76Var.setGravity(17);
        s76Var.setTypeface(gl.o());
        s76Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        e0(false);
        linearLayout2.addView(s76Var, que.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.k0 = frameLayout4;
        frameLayout4.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.l0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, que.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.a0 = textView3;
        nrb.X(textView3, i4, kqbVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, que.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        nrb.X(textView4, i4, kqbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, que.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(sc6.M0(2131748525, null));
        this.c0 = spannableString3;
        spannableString3.setSpan(new cc6(gl.M(80.0f), textView4), 0, spannableString3.length(), 33);
        d51 i6 = mqb.i(24, kqbVar, context, true);
        this.p0 = i6;
        i6.setText(sc6.M0(2131742643, null));
        i6.setEnabled(false);
        i6.setOnClickListener(new View.OnClickListener(this) {
            public final m42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m42 m42Var = this.b;
                switch (b) {
                    case 0:
                        m42Var.b0();
                        return;
                    case 1:
                        m42Var.Y();
                        return;
                    case 2:
                        m42Var.c0();
                        return;
                    case 3:
                        m42Var.b0();
                        return;
                    case 4:
                        m42Var.b0();
                        return;
                    case 5:
                        m42Var.b0();
                        return;
                    default:
                        m42Var.g0();
                        return;
                }
            }
        });
        frameLayout5.addView(i6, que.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, que.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        n0(false, false);
        ep7.f(i).b(this, ep7.d4);
        i0();
        this.J = true;
        c.C(i).k0(user, new e42(this, (byte) 0));
    }

    public static int Q(BigDecimal bigDecimal) {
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

    public static String S(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal Z(String str) {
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

    public static void d0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    private float getBottomYOnScreen() {
        return T(this.k0);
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
        if (TextUtils.equals(c.C(this.n).h.g(), "USD")) {
            return 2;
        }
        return 0;
    }

    private BigDecimal getCurrencyPerGram() {
        c C = c.C(this.n);
        C.h.f();
        double h = C.h.h();
        double d = ce7.s1(this.n).l4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    private long getGramNanoAmount() {
        BigDecimal Z = Z(this.T.getText().toString());
        if (this.v0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            if (currencyPerGram.signum() <= 0) {
                return 0L;
            }
            Z = Z.divide(currencyPerGram, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = Z.movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    private String getGramsText() {
        long gramNanoAmount = getGramNanoAmount();
        DecimalFormat decimalFormat = this.W0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.W0 = decimalFormat;
        }
        if (gramNanoAmount > 0) {
            return decimalFormat.format(BigDecimal.valueOf(gramNanoAmount, 9));
        }
        return "";
    }

    private TL_wallet.currencyRate getSelectedCurrencyRate() {
        b53 b53Var = c.C(this.n).h;
        TL_wallet.currencyRates f = b53Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, b53Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    private void setFeeVisibilityProgress(float f) {
        int i;
        this.f0 = f;
        TextView textView = this.b0;
        textView.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        requestLayout();
    }

    @Override
    public final void A(int i, boolean z) {
        float f;
        float bottomYOnScreen;
        float T;
        this.C0 = true;
        this.L0 = false;
        this.D0 = z;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.B0 = f;
        if (this.E0) {
            bottomYOnScreen = this.F0;
        } else {
            bottomYOnScreen = getBottomYOnScreen();
        }
        this.J0 = bottomYOnScreen;
        boolean z2 = this.E0;
        gwc gwcVar = this.w;
        if (z2) {
            T = this.G0;
        } else {
            T = T(gwcVar);
        }
        this.H0 = T;
        this.K0 = getBottomYOnScreen() - this.k0.getTranslationY();
        this.I0 = T(gwcVar) - gwcVar.getTranslationY();
        m0();
    }

    @Override
    public final void B() {
        O();
        f0();
    }

    @Override
    public final void C(int i, int i2) {
        boolean z;
        int M;
        int i3;
        int M2;
        s12 s12Var = this.b;
        if (s12Var.o3.Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.z0 = z;
        this.f = z;
        if (z) {
            M = 0;
        } else {
            M = gl.M(70.0f);
        }
        int round = Math.round(gl.M(32.0f) * this.f0) + gl.M(92.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.k0.getLayoutParams();
        layoutParams.height = round;
        layoutParams.bottomMargin = M;
        if (this.z0) {
            i3 = gl.M(56.0f);
            s12Var.r0 = false;
        } else {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            s12Var.r0 = true;
        }
        int d = b00.d(1.0f, i3, 0) + gl.m;
        FrameLayout frameLayout = this.s;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int e = uv6.e(4.0f, d - gl.m, 0);
        gwc gwcVar = this.w;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) gwcVar.getLayoutParams();
        if (this.z0) {
            M2 = gl.M(4.0f) + a.getCurrentActionBarHeight();
        } else {
            M2 = e - gl.M(4.0f);
        }
        int max = Math.max(0, M2);
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            gwcVar.setLayoutParams(layoutParams3);
        }
        j0();
    }

    @Override
    public final void H(k12 k12Var) {
        Activity X;
        O();
        if (this.M == null && !gl.P1()) {
            Point point = gl.q;
            if (Math.min(point.x, point.y) < gl.M(700.0f) && (X = gl.X(getContext())) != null) {
                try {
                    this.N = X.getRequestedOrientation();
                    X.setRequestedOrientation(1);
                    this.M = X;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
        this.M0 = false;
        this.O0 = false;
        EditTextBoldCursor editTextBoldCursor = this.T;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        this.N0 = false;
        this.C0 = false;
        this.L0 = false;
        float f = 0.0f;
        this.O.setTranslationY(0.0f);
        this.k0.setTranslationY(0.0f);
        gwc gwcVar = this.w;
        gwcVar.setTranslationY(0.0f);
        gwcVar.setAlpha(1.0f);
        this.E0 = false;
        s12 s12Var = this.b;
        s12Var.U2.setTitle(sc6.M0(2131742639, null));
        s12Var.U2.setDrawGlassTitle(false);
        this.x.setVisibility(0);
        editTextBoldCursor.clearFocus();
        X();
        ywc ywcVar = this.S;
        if (ywcVar.getDiamondView().f == null) {
            f = 1.0f;
        }
        this.o0 = f;
        this.n0 = f;
        l0();
        if (this.n0 < 1.0f) {
            ywcVar.getDiamondView().l(new f42(this, (byte) 3));
        }
    }

    @Override
    public final void I() {
        this.M0 = true;
        post(new f42(this, (byte) 4));
    }

    @Override
    public final boolean N() {
        return !this.O0;
    }

    public final void O() {
        this.S.getDiamondView().l(null);
        hsa hsaVar = this.m0;
        if (hsaVar != null) {
            hsaVar.d();
        }
        this.n0 = 1.0f;
        l0();
    }

    public final String P(long j, BigDecimal bigDecimal) {
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        int max = Math.max(0, Math.min(getCurrencyFractionDigits(), 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int Q = Q(bigDecimal);
        if (scale.scale() > Q) {
            scale = scale.setScale(Q, RoundingMode.DOWN);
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

    public final SpannableStringBuilder R(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.q(j, false));
        d0(spannableStringBuilder, length, spannableStringBuilder.length(), getCurrencyDecimalSeparator());
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.r0);
    }

    public final float T(View view) {
        float f = 0.0f;
        while (view.getParent() instanceof View) {
            View view2 = (View) view.getParent();
            f += view.getY() - view2.getScrollY();
            view = view2;
        }
        int[] iArr = this.y0;
        view.getLocationOnScreen(iArr);
        return ((f + iArr[1]) + this.A0) - this.b.s2;
    }

    public final float U(View view) {
        if (view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            return ((1.0f - view.getScaleY()) * view.getPivotY()) + (T(view) - this.l0.getTranslationY());
        }
        return Float.POSITIVE_INFINITY;
    }

    public final CharSequence V(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(spanned.subSequence(0, i3).toString());
        sb.append((Object) charSequence.subSequence(i, i2));
        sb.append((Object) spanned.subSequence(i4, spanned.length()));
        String sb2 = sb.toString();
        int i5 = 9;
        BigDecimal valueOf = BigDecimal.valueOf(Long.MAX_VALUE, 9);
        if (this.v0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            valueOf = valueOf.multiply(currencyPerGram);
            i5 = Q(currencyPerGram);
        }
        int max = Math.max(sb2.indexOf(46), sb2.indexOf(44));
        if (max >= 0 && (sb2.length() - max) - 1 > i5) {
            return spanned.subSequence(i3, i4);
        }
        if (Z(sb2).compareTo(valueOf) > 0) {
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

    public final void W(ValueAnimator valueAnimator) {
        setFeeVisibilityProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void X() {
        if (!this.L && !TextUtils.isEmpty(this.H)) {
            lm4 lm4Var = this.j0;
            byte[] bArr = null;
            if (lm4Var != null) {
                lm4Var.run();
                this.j0 = null;
            }
            this.h0 = -1L;
            i0();
            c C = c.C(this.n);
            if (this.i0) {
                String str = this.H;
                long max = Math.max(100000000L, getGramNanoAmount());
                String str2 = this.t0;
                if (this.u0) {
                    bArr = getPublicKey();
                }
                this.j0 = C.l(str, max, str2, bArr, new e42(this, (byte) 1));
            }
        }
    }

    public final void Y() {
        if (!this.L && !this.O0 && this.P0 == null && this.U0 == null) {
            b0();
            jt jtVar = new jt(this, SystemClock.uptimeMillis() + 1500, (byte) 7);
            this.P0 = jtVar;
            post(jtVar);
        }
    }

    public final void a0() {
        if (this.M0 && !this.C0 && !this.L0 && isAttachedToWindow() && Math.abs(getTranslationY()) < 0.5f && this.O.getHeight() > 0 && this.k0.getHeight() > 0) {
            this.F0 = getBottomYOnScreen();
            this.G0 = T(this.w);
            this.E0 = true;
        }
    }

    public final void b0() {
        if (!this.L && !this.O0) {
            s12 s12Var = this.b;
            if (!s12Var.J) {
                if (!this.M0) {
                    this.N0 = true;
                    return;
                }
                this.N0 = false;
                EditTextBoldCursor editTextBoldCursor = this.T;
                editTextBoldCursor.setFocusableInTouchMode(true);
                editTextBoldCursor.setShowSoftInputOnFocus(true);
                s12Var.d1(editTextBoldCursor, true);
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                editTextBoldCursor.postDelayed(new f42(this, (byte) 1), 220L);
            }
        }
    }

    public final void c0() {
        boolean z;
        String S;
        d51 d51Var = this.p0;
        if (d51Var.e0 && !d51Var.R) {
            c C = c.C(this.n);
            long gramNanoAmount = getGramNanoAmount();
            long z2 = C.z();
            if (WalletEngine2.isValidAddress(this.H) && gramNanoAmount > 0) {
                long f = ce7.s1(this.n).l4.x0.f();
                byte[] bArr = null;
                if (gramNanoAmount < f) {
                    if (this.v0) {
                        S = P(f, getCurrencyPerGram());
                    } else {
                        S = S(f);
                    }
                    this.T.setText(S);
                    this.T.setSelection(S.length());
                    EditTextBoldCursor editTextBoldCursor = this.T;
                    int i = -this.w0;
                    this.w0 = i;
                    gl.B3(i, editTextBoldCursor, null);
                } else if (gramNanoAmount > z2) {
                    yw0.APP_ERROR.a();
                    s76 s76Var = this.W;
                    int i2 = -this.w0;
                    this.w0 = i2;
                    gl.B3(i2, s76Var, null);
                } else {
                    ce7 s1 = ce7.s1(this.n);
                    long M1 = s1.M1(this.r.id);
                    if (s1.l4.w0.f && M1 > 0 && (gramNanoAmount / 1.0E9d) * s1.l4.k.i < (M1 / 1000.0d) * s1.l4.A3.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.T0 = z;
                    this.p0.setLoading(true);
                    this.O0 = true;
                    this.N0 = false;
                    jt jtVar = this.P0;
                    if (jtVar != null) {
                        removeCallbacks(jtVar);
                        this.P0 = null;
                    }
                    this.Q0 = null;
                    TLRPC.User user = this.r;
                    String str = this.H;
                    String str2 = this.t0;
                    if (this.u0) {
                        bArr = getPublicKey();
                    }
                    C.n0(user, str, gramNanoAmount, str2, bArr, null, null, new gfc(this) {
                        public final m42 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            m42 m42Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    d51 d51Var2 = m42Var.p0;
                                    s12 s12Var = m42Var.b;
                                    if (!m42Var.L && !s12Var.J) {
                                        if (c.K(str3)) {
                                            d51Var2.setLoading(false);
                                            m42Var.O0 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            s12Var.dismiss();
                                            return;
                                        } else {
                                            d51Var2.setLoading(false);
                                            m42Var.O0 = false;
                                            e31.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    m42Var.Q0 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    }, new gfc(this) {
                        public final m42 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            m42 m42Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    d51 d51Var2 = m42Var.p0;
                                    s12 s12Var = m42Var.b;
                                    if (!m42Var.L && !s12Var.J) {
                                        if (c.K(str3)) {
                                            d51Var2.setLoading(false);
                                            m42Var.O0 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            s12Var.dismiss();
                                            return;
                                        } else {
                                            d51Var2.setLoading(false);
                                            m42Var.O0 = false;
                                            e31.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    m42Var.Q0 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    });
                }
            }
        }
    }

    @Override
    public final void d() {
        try {
            r7 r7Var = this.y;
            kqb kqbVar = this.a;
            if (r7Var != null) {
                r7Var.setIconColor(pqb.v0(pqb.G6, kqbVar));
            }
            ShapeDrawable shapeDrawable = this.E;
            if (shapeDrawable != null) {
                pqb.A1(pqb.p1(0.08f, pqb.v0(pqb.z6, kqbVar)), shapeDrawable);
                hn hnVar = this.U;
                if (hnVar != null) {
                    hnVar.invalidate();
                }
            }
            y47 y47Var = this.F;
            if (y47Var != null) {
                int v0 = pqb.v0(pqb.bm, kqbVar);
                y47Var.c.setColor(v0);
                y47Var.w = Integer.valueOf(v0);
                TextView textView = this.V;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            fn2 fn2Var = this.G;
            if (fn2Var != null) {
                fn2Var.y = pqb.v0(pqb.Fi, kqbVar);
                s76 s76Var = this.W;
                if (s76Var != null) {
                    s76Var.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.d4) {
            boolean z = this.i0;
            h0();
            if (z != this.i0) {
                X();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.b.U2.getAlpha();
        k0();
        if (this.m0 != null || this.n0 < 1.0f) {
            l0();
        }
        super.dispatchDraw(canvas);
        a0();
    }

    public final void e0(boolean z) {
        float f;
        float f2 = 0.0f;
        s76 s76Var = this.W;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) sc6.M0(2131742726, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) sc6.M0(2131742780, null));
            spannableStringBuilder.append((CharSequence) " >");
            fn2 fn2Var = new fn2(2131232716, 0);
            fn2Var.y = pqb.v0(pqb.Fi, this.a);
            float O = gl.O(0.66f);
            fn2Var.r = 0.0f;
            fn2Var.s = O;
            this.G = fn2Var;
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new b31(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            s76Var.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = s76Var.animate();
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(t43.h).start();
    }

    public final void f0() {
        if (this.O0 && !this.L) {
            this.N0 = false;
            EditTextBoldCursor editTextBoldCursor = this.T;
            editTextBoldCursor.setShowSoftInputOnFocus(false);
            editTextBoldCursor.setFocusable(false);
            editTextBoldCursor.clearFocus();
            setFocusableInTouchMode(true);
            requestFocus();
        }
    }

    public final void g0() {
        String S;
        BigDecimal currencyPerGram = getCurrencyPerGram();
        if (!this.v0 && currencyPerGram.signum() <= 0) {
            return;
        }
        long gramNanoAmount = getGramNanoAmount();
        this.v0 = !this.v0;
        this.S.d(c.C(this.n), this.v0);
        if (gramNanoAmount <= 0) {
            S = "";
        } else if (this.v0) {
            S = P(gramNanoAmount, currencyPerGram);
        } else {
            S = S(gramNanoAmount);
        }
        EditTextBoldCursor editTextBoldCursor = this.T;
        editTextBoldCursor.setText(S);
        editTextBoldCursor.setSelection(S.length());
    }

    @Override
    public int getButtonsHideOffset() {
        return gl.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        int top = this.s.getTop();
        if (top <= 0) {
            top = getListTopPadding();
        }
        return gl.M(13.0f) + Math.max(0, top - (gl.M(12.0f) + gl.m));
    }

    @Override
    public int getCustomBackground() {
        return pqb.v0(pqb.d6, this.a);
    }

    @Override
    public int getFirstOffset() {
        return gl.M(5.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        if (layoutParams == null) {
            return 0;
        }
        return layoutParams.topMargin;
    }

    public byte[] getPublicKey() {
        if (this.I == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.I;
            if (i >= bArr.length) {
                return null;
            }
            if (bArr[i] != 0) {
                return bArr;
            }
            i++;
        }
    }

    public final void h0() {
        boolean z;
        boolean z2;
        boolean z3;
        CharSequence V;
        SpannableStringBuilder R;
        String S;
        j0();
        int i = this.n;
        c C = c.C(i);
        long z4 = C.z();
        long gramNanoAmount = getGramNanoAmount();
        long f = ce7.s1(i).l4.x0.f();
        int i2 = (gramNanoAmount > 0L ? 1 : (gramNanoAmount == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.T;
        if (i2 > 0 && gramNanoAmount < f) {
            if (this.v0) {
                S = P(f, getCurrencyPerGram());
            } else {
                S = S(f);
            }
            editTextBoldCursor.setText(S);
            editTextBoldCursor.setSelection(S.length());
            int i3 = -this.w0;
            this.w0 = i3;
            gl.B3(i3, editTextBoldCursor, null);
            return;
        }
        boolean z5 = false;
        if (WalletEngine2.isValidAddress(this.H) && gramNanoAmount <= z4) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(editTextBoldCursor.getText()) && gramNanoAmount > z4) {
            z2 = true;
        } else {
            z2 = false;
        }
        e0(z2);
        String gramsText = getGramsText();
        if (this.H == null && this.J) {
            z3 = true;
        } else {
            z3 = false;
        }
        d51 d51Var = this.p0;
        d51Var.setLoading(z3);
        if (TextUtils.isEmpty(gramsText)) {
            V = sc6.M0(2131742643, null);
        } else {
            V = sc6.V(null, null, 2131742644, c.p("Grams", gramsText, 2131749253));
        }
        d51Var.i(V, true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z6 = !isEmpty;
        if (!isEmpty && z && !this.K) {
            z5 = true;
        }
        d51Var.setEnabled(z5);
        n0(z6, this.M0);
        i0();
        this.S.d(c.C(i), this.v0);
        if (this.v0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.s0).append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            if (this.x0 == null) {
                DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                this.x0 = decimalFormat;
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            }
            spannableStringBuilder.append((CharSequence) this.x0.format(BigDecimal.valueOf(gramNanoAmount).movePointLeft(9)));
            d0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
            spannableStringBuilder.append((CharSequence) " ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) sc6.M0(2131749279, null));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
            R = spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.r0);
        } else {
            R = R(C, gramNanoAmount);
        }
        this.U.setText(R);
    }

    public final void i0() {
        boolean z;
        boolean z2;
        float f;
        int i = this.n;
        c C = c.C(i);
        this.a0.setText(sc6.V(null, null, 2131742828, c.p("Grams", c.t(C.z(), true), 2131749253)));
        long f2 = ce7.s1(i).l4.x0.f();
        if (!C.L() && C.z() >= f2) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        boolean z3 = this.e0 | (!TextUtils.isEmpty(this.T.getText()));
        this.e0 = z3;
        if (this.i0 && z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.d0 != z2) {
            this.d0 = z2;
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.g0 = null;
            }
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.M0 && isAttachedToWindow()) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
                this.g0 = ofFloat;
                ofFloat.setDuration(320L);
                this.g0.setInterpolator(t43.h);
                this.g0.addUpdateListener(new dz1(this, (byte) 3));
                this.g0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.h0;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.b0;
        if (i2 >= 0) {
            textView.setText(sc6.V(null, null, 2131742714, c.w(j, false)));
        } else {
            textView.setText(sc6.V(null, null, 2131742714, this.c0));
        }
    }

    @Override
    public final int j() {
        return 1;
    }

    public final void j0() {
        TextView textView;
        final boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        LinearLayout linearLayout = this.P;
        if (linearLayout != null && (textView = this.R) != null) {
            if (getGramNanoAmount() <= 0 && this.V.getVisibility() != 0 && !this.z0) {
                z = false;
            } else {
                z = true;
            }
            if (z != this.V0) {
                this.V0 = z;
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
                    public final m42 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        m42 m42Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = m42Var.P;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = m42Var.R;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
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
                    public final m42 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        m42 m42Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = m42Var.P;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = m42Var.R;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(t43Var).start();
            }
        }
    }

    @Override
    public final boolean k() {
        if (this.b.o3.Q() <= gl.M(20.0f)) {
            return false;
        }
        this.N0 = false;
        jt jtVar = this.P0;
        if (jtVar != null) {
            removeCallbacks(jtVar);
            this.P0 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.T;
        editTextBoldCursor.clearFocus();
        gl.u1(editTextBoldCursor);
        return true;
    }

    public final void k0() {
        float f;
        View view = this.O;
        if (view.getHeight() > 0) {
            FrameLayout frameLayout = this.k0;
            if (frameLayout.getHeight() > 0) {
                View view2 = this.s;
                float T = T(view2);
                gwc gwcVar = this.w;
                if (gwcVar.getVisibility() == 0) {
                    f = Math.max(T, (gwcVar.getScaleY() * (gwcVar.getContentBottom() - gwcVar.getPivotY())) + gwcVar.getPivotY() + T(gwcVar));
                } else {
                    f = T;
                }
                float max = Math.max(0.0f, Math.min(Math.min(Math.min((T + view2.getHeight()) - ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin, U(this.a0)), U(this.b0)), U(this.p0)) - f);
                float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(gl.M(12.0f), max / 4.0f) * 2.0f)) / view.getHeight());
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
                view.setScaleX(min);
                view.setScaleY(min);
                float f2 = (max / 2.0f) + f;
                view.setTranslationY(f2 - ((view.getHeight() / 2.0f) + (T(view) - view.getTranslationY())));
            }
        }
    }

    public final void l0() {
        boolean z;
        float max = Math.max(this.o0, Math.max(0.0f, Math.min(1.0f, this.n0)));
        this.o0 = max;
        float f = 1.0f - max;
        float f2 = this.n0;
        if (this.m0 == null && f2 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        ywc ywcVar = this.S;
        ywcVar.e(f2, max, z);
        ywcVar.setTranslationY((1.0f - this.n0) * (((this.O.getHeight() / 2.0f) - ywcVar.getTop()) - (ywcVar.getHeight() / 2.0f)));
        float f3 = this.o0;
        hn hnVar = this.U;
        hnVar.setAlpha(f3);
        hnVar.setTranslationY(gl.M(16.0f) * f);
        float f4 = this.o0;
        FrameLayout frameLayout = this.Q;
        frameLayout.setAlpha(f4);
        frameLayout.setTranslationY(gl.M(16.0f) * f);
        float f5 = this.o0;
        FrameLayout frameLayout2 = this.l0;
        frameLayout2.setAlpha(f5);
        frameLayout2.setTranslationY(gl.M(24.0f) * f);
    }

    public final void m0() {
        if (this.C0 && this.O.getHeight() > 0) {
            FrameLayout frameLayout = this.k0;
            if (frameLayout.getHeight() > 0) {
                boolean z = this.D0;
                float f = this.B0;
                if (!z) {
                    f = 1.0f - f;
                }
                float f2 = this.J0;
                float A = me4.A(this.K0, f2, f, f2);
                float f3 = this.H0;
                float A2 = me4.A(this.I0, f3, f, f3);
                frameLayout.setTranslationY(A - (getBottomYOnScreen() - frameLayout.getTranslationY()));
                gwc gwcVar = this.w;
                gwcVar.setTranslationY(A2 - (T(gwcVar) - gwcVar.getTranslationY()));
                k0();
            }
        }
    }

    @Override
    public final void n(float f, float f2) {
        this.A0 = f;
        this.B0 = f2;
        m0();
    }

    public final void n0(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2 && this.q0 == z) {
            return;
        }
        this.q0 = z;
        d51 d51Var = this.p0;
        d51Var.animate().cancel();
        TextView textView = this.a0;
        textView.animate().cancel();
        TextView textView2 = this.b0;
        textView2.animate().cancel();
        float f3 = 0.0f;
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.8f;
            f2 = 0.0f;
            f3 = gl.M(60.0f);
        }
        int i = 0;
        if (!z2) {
            if (!z) {
                i = 4;
            }
            d51Var.setVisibility(i);
            d51Var.setAlpha(f2);
            d51Var.setScaleX(f);
            d51Var.setScaleY(f);
            textView.setTranslationY(f3);
            textView2.setTranslationY(f3);
            return;
        }
        d51Var.setVisibility(0);
        ViewPropertyAnimator duration = d51Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
        t43 t43Var = t43.h;
        duration.setInterpolator(t43Var).withEndAction(new f42(this, (byte) 5)).start();
        textView.animate().translationY(f3).setDuration(320L).setInterpolator(t43Var).start();
        textView2.animate().translationY(f3).setDuration(320L).setInterpolator(t43Var).start();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.L0) {
            this.L0 = false;
            this.O.setTranslationY(0.0f);
            this.k0.setTranslationY(0.0f);
            this.w.setTranslationY(0.0f);
            a0();
        } else if (this.C0) {
            m0();
        }
        k0();
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        if (!z) {
            f0();
        }
        super.onWindowFocusChanged(z);
    }

    @Override
    public final void p() {
        if (this.L) {
            return;
        }
        this.L = true;
        O();
        iuc iucVar = this.R0;
        if (iucVar != null) {
            AnimatorSet animatorSet = iucVar.m;
            if (!iucVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    iucVar.a(false);
                }
            }
            this.R0 = null;
        }
        lxc lxcVar = this.S0;
        if (lxcVar != null) {
            AnimatorSet animatorSet2 = lxcVar.m;
            if (!lxcVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    lxcVar.b();
                }
            }
            this.S0 = null;
        }
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.g0 = null;
        }
        Activity activity = this.M;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.N);
            } catch (Exception e) {
                yc4.g(e, true);
            }
            this.M = null;
        }
        this.P.animate().cancel();
        this.R.animate().cancel();
        this.W.animate().cancel();
        this.p0.animate().cancel();
        this.a0.animate().cancel();
        this.b0.animate().cancel();
        jt jtVar = this.P0;
        if (jtVar != null) {
            removeCallbacks(jtVar);
            this.P0 = null;
        }
        hd hdVar = this.U0;
        if (hdVar != null) {
            hdVar.dismiss();
        }
        lm4 lm4Var = this.j0;
        if (lm4Var != null) {
            lm4Var.run();
            this.j0 = null;
        }
        ep7.f(this.n).n(this, ep7.d4);
        this.b.U2.u().removeView(this.x);
        gl.u1(this.T);
    }

    public void setSendTransitionProgress(float f) {
        this.w.setAlpha(1.0f - f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    @Override
    public final void v() {
        O();
        Activity activity = this.M;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.N);
            } catch (Exception e) {
                yc4.g(e, true);
            }
            this.M = null;
        }
        this.b.U2.setDrawGlassTitle(true);
        this.M0 = false;
        this.N0 = false;
        jt jtVar = this.P0;
        if (jtVar != null) {
            removeCallbacks(jtVar);
            this.P0 = null;
        }
        hd hdVar = this.U0;
        if (hdVar != null) {
            hdVar.dismiss();
        }
        this.x.setVisibility(8);
        EditTextBoldCursor editTextBoldCursor = this.T;
        gl.u1(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    @Override
    public final void x(int i) {
        if (i == 2) {
            otc.K0(this.n, this.a, getContext());
        } else if (i == 3) {
            Y();
        }
    }

    @Override
    public final void z() {
        if (!this.C0) {
            return;
        }
        this.C0 = false;
        float bottomYOnScreen = getBottomYOnScreen();
        FrameLayout frameLayout = this.k0;
        frameLayout.setTranslationY(this.K0 - (bottomYOnScreen - frameLayout.getTranslationY()));
        gwc gwcVar = this.w;
        gwcVar.setTranslationY(this.I0 - (T(gwcVar) - gwcVar.getTranslationY()));
        this.L0 = true;
        requestLayout();
    }
}
