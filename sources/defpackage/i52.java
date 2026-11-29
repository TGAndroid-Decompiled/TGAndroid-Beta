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
public final class i52 extends g22 implements kp7 {
    public float A0;
    public float B0;
    public boolean C0;
    public boolean D0;
    public final ShapeDrawable E;
    public boolean E0;
    public final s57 F;
    public float F0;
    public do2 G;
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
    public final e52 O;
    public boolean O0;
    public final LinearLayout P;
    public ju P0;
    public final FrameLayout Q;
    public TL_wallet.walletTransaction Q0;
    public final TextView R;
    public suc R0;
    public final ixc S;
    public vxc S0;
    public final EditTextBoldCursor T;
    public boolean T0;
    public final jo U;
    public ie U0;
    public final TextView V;
    public boolean V0;
    public final n86 W;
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
    public qi4 j0;
    public final FrameLayout k0;
    public final FrameLayout l0;
    public qsa m0;
    public final int n;
    public float n0;
    public float o0;
    public final c61 p0;
    public boolean q0;
    public final TLRPC.User r;
    public final SpannableString r0;
    public final FrameLayout s;
    public final SpannableString s0;
    public String t0;
    public boolean u0;
    public boolean v0;
    public final qwc w;
    public int w0;
    public final r7 x;
    public DecimalFormat x0;
    public final r7 y;
    public final int[] y0;
    public boolean z0;

    public i52(o22 o22Var, Context context, int i, TLRPC.User user, wqb wqbVar) {
        super(o22Var, wqbVar, context);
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
        addView(frameLayout, dve.e(-1, -1, 55));
        r7 a = this.b.U2.u().a(31, 2131231248);
        this.x = a;
        a.setContentDescription(nd6.M0(2131754834, null));
        a.e(2, 2131232050, nd6.M0(2131742756, null));
        a.e(3, 2131231783, nd6.M0(2131742824, null));
        a.setVisibility(8);
        r7 r7Var = new r7(context, null, 0, brb.v0(brb.G6, this.a), false, wqbVar);
        this.y = r7Var;
        r7Var.setIcon(2131231248);
        r7Var.setContentDescription(nd6.M0(2131754834, null));
        int i2 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i2, this.a), 1, -1);
        wrb M = asb.M(i2);
        r7Var.setBackground(f0);
        asb.j(r7Var, f0, null, M, wqbVar);
        r7Var.setOnClickListener(new af(this, wqbVar, i, (byte) 5));
        qwc qwcVar = new qwc(wqbVar, context, new zy1(this, user, (byte) 17), new zy1(this, wqbVar, (byte) 18));
        this.w = qwcVar;
        qwcVar.a(this.H, user);
        addView(qwcVar, dve.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, dve.e(-1, -1, 55));
        ?? linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final i52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i52 i52Var = this.b;
                switch (b) {
                    case 0:
                        i52Var.c0();
                        return;
                    case 1:
                        i52Var.Z();
                        return;
                    case 2:
                        i52Var.d0();
                        return;
                    case 3:
                        i52Var.c0();
                        return;
                    case 4:
                        i52Var.c0();
                        return;
                    case 5:
                        i52Var.c0();
                        return;
                    default:
                        i52Var.h0();
                        return;
                }
            }
        });
        frameLayout2.addView((View) linearLayout, dve.e(-1, -2, 17));
        ixc ixcVar = new ixc(context, wqbVar);
        this.S = ixcVar;
        ixcVar.setOnClickListener(new View.OnClickListener(this) {
            public final i52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i52 i52Var = this.b;
                switch (b) {
                    case 0:
                        i52Var.c0();
                        return;
                    case 1:
                        i52Var.Z();
                        return;
                    case 2:
                        i52Var.d0();
                        return;
                    case 3:
                        i52Var.c0();
                        return;
                    case 4:
                        i52Var.c0();
                        return;
                    case 5:
                        i52Var.c0();
                        return;
                    default:
                        i52Var.h0();
                        return;
                }
            }
        });
        linearLayout.addView(ixcVar, dve.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = ixcVar.getEditText();
        this.T = editText;
        editText.setFilters(new InputFilter[]{new y42(this, (byte) 0)});
        editText.setImeOptions(33554438);
        editText.setOnTouchListener(new a7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) {
            public final i52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i52 i52Var = this.b;
                switch (b) {
                    case 0:
                        i52Var.c0();
                        return;
                    case 1:
                        i52Var.Z();
                        return;
                    case 2:
                        i52Var.d0();
                        return;
                    case 3:
                        i52Var.c0();
                        return;
                    case 4:
                        i52Var.c0();
                        return;
                    case 5:
                        i52Var.c0();
                        return;
                    default:
                        i52Var.h0();
                        return;
                }
            }
        });
        editText.setOnEditorActionListener(new j(this, (byte) 7));
        editText.addTextChangedListener(new f52(this));
        SpannableString spannableString = new SpannableString("⇅");
        this.r0 = spannableString;
        do2 do2Var = new do2(2131232840, 0);
        do2Var.x = 0.72f;
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.s0 = spannableString2;
        do2 do2Var2 = new do2(2131232844, 0);
        do2Var2.d = false;
        spannableString2.setSpan(do2Var2, 0, spannableString2.length(), 33);
        jo joVar = new jo(context, false, true, true, true, true);
        this.U = joVar;
        joVar.c.m(0.35f, 320L, 3.5f, r53.h);
        joVar.setScaleProperty(0.35f);
        joVar.setText(R(c.C(i), 0L));
        int i3 = brb.d6;
        int i4 = brb.z6;
        wrb p = asb.p(i3, i4);
        asb.m(joVar, p.a, p.b, 4, 0.0f, wqbVar);
        joVar.setTextSize(hm.L(14.0f));
        joVar.setTypeface(hm.n1("fonts/gram.ttf"));
        joVar.setGravity(17);
        joVar.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        joVar.setAllowCancel(true);
        ShapeDrawable b0 = brb.b0(hm.L(14.0f), brb.p1(0.08f, brb.v0(i4, this.a)));
        this.E = b0;
        joVar.setSizeableBackground(b0);
        linearLayout.addView(joVar, dve.t(-2, 28, 49, 0, 8, 0, 0));
        s1f.a(joVar);
        joVar.setOnClickListener(new View.OnClickListener(this) {
            public final i52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i52 i52Var = this.b;
                switch (b) {
                    case 0:
                        i52Var.c0();
                        return;
                    case 1:
                        i52Var.Z();
                        return;
                    case 2:
                        i52Var.d0();
                        return;
                    case 3:
                        i52Var.c0();
                        return;
                    case 4:
                        i52Var.c0();
                        return;
                    case 5:
                        i52Var.c0();
                        return;
                    default:
                        i52Var.h0();
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        linearLayout.addView(frameLayout3, dve.r(-2, -2, 49));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.P = linearLayout2;
        linearLayout2.setOrientation(1);
        frameLayout3.addView(linearLayout2, dve.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setTextSize(1, 14.0f);
        asb.X(textView, i4, wqbVar);
        textView.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        mk9.q(textView, 17, null, 2131742606);
        frameLayout3.addView(textView, dve.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        s1f.a(textView);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final i52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i52 i52Var = this.b;
                switch (b) {
                    case 0:
                        i52Var.c0();
                        return;
                    case 1:
                        i52Var.Z();
                        return;
                    case 2:
                        i52Var.d0();
                        return;
                    case 3:
                        i52Var.c0();
                        return;
                    case 4:
                        i52Var.c0();
                        return;
                    case 5:
                        i52Var.c0();
                        return;
                    default:
                        i52Var.h0();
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
        s57 s57Var = new s57(0, true, false, null);
        this.F = s57Var;
        s57Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = s57Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, hm.N(0.5f)));
        int i5 = brb.bm;
        paint.setColor(brb.v0(i5, this.a));
        s57Var.w = Integer.valueOf(brb.v0(i5, this.a));
        textView2.setPadding(hm.L(15.0f), hm.L(7.0f), hm.L(19.0f), hm.L(8.0f));
        textView2.setBackground(s57Var);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, i4, wqbVar);
        textView2.setTypeface(hm.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout2.addView(textView2, dve.t(-2, -2, 49, 32, 12, 32, 0));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final i52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i52 i52Var = this.b;
                switch (b) {
                    case 0:
                        i52Var.c0();
                        return;
                    case 1:
                        i52Var.Z();
                        return;
                    case 2:
                        i52Var.d0();
                        return;
                    case 3:
                        i52Var.c0();
                        return;
                    case 4:
                        i52Var.c0();
                        return;
                    case 5:
                        i52Var.c0();
                        return;
                    default:
                        i52Var.h0();
                        return;
                }
            }
        });
        s1f.b(textView2, 0.02f, 1.2f);
        n86 n86Var = new n86(context, wqbVar);
        this.W = n86Var;
        asb.X(n86Var, brb.q7, wqbVar);
        asb.G(n86Var, brb.Fi, wqbVar);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setGravity(17);
        n86Var.setTypeface(hm.o());
        n86Var.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        f0(false);
        linearLayout2.addView(n86Var, dve.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.k0 = frameLayout4;
        frameLayout4.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.l0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, dve.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.a0 = textView3;
        asb.X(textView3, i4, wqbVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, dve.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        asb.X(textView4, i4, wqbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, dve.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(nd6.M0(2131748501, null));
        this.c0 = spannableString3;
        spannableString3.setSpan(new xc6(hm.L(80.0f), textView4), 0, spannableString3.length(), 33);
        c61 i6 = yqb.i(24, wqbVar, context, true);
        this.p0 = i6;
        i6.setText(nd6.M0(2131742619, null));
        i6.setEnabled(false);
        i6.setOnClickListener(new View.OnClickListener(this) {
            public final i52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i52 i52Var = this.b;
                switch (b) {
                    case 0:
                        i52Var.c0();
                        return;
                    case 1:
                        i52Var.Z();
                        return;
                    case 2:
                        i52Var.d0();
                        return;
                    case 3:
                        i52Var.c0();
                        return;
                    case 4:
                        i52Var.c0();
                        return;
                    case 5:
                        i52Var.c0();
                        return;
                    default:
                        i52Var.h0();
                        return;
                }
            }
        });
        frameLayout5.addView(i6, dve.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, dve.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        o0(false, false);
        op7.f(i).b(this, op7.d4);
        j0();
        this.J = true;
        c.C(i).k0(user, new a52(this, (byte) 0));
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

    public static BigDecimal a0(String str) {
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

    public static void e0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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
        double d = ye7.t1(this.n).m4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    private long getGramNanoAmount() {
        BigDecimal a0 = a0(this.T.getText().toString());
        if (this.v0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            if (currencyPerGram.signum() <= 0) {
                return 0L;
            }
            a0 = a0.divide(currencyPerGram, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = a0.movePointRight(9).toBigInteger();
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
        z53 z53Var = c.C(this.n).h;
        TL_wallet.currencyRates f = z53Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, z53Var.g())) {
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
    public final void A() {
        O();
        g0();
    }

    @Override
    public final void C(int i, int i2) {
        boolean z;
        int L;
        int i3;
        int L2;
        o22 o22Var = this.b;
        if (o22Var.o3.Q() > hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.z0 = z;
        this.f = z;
        if (z) {
            L = 0;
        } else {
            L = hm.L(70.0f);
        }
        int round = Math.round(hm.L(32.0f) * this.f0) + hm.L(92.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.k0.getLayoutParams();
        layoutParams.height = round;
        layoutParams.bottomMargin = L;
        if (this.z0) {
            i3 = hm.L(56.0f);
            o22Var.r0 = false;
        } else {
            if (!hm.O1()) {
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    o22Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            o22Var.r0 = true;
        }
        int d = b10.d(1.0f, i3, 0) + hm.m;
        FrameLayout frameLayout = this.s;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int e = ow6.e(4.0f, d - hm.m, 0);
        qwc qwcVar = this.w;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) qwcVar.getLayoutParams();
        if (this.z0) {
            L2 = hm.L(4.0f) + a.getCurrentActionBarHeight();
        } else {
            L2 = e - hm.L(4.0f);
        }
        int max = Math.max(0, L2);
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            qwcVar.setLayoutParams(layoutParams3);
        }
        k0();
    }

    @Override
    public final void H(g22 g22Var) {
        Activity W;
        O();
        if (this.M == null && !hm.O1()) {
            Point point = hm.q;
            if (Math.min(point.x, point.y) < hm.L(700.0f) && (W = hm.W(getContext())) != null) {
                try {
                    this.N = W.getRequestedOrientation();
                    W.setRequestedOrientation(1);
                    this.M = W;
                } catch (Exception e) {
                    fd4.g(e, true);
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
        qwc qwcVar = this.w;
        qwcVar.setTranslationY(0.0f);
        qwcVar.setAlpha(1.0f);
        this.E0 = false;
        o22 o22Var = this.b;
        o22Var.U2.setTitle(nd6.M0(2131742615, null));
        o22Var.U2.setDrawGlassTitle(false);
        this.x.setVisibility(0);
        editTextBoldCursor.clearFocus();
        Y();
        ixc ixcVar = this.S;
        if (ixcVar.getDiamondView().f == null) {
            f = 1.0f;
        }
        this.o0 = f;
        this.n0 = f;
        m0();
        if (this.n0 < 1.0f) {
            ixcVar.getDiamondView().l(new b52(this, (byte) 3));
        }
    }

    @Override
    public final void I() {
        this.M0 = true;
        post(new b52(this, (byte) 4));
    }

    @Override
    public final boolean N() {
        return !this.O0;
    }

    public final void O() {
        this.S.getDiamondView().l(null);
        qsa qsaVar = this.m0;
        if (qsaVar != null) {
            qsaVar.d();
        }
        this.n0 = 1.0f;
        m0();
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
        e0(spannableStringBuilder, length, spannableStringBuilder.length(), getCurrencyDecimalSeparator());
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
        if (a0(sb2).compareTo(valueOf) > 0) {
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

    public final void Y() {
        if (!this.L && !TextUtils.isEmpty(this.H)) {
            qi4 qi4Var = this.j0;
            byte[] bArr = null;
            if (qi4Var != null) {
                qi4Var.run();
                this.j0 = null;
            }
            this.h0 = -1L;
            j0();
            c C = c.C(this.n);
            if (this.i0) {
                String str = this.H;
                long max = Math.max(100000000L, getGramNanoAmount());
                String str2 = this.t0;
                if (this.u0) {
                    bArr = getPublicKey();
                }
                this.j0 = C.l(str, max, str2, bArr, new a52(this, (byte) 1));
            }
        }
    }

    public final void Z() {
        if (!this.L && !this.O0 && this.P0 == null && this.U0 == null) {
            c0();
            ju juVar = new ju(this, SystemClock.uptimeMillis() + 1500, (byte) 7);
            this.P0 = juVar;
            post(juVar);
        }
    }

    public final void b0() {
        if (this.M0 && !this.C0 && !this.L0 && isAttachedToWindow() && Math.abs(getTranslationY()) < 0.5f && this.O.getHeight() > 0 && this.k0.getHeight() > 0) {
            this.F0 = getBottomYOnScreen();
            this.G0 = T(this.w);
            this.E0 = true;
        }
    }

    public final void c0() {
        if (!this.L && !this.O0) {
            o22 o22Var = this.b;
            if (!o22Var.J) {
                if (!this.M0) {
                    this.N0 = true;
                    return;
                }
                this.N0 = false;
                EditTextBoldCursor editTextBoldCursor = this.T;
                editTextBoldCursor.setFocusableInTouchMode(true);
                editTextBoldCursor.setShowSoftInputOnFocus(true);
                o22Var.d1(editTextBoldCursor, true);
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                editTextBoldCursor.postDelayed(new b52(this, (byte) 1), 220L);
            }
        }
    }

    @Override
    public final void d() {
        try {
            r7 r7Var = this.y;
            wqb wqbVar = this.a;
            if (r7Var != null) {
                r7Var.setIconColor(brb.v0(brb.G6, wqbVar));
            }
            ShapeDrawable shapeDrawable = this.E;
            if (shapeDrawable != null) {
                brb.A1(brb.p1(0.08f, brb.v0(brb.z6, wqbVar)), shapeDrawable);
                jo joVar = this.U;
                if (joVar != null) {
                    joVar.invalidate();
                }
            }
            s57 s57Var = this.F;
            if (s57Var != null) {
                int v0 = brb.v0(brb.bm, wqbVar);
                s57Var.c.setColor(v0);
                s57Var.w = Integer.valueOf(v0);
                TextView textView = this.V;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            do2 do2Var = this.G;
            if (do2Var != null) {
                do2Var.y = brb.v0(brb.Fi, wqbVar);
                n86 n86Var = this.W;
                if (n86Var != null) {
                    n86Var.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void d0() {
        boolean z;
        String S;
        c61 c61Var = this.p0;
        if (c61Var.e0 && !c61Var.R) {
            c C = c.C(this.n);
            long gramNanoAmount = getGramNanoAmount();
            long z2 = C.z();
            if (WalletEngine2.isValidAddress(this.H) && gramNanoAmount > 0) {
                long f = ye7.t1(this.n).m4.x0.f();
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
                    hm.A3(i, editTextBoldCursor, null);
                } else if (gramNanoAmount > z2) {
                    xx0.APP_ERROR.a();
                    n86 n86Var = this.W;
                    int i2 = -this.w0;
                    this.w0 = i2;
                    hm.A3(i2, n86Var, null);
                } else {
                    ye7 t1 = ye7.t1(this.n);
                    long N1 = t1.N1(this.r.id);
                    if (t1.m4.w0.f && N1 > 0 && (gramNanoAmount / 1.0E9d) * t1.m4.k.i < (N1 / 1000.0d) * t1.m4.A3.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.T0 = z;
                    this.p0.setLoading(true);
                    this.O0 = true;
                    this.N0 = false;
                    ju juVar = this.P0;
                    if (juVar != null) {
                        removeCallbacks(juVar);
                        this.P0 = null;
                    }
                    this.Q0 = null;
                    TLRPC.User user = this.r;
                    String str = this.H;
                    String str2 = this.t0;
                    if (this.u0) {
                        bArr = getPublicKey();
                    }
                    C.n0(user, str, gramNanoAmount, str2, bArr, null, null, new rfc(this) {
                        public final i52 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            i52 i52Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    c61 c61Var2 = i52Var.p0;
                                    o22 o22Var = i52Var.b;
                                    if (!i52Var.L && !o22Var.J) {
                                        if (c.K(str3)) {
                                            c61Var2.setLoading(false);
                                            i52Var.O0 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            o22Var.dismiss();
                                            return;
                                        } else {
                                            c61Var2.setLoading(false);
                                            i52Var.O0 = false;
                                            d41.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    i52Var.Q0 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    }, new rfc(this) {
                        public final i52 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            i52 i52Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    c61 c61Var2 = i52Var.p0;
                                    o22 o22Var = i52Var.b;
                                    if (!i52Var.L && !o22Var.J) {
                                        if (c.K(str3)) {
                                            c61Var2.setLoading(false);
                                            i52Var.O0 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            o22Var.dismiss();
                                            return;
                                        } else {
                                            c61Var2.setLoading(false);
                                            i52Var.O0 = false;
                                            d41.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    i52Var.Q0 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    });
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.d4) {
            boolean z = this.i0;
            i0();
            if (z != this.i0) {
                Y();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.b.U2.getAlpha();
        l0();
        if (this.m0 != null || this.n0 < 1.0f) {
            m0();
        }
        super.dispatchDraw(canvas);
        b0();
    }

    public final void f0(boolean z) {
        float f;
        float f2 = 0.0f;
        n86 n86Var = this.W;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) nd6.M0(2131742702, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) nd6.M0(2131742756, null));
            spannableStringBuilder.append((CharSequence) " >");
            do2 do2Var = new do2(2131232714, 0);
            do2Var.y = brb.v0(brb.Fi, this.a);
            float N = hm.N(0.66f);
            do2Var.r = 0.0f;
            do2Var.s = N;
            this.G = do2Var;
            spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new a41(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            n86Var.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = n86Var.animate();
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(r53.h).start();
    }

    public final void g0() {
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

    @Override
    public int getButtonsHideOffset() {
        return hm.L(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        int top = this.s.getTop();
        if (top <= 0) {
            top = getListTopPadding();
        }
        return hm.L(13.0f) + Math.max(0, top - (hm.L(12.0f) + hm.m));
    }

    @Override
    public int getCustomBackground() {
        return brb.v0(brb.d6, this.a);
    }

    @Override
    public int getFirstOffset() {
        return hm.L(5.0f) + getListTopPadding();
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

    public final void i0() {
        boolean z;
        boolean z2;
        boolean z3;
        CharSequence V;
        SpannableStringBuilder R;
        String S;
        k0();
        int i = this.n;
        c C = c.C(i);
        long z4 = C.z();
        long gramNanoAmount = getGramNanoAmount();
        long f = ye7.t1(i).m4.x0.f();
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
            hm.A3(i3, editTextBoldCursor, null);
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
        f0(z2);
        String gramsText = getGramsText();
        if (this.H == null && this.J) {
            z3 = true;
        } else {
            z3 = false;
        }
        c61 c61Var = this.p0;
        c61Var.setLoading(z3);
        if (TextUtils.isEmpty(gramsText)) {
            V = nd6.M0(2131742619, null);
        } else {
            V = nd6.V(null, null, 2131742620, c.p("Grams", gramsText, 2131749229));
        }
        c61Var.i(V, true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z6 = !isEmpty;
        if (!isEmpty && z && !this.K) {
            z5 = true;
        }
        c61Var.setEnabled(z5);
        o0(z6, this.M0);
        j0();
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
            e0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
            spannableStringBuilder.append((CharSequence) " ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) nd6.M0(2131749255, null));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
            R = spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.r0);
        } else {
            R = R(C, gramNanoAmount);
        }
        this.U.setText(R);
    }

    @Override
    public final int j() {
        return 1;
    }

    public final void j0() {
        boolean z;
        boolean z2;
        float f;
        int i = this.n;
        c C = c.C(i);
        this.a0.setText(nd6.V(null, null, 2131742804, c.p("Grams", c.t(C.z(), true), 2131749229)));
        long f2 = ye7.t1(i).m4.x0.f();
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
                this.g0.setInterpolator(r53.h);
                this.g0.addUpdateListener(new ft1(this, (byte) 4));
                this.g0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.h0;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.b0;
        if (i2 >= 0) {
            textView.setText(nd6.V(null, null, 2131742690, c.w(j, false)));
        } else {
            textView.setText(nd6.V(null, null, 2131742690, this.c0));
        }
    }

    @Override
    public final boolean k() {
        if (this.b.o3.Q() <= hm.L(20.0f)) {
            return false;
        }
        this.N0 = false;
        ju juVar = this.P0;
        if (juVar != null) {
            removeCallbacks(juVar);
            this.P0 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.T;
        editTextBoldCursor.clearFocus();
        hm.t1(editTextBoldCursor);
        return true;
    }

    public final void k0() {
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
                    public final i52 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        i52 i52Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = i52Var.P;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = i52Var.R;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                r53 r53Var = r53.h;
                duration.setInterpolator(r53Var).start();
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
                    public final i52 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        i52 i52Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = i52Var.P;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = i52Var.R;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(r53Var).start();
            }
        }
    }

    public final void l0() {
        float f;
        View view = this.O;
        if (view.getHeight() > 0) {
            FrameLayout frameLayout = this.k0;
            if (frameLayout.getHeight() > 0) {
                View view2 = this.s;
                float T = T(view2);
                qwc qwcVar = this.w;
                if (qwcVar.getVisibility() == 0) {
                    f = Math.max(T, (qwcVar.getScaleY() * (qwcVar.getContentBottom() - qwcVar.getPivotY())) + qwcVar.getPivotY() + T(qwcVar));
                } else {
                    f = T;
                }
                float max = Math.max(0.0f, Math.min(Math.min(Math.min((T + view2.getHeight()) - ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin, U(this.a0)), U(this.b0)), U(this.p0)) - f);
                float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(hm.L(12.0f), max / 4.0f) * 2.0f)) / view.getHeight());
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
                view.setScaleX(min);
                view.setScaleY(min);
                float f2 = (max / 2.0f) + f;
                view.setTranslationY(f2 - ((view.getHeight() / 2.0f) + (T(view) - view.getTranslationY())));
            }
        }
    }

    public final void m0() {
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
        ixc ixcVar = this.S;
        ixcVar.e(f2, max, z);
        ixcVar.setTranslationY((1.0f - this.n0) * (((this.O.getHeight() / 2.0f) - ixcVar.getTop()) - (ixcVar.getHeight() / 2.0f)));
        float f3 = this.o0;
        jo joVar = this.U;
        joVar.setAlpha(f3);
        joVar.setTranslationY(hm.L(16.0f) * f);
        float f4 = this.o0;
        FrameLayout frameLayout = this.Q;
        frameLayout.setAlpha(f4);
        frameLayout.setTranslationY(hm.L(16.0f) * f);
        float f5 = this.o0;
        FrameLayout frameLayout2 = this.l0;
        frameLayout2.setAlpha(f5);
        frameLayout2.setTranslationY(hm.L(24.0f) * f);
    }

    @Override
    public final void n(float f, float f2) {
        this.A0 = f;
        this.B0 = f2;
        n0();
    }

    public final void n0() {
        if (this.C0 && this.O.getHeight() > 0) {
            FrameLayout frameLayout = this.k0;
            if (frameLayout.getHeight() > 0) {
                boolean z = this.D0;
                float f = this.B0;
                if (!z) {
                    f = 1.0f - f;
                }
                float f2 = this.J0;
                float A = te4.A(this.K0, f2, f, f2);
                float f3 = this.H0;
                float A2 = te4.A(this.I0, f3, f, f3);
                frameLayout.setTranslationY(A - (getBottomYOnScreen() - frameLayout.getTranslationY()));
                qwc qwcVar = this.w;
                qwcVar.setTranslationY(A2 - (T(qwcVar) - qwcVar.getTranslationY()));
                l0();
            }
        }
    }

    public final void o0(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2 && this.q0 == z) {
            return;
        }
        this.q0 = z;
        c61 c61Var = this.p0;
        c61Var.animate().cancel();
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
            f3 = hm.L(60.0f);
        }
        int i = 0;
        if (!z2) {
            if (!z) {
                i = 4;
            }
            c61Var.setVisibility(i);
            c61Var.setAlpha(f2);
            c61Var.setScaleX(f);
            c61Var.setScaleY(f);
            textView.setTranslationY(f3);
            textView2.setTranslationY(f3);
            return;
        }
        c61Var.setVisibility(0);
        ViewPropertyAnimator duration = c61Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
        r53 r53Var = r53.h;
        duration.setInterpolator(r53Var).withEndAction(new b52(this, (byte) 5)).start();
        textView.animate().translationY(f3).setDuration(320L).setInterpolator(r53Var).start();
        textView2.animate().translationY(f3).setDuration(320L).setInterpolator(r53Var).start();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.L0) {
            this.L0 = false;
            this.O.setTranslationY(0.0f);
            this.k0.setTranslationY(0.0f);
            this.w.setTranslationY(0.0f);
            b0();
        } else if (this.C0) {
            n0();
        }
        l0();
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        if (!z) {
            g0();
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
        suc sucVar = this.R0;
        if (sucVar != null) {
            AnimatorSet animatorSet = sucVar.m;
            if (!sucVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    sucVar.a(false);
                }
            }
            this.R0 = null;
        }
        vxc vxcVar = this.S0;
        if (vxcVar != null) {
            AnimatorSet animatorSet2 = vxcVar.m;
            if (!vxcVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    vxcVar.b();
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
                fd4.g(e, true);
            }
            this.M = null;
        }
        this.P.animate().cancel();
        this.R.animate().cancel();
        this.W.animate().cancel();
        this.p0.animate().cancel();
        this.a0.animate().cancel();
        this.b0.animate().cancel();
        ju juVar = this.P0;
        if (juVar != null) {
            removeCallbacks(juVar);
            this.P0 = null;
        }
        ie ieVar = this.U0;
        if (ieVar != null) {
            ieVar.dismiss();
        }
        qi4 qi4Var = this.j0;
        if (qi4Var != null) {
            qi4Var.run();
            this.j0 = null;
        }
        op7.f(this.n).n(this, op7.d4);
        this.b.U2.u().removeView(this.x);
        hm.t1(this.T);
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
    public final void u() {
        O();
        Activity activity = this.M;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.N);
            } catch (Exception e) {
                fd4.g(e, true);
            }
            this.M = null;
        }
        this.b.U2.setDrawGlassTitle(true);
        this.M0 = false;
        this.N0 = false;
        ju juVar = this.P0;
        if (juVar != null) {
            removeCallbacks(juVar);
            this.P0 = null;
        }
        ie ieVar = this.U0;
        if (ieVar != null) {
            ieVar.dismiss();
        }
        this.x.setVisibility(8);
        EditTextBoldCursor editTextBoldCursor = this.T;
        hm.t1(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    @Override
    public final void w(int i) {
        if (i == 2) {
            ytc.L0(this.n, this.a, getContext());
        } else if (i == 3) {
            Z();
        }
    }

    @Override
    public final void y() {
        if (!this.C0) {
            return;
        }
        this.C0 = false;
        float bottomYOnScreen = getBottomYOnScreen();
        FrameLayout frameLayout = this.k0;
        frameLayout.setTranslationY(this.K0 - (bottomYOnScreen - frameLayout.getTranslationY()));
        qwc qwcVar = this.w;
        qwcVar.setTranslationY(this.I0 - (T(qwcVar) - qwcVar.getTranslationY()));
        this.L0 = true;
        requestLayout();
    }

    @Override
    public final void z(int i, boolean z) {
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
        qwc qwcVar = this.w;
        if (z2) {
            T = this.G0;
        } else {
            T = T(qwcVar);
        }
        this.H0 = T;
        this.K0 = getBottomYOnScreen() - this.k0.getTranslationY();
        this.I0 = T(qwcVar) - qwcVar.getTranslationY();
        n0();
    }
}
