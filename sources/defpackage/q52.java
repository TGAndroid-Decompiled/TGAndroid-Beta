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
public final class q52 extends l22 implements as7 {
    public final b61 A0;
    public boolean B0;
    public final SpannableString C0;
    public final SpannableString D0;
    public String E0;
    public boolean F0;
    public boolean G0;
    public int H0;
    public DecimalFormat I0;
    public final int J;
    public final int[] J0;
    public final TLRPC.User K;
    public boolean K0;
    public final FrameLayout L;
    public float L0;
    public final szc M;
    public boolean M0;
    public final r7 N;
    public boolean N0;
    public final r7 O;
    public boolean O0;
    public final ShapeDrawable P;
    public float P0;
    public final t77 Q;
    public float Q0;
    public no2 R;
    public float R0;
    public String S;
    public float S0;
    public byte[] T;
    public float T0;
    public boolean U;
    public float U0;
    public boolean V;
    public boolean V0;
    public boolean W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public wt Z0;
    public Activity a0;
    public TL_wallet.walletTransaction a1;
    public int b0;
    public txc b1;
    public final m52 c0;
    public w0d c1;
    public final LinearLayout d0;
    public boolean d1;
    public final FrameLayout e0;
    public qd e1;
    public final TextView f0;
    public boolean f1;
    public final j0d g0;
    public DecimalFormat g1;
    public final EditTextBoldCursor h0;
    public boolean h1;
    public final vn i0;
    public boolean i1;
    public final TextView j0;
    public float j1;
    public final oa6 k0;
    public float k1;
    public final TextView l0;
    public float l1;
    public final TextView m0;
    public int m1;
    public final SpannableString n0;
    public float n1;
    public boolean o0;
    public boolean p0;
    public float q0;
    public ValueAnimator r0;
    public long s0;
    public boolean t0;
    public vl4 u0;
    public final FrameLayout v0;
    public final FrameLayout w0;
    public nva x0;
    public float y0;
    public float z0;

    public q52(x22 x22Var, Context context, int i, TLRPC.User user, stb stbVar) {
        super(x22Var, stbVar, context);
        this.s0 = -1L;
        this.y0 = 1.0f;
        this.z0 = 1.0f;
        this.F0 = true;
        this.H0 = 6;
        this.J0 = new int[2];
        this.m1 = -1;
        this.J = i;
        this.K = user;
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, sye.e(-1, -1, 55));
        r7 a = this.d.g2.w().a(31, 2131231250);
        this.N = a;
        a.setContentDescription(qf6.M0(2131754834, null));
        a.e(2, 2131232052, qf6.M0(2131742771, null));
        a.e(3, 2131231785, qf6.M0(2131742839, null));
        a.setVisibility(8);
        r7 r7Var = new r7(context, null, 0, wtb.v0(wtb.G6, this.c), false, stbVar);
        this.O = r7Var;
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(qf6.M0(2131754834, null));
        int i2 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i2, this.c), 1, -1);
        qub M = uub.M(i2);
        r7Var.setBackground(f0);
        uub.j(r7Var, f0, null, M, stbVar);
        r7Var.setOnClickListener(new ie(this, stbVar, i, (byte) 5));
        szc szcVar = new szc(stbVar, context, new gz1(this, user, (byte) 16), new gz1(this, stbVar, (byte) 17));
        this.M = szcVar;
        szcVar.a(this.S, user);
        addView(szcVar, sye.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, sye.e(-1, -1, 55));
        ?? linearLayout = new LinearLayout(context);
        this.c0 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final q52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q52 q52Var = this.b;
                switch (b) {
                    case 0:
                        q52Var.q0();
                        return;
                    case 1:
                        q52Var.n0();
                        return;
                    case 2:
                        q52Var.r0();
                        return;
                    case 3:
                        q52Var.q0();
                        return;
                    case 4:
                        q52Var.q0();
                        return;
                    case 5:
                        q52Var.q0();
                        return;
                    default:
                        q52Var.v0();
                        return;
                }
            }
        });
        frameLayout2.addView((View) linearLayout, sye.e(-1, -2, 17));
        j0d j0dVar = new j0d(0, stbVar, context);
        this.g0 = j0dVar;
        j0dVar.setOnClickListener(new View.OnClickListener(this) {
            public final q52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q52 q52Var = this.b;
                switch (b) {
                    case 0:
                        q52Var.q0();
                        return;
                    case 1:
                        q52Var.n0();
                        return;
                    case 2:
                        q52Var.r0();
                        return;
                    case 3:
                        q52Var.q0();
                        return;
                    case 4:
                        q52Var.q0();
                        return;
                    case 5:
                        q52Var.q0();
                        return;
                    default:
                        q52Var.v0();
                        return;
                }
            }
        });
        linearLayout.addView(j0dVar, sye.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = j0dVar.getEditText();
        this.h0 = editText;
        editText.setFilters(new InputFilter[]{new h52(this, (byte) 0)});
        editText.setImeOptions(33554438);
        editText.setOnTouchListener(new a7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) {
            public final q52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q52 q52Var = this.b;
                switch (b) {
                    case 0:
                        q52Var.q0();
                        return;
                    case 1:
                        q52Var.n0();
                        return;
                    case 2:
                        q52Var.r0();
                        return;
                    case 3:
                        q52Var.q0();
                        return;
                    case 4:
                        q52Var.q0();
                        return;
                    case 5:
                        q52Var.q0();
                        return;
                    default:
                        q52Var.v0();
                        return;
                }
            }
        });
        editText.setOnEditorActionListener(new j(this, (byte) 6));
        editText.addTextChangedListener(new n52(this));
        SpannableString spannableString = new SpannableString("⇅");
        this.C0 = spannableString;
        no2 no2Var = new no2(2131232843, 0);
        no2Var.x = 0.72f;
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.D0 = spannableString2;
        no2 no2Var2 = new no2(2131232847, 0);
        no2Var2.d = false;
        spannableString2.setSpan(no2Var2, 0, spannableString2.length(), 33);
        vn vnVar = new vn(context, false, true, true, true, true);
        this.i0 = vnVar;
        vnVar.c.m(0.35f, 320L, 3.5f, k63.h);
        vnVar.setScaleProperty(0.35f);
        vnVar.setText(g0(c.D(i), 0L));
        int i3 = wtb.d6;
        int i4 = wtb.z6;
        qub p = uub.p(i3, i4);
        uub.m(vnVar, p.a, p.b, 4, 0.0f, stbVar);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.p1("fonts/gram.ttf"));
        vnVar.setGravity(17);
        vnVar.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        vnVar.setAllowCancel(true);
        ShapeDrawable b0 = wtb.b0(pl.M(14.0f), wtb.p1(0.08f, wtb.v0(i4, this.c)));
        this.P = b0;
        vnVar.setSizeableBackground(b0);
        linearLayout.addView(vnVar, sye.t(-2, 28, 49, 0, 8, 0, 0));
        d5f.a(vnVar);
        vnVar.setOnClickListener(new View.OnClickListener(this) {
            public final q52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q52 q52Var = this.b;
                switch (b) {
                    case 0:
                        q52Var.q0();
                        return;
                    case 1:
                        q52Var.n0();
                        return;
                    case 2:
                        q52Var.r0();
                        return;
                    case 3:
                        q52Var.q0();
                        return;
                    case 4:
                        q52Var.q0();
                        return;
                    case 5:
                        q52Var.q0();
                        return;
                    default:
                        q52Var.v0();
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        linearLayout.addView(frameLayout3, sye.r(-2, -2, 49));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d0 = linearLayout2;
        linearLayout2.setOrientation(1);
        frameLayout3.addView(linearLayout2, sye.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.f0 = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, i4, stbVar);
        textView.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        ep9.p(textView, 17, null, 2131742562);
        frameLayout3.addView(textView, sye.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        d5f.a(textView);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final q52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q52 q52Var = this.b;
                switch (b) {
                    case 0:
                        q52Var.q0();
                        return;
                    case 1:
                        q52Var.n0();
                        return;
                    case 2:
                        q52Var.r0();
                        return;
                    case 3:
                        q52Var.q0();
                        return;
                    case 4:
                        q52Var.q0();
                        return;
                    case 5:
                        q52Var.q0();
                        return;
                    default:
                        q52Var.v0();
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
        this.f1 = false;
        TextView textView2 = new TextView(context);
        this.j0 = textView2;
        t77 t77Var = new t77(0, true, false, null);
        this.Q = t77Var;
        t77Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = t77Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, pl.O(0.5f)));
        int i5 = wtb.bm;
        paint.setColor(wtb.v0(i5, this.c));
        t77Var.w = Integer.valueOf(wtb.v0(i5, this.c));
        textView2.setPadding(pl.M(15.0f), pl.M(7.0f), pl.M(19.0f), pl.M(8.0f));
        textView2.setBackground(t77Var);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, i4, stbVar);
        textView2.setTypeface(pl.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout2.addView(textView2, sye.t(-2, -2, 49, 32, 12, 32, 0));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final q52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q52 q52Var = this.b;
                switch (b) {
                    case 0:
                        q52Var.q0();
                        return;
                    case 1:
                        q52Var.n0();
                        return;
                    case 2:
                        q52Var.r0();
                        return;
                    case 3:
                        q52Var.q0();
                        return;
                    case 4:
                        q52Var.q0();
                        return;
                    case 5:
                        q52Var.q0();
                        return;
                    default:
                        q52Var.v0();
                        return;
                }
            }
        });
        d5f.b(textView2, 0.02f, 1.2f);
        oa6 oa6Var = new oa6(context, stbVar);
        this.k0 = oa6Var;
        uub.X(oa6Var, wtb.q7, stbVar);
        uub.G(oa6Var, wtb.Fi, stbVar);
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setGravity(17);
        oa6Var.setTypeface(pl.o());
        oa6Var.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        t0(false);
        linearLayout2.addView(oa6Var, sye.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.v0 = frameLayout4;
        frameLayout4.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.w0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, sye.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.l0 = textView3;
        uub.X(textView3, i4, stbVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, sye.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.m0 = textView4;
        uub.X(textView4, i4, stbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, sye.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(qf6.M0(2131748522, null));
        this.n0 = spannableString3;
        spannableString3.setSpan(new ze6(pl.M(80.0f), textView4), 0, spannableString3.length(), 33);
        b61 i6 = zzb.i(24, stbVar, context, true);
        this.A0 = i6;
        i6.setText(qf6.M0(2131742634, null));
        i6.setEnabled(false);
        i6.setOnClickListener(new View.OnClickListener(this) {
            public final q52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q52 q52Var = this.b;
                switch (b) {
                    case 0:
                        q52Var.q0();
                        return;
                    case 1:
                        q52Var.n0();
                        return;
                    case 2:
                        q52Var.r0();
                        return;
                    case 3:
                        q52Var.q0();
                        return;
                    case 4:
                        q52Var.q0();
                        return;
                    case 5:
                        q52Var.q0();
                        return;
                    default:
                        q52Var.v0();
                        return;
                }
            }
        });
        frameLayout5.addView(i6, sye.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, sye.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        C0(false, false);
        es7.f(i).b(this, es7.c4);
        x0();
        this.U = true;
        c.D(i).n0(user, new j52(this, (byte) 0));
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
        return i0(this.v0);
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
        if (TextUtils.equals(c.D(this.J).h.g(), "USD")) {
            return 2;
        }
        return 0;
    }

    private BigDecimal getCurrencyPerGram() {
        c D = c.D(this.J);
        D.h.f();
        double h = D.h.h();
        double d = ah7.s1(this.J).n4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    private long getGramNanoAmount() {
        BigDecimal o0 = o0(this.h0.getText().toString());
        if (this.G0) {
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
        DecimalFormat decimalFormat = this.g1;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.g1 = decimalFormat;
        }
        if (gramNanoAmount > 0) {
            return decimalFormat.format(BigDecimal.valueOf(gramNanoAmount, 9));
        }
        return "";
    }

    private TL_wallet.currencyRate getSelectedCurrencyRate() {
        s63 s63Var = c.D(this.J).h;
        TL_wallet.currencyRates f = s63Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, s63Var.g())) {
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
        this.q0 = f;
        TextView textView = this.m0;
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
        boolean z;
        float max = Math.max(this.z0, Math.max(0.0f, Math.min(1.0f, this.y0)));
        this.z0 = max;
        float f = 1.0f - max;
        float f2 = this.y0;
        if (this.x0 == null && f2 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        j0d j0dVar = this.g0;
        j0dVar.e(f2, max, z);
        j0dVar.setTranslationY((1.0f - this.y0) * (((this.c0.getHeight() / 2.0f) - j0dVar.getTop()) - (j0dVar.getHeight() / 2.0f)));
        float f3 = this.z0;
        vn vnVar = this.i0;
        vnVar.setAlpha(f3);
        vnVar.setTranslationY(pl.M(16.0f) * f);
        float f4 = this.z0;
        FrameLayout frameLayout = this.e0;
        frameLayout.setAlpha(f4);
        frameLayout.setTranslationY(pl.M(16.0f) * f);
        float f5 = this.z0;
        FrameLayout frameLayout2 = this.w0;
        frameLayout2.setAlpha(f5);
        frameLayout2.setTranslationY(pl.M(24.0f) * f);
    }

    @Override
    public final void B() {
        d0();
        Activity activity = this.a0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.b0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
            this.a0 = null;
        }
        x22 x22Var = this.d;
        x22Var.g2.setDrawGlassTitle(true);
        this.W0 = false;
        this.X0 = false;
        wt wtVar = this.Z0;
        if (wtVar != null) {
            removeCallbacks(wtVar);
            this.Z0 = null;
        }
        qd qdVar = this.e1;
        if (qdVar != null) {
            qdVar.dismiss();
        }
        this.N.setVisibility(8);
        EditTextBoldCursor editTextBoldCursor = this.h0;
        x22Var.j(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void B0() {
        c0();
        if (this.M0 && this.c0.getHeight() > 0) {
            FrameLayout frameLayout = this.v0;
            if (frameLayout.getHeight() > 0) {
                boolean z = this.N0;
                float f = this.L0;
                if (!z) {
                    f = 1.0f - f;
                }
                float f2 = this.T0;
                float z2 = en4.z(this.U0, f2, f, f2);
                float f3 = this.R0;
                float z3 = en4.z(this.S0, f3, f, f3);
                frameLayout.setTranslationY(z2 - (getBottomYOnScreen() - frameLayout.getTranslationY()));
                szc szcVar = this.M;
                szcVar.setTranslationY(z3 - (i0(szcVar) - szcVar.getTranslationY()));
                z0();
            }
        }
    }

    public final void C0(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2 && this.B0 == z) {
            return;
        }
        this.B0 = z;
        b61 b61Var = this.A0;
        b61Var.animate().cancel();
        TextView textView = this.l0;
        textView.animate().cancel();
        TextView textView2 = this.m0;
        textView2.animate().cancel();
        float f3 = 0.0f;
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.8f;
            f2 = 0.0f;
            f3 = pl.M(60.0f);
        }
        int i = 0;
        if (!z2) {
            if (!z) {
                i = 4;
            }
            b61Var.setVisibility(i);
            b61Var.setAlpha(f2);
            b61Var.setScaleX(f);
            b61Var.setScaleY(f);
            textView.setTranslationY(f3);
            textView2.setTranslationY(f3);
            return;
        }
        b61Var.setVisibility(0);
        ViewPropertyAnimator duration = b61Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
        k63 k63Var = k63.h;
        duration.setInterpolator(k63Var).withEndAction(new f52(this, (byte) 0)).start();
        textView.animate().translationY(f3).setDuration(320L).setInterpolator(k63Var).start();
        textView2.animate().translationY(f3).setDuration(320L).setInterpolator(k63Var).start();
    }

    @Override
    public final void F(float f, float f2) {
        this.L0 = f;
        B0();
        this.j1 = getBottomYOnScreen();
        this.k1 = i0(this.M);
        FrameLayout frameLayout = this.L;
        this.l1 = frameLayout.getTranslationY() + frameLayout.getTop();
        this.i1 = true;
    }

    @Override
    public final void H() {
        boolean z;
        if (!this.M0) {
            return;
        }
        boolean z2 = this.N0;
        float f = this.L0;
        if (!z2) {
            f = 1.0f - f;
        }
        if (f < 0.999f && this.i1) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = z;
        if (z) {
            post(new f52(this, (byte) 5));
        }
        this.M0 = false;
        c0();
        float bottomYOnScreen = getBottomYOnScreen();
        FrameLayout frameLayout = this.v0;
        frameLayout.setTranslationY(this.U0 - (bottomYOnScreen - frameLayout.getTranslationY()));
        szc szcVar = this.M;
        szcVar.setTranslationY(this.S0 - (i0(szcVar) - szcVar.getTranslationY()));
        this.V0 = true;
        requestLayout();
    }

    @Override
    public final void I(boolean z) {
        float f;
        float bottomYOnScreen;
        float i0;
        this.M0 = true;
        this.V0 = false;
        this.N0 = z;
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.L0 = f;
        this.i1 = false;
        boolean z2 = this.h1;
        FrameLayout frameLayout = this.L;
        szc szcVar = this.M;
        if (z2) {
            this.h1 = false;
            this.T0 = this.j1;
            this.R0 = this.k1;
            this.n1 = this.l1 - frameLayout.getTop();
        } else {
            if (this.O0) {
                bottomYOnScreen = this.P0;
            } else {
                bottomYOnScreen = getBottomYOnScreen();
            }
            this.T0 = bottomYOnScreen;
            if (this.O0) {
                i0 = this.Q0;
            } else {
                i0 = i0(szcVar);
            }
            this.R0 = i0;
            int i = this.m1;
            if (i >= 0) {
                f2 = i - frameLayout.getTop();
            }
            this.n1 = f2;
        }
        this.U0 = getBottomYOnScreen() - this.v0.getTranslationY();
        this.S0 = i0(szcVar) - szcVar.getTranslationY();
        B0();
    }

    @Override
    public final void J(int i) {
        if (i == 2) {
            ywc.O0(this.J, this.c, getContext());
        } else if (i == 3) {
            n0();
        }
    }

    @Override
    public final void L() {
        d0();
        u0();
    }

    @Override
    public final void N(int i, int i2) {
        boolean z;
        int M;
        int i3;
        int M2;
        x22 x22Var = this.d;
        if (x22Var.y2.R() > pl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        this.n = z;
        if (z) {
            M = 0;
        } else {
            M = pl.M(70.0f);
        }
        int round = Math.round(pl.M(32.0f) * this.q0) + pl.M(92.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.v0.getLayoutParams();
        layoutParams.height = round;
        layoutParams.bottomMargin = M;
        if (this.K0) {
            i3 = pl.M(56.0f);
            x22Var.J = false;
        } else if (x22Var.l()) {
            i3 = (int) (i2 / 3.5f);
            x22Var.J = true;
        } else {
            i3 = (i2 / 5) << 1;
            x22Var.J = true;
        }
        int d = a10.d(1.0f, i3, 0) + x22Var.T.c;
        FrameLayout frameLayout = this.L;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int e = x07.e(4.0f, d - x22Var.T.c, 0);
        szc szcVar = this.M;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) szcVar.getLayoutParams();
        if (this.K0) {
            M2 = pl.M(4.0f) + a.getCurrentActionBarHeight();
        } else {
            M2 = e - pl.M(4.0f);
        }
        int max = Math.max(0, M2);
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            szcVar.setLayoutParams(layoutParams3);
        }
        y0();
    }

    @Override
    public final void T(l22 l22Var) {
        Activity X;
        d0();
        Activity activity = this.a0;
        x22 x22Var = this.d;
        if (activity == null && !x22Var.m() && Math.min(x22Var.g0, x22Var.h0) < pl.M(700.0f) && (X = pl.X(getContext())) != null) {
            try {
                this.b0 = X.getRequestedOrientation();
                X.setRequestedOrientation(1);
                this.a0 = X;
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        this.W0 = false;
        this.Y0 = false;
        EditTextBoldCursor editTextBoldCursor = this.h0;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        this.X0 = false;
        this.M0 = false;
        this.h1 = false;
        this.i1 = false;
        this.V0 = false;
        float f = 0.0f;
        this.c0.setTranslationY(0.0f);
        this.v0.setTranslationY(0.0f);
        szc szcVar = this.M;
        szcVar.setTranslationY(0.0f);
        szcVar.setAlpha(1.0f);
        this.O0 = false;
        x22Var.g2.setTitle(qf6.M0(2131742630, null));
        x22Var.g2.setDrawGlassTitle(false);
        this.N.setVisibility(0);
        editTextBoldCursor.clearFocus();
        m0();
        j0d j0dVar = this.g0;
        if (j0dVar.getDiamondView().f == null) {
            f = 1.0f;
        }
        this.z0 = f;
        this.y0 = f;
        A0();
        if (this.y0 < 1.0f) {
            j0dVar.getDiamondView().l(new f52(this, (byte) 4));
        }
    }

    @Override
    public final void U() {
        this.W0 = true;
        post(new f52(this, (byte) 6));
    }

    @Override
    public final boolean Y() {
        return !this.Y0;
    }

    public final void c0() {
        float f;
        boolean z = this.N0;
        float f2 = this.L0;
        if (!z) {
            f2 = 1.0f - f2;
        }
        if (this.M0) {
            f = (1.0f - f2) * this.n1;
        } else {
            f = 0.0f;
        }
        FrameLayout frameLayout = this.L;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            this.d.q1(this, 0);
        }
    }

    public final void d0() {
        this.g0.getDiamondView().l(null);
        nva nvaVar = this.x0;
        if (nvaVar != null) {
            nvaVar.d();
        }
        this.y0 = 1.0f;
        A0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.c4) {
            boolean z = this.t0;
            w0();
            if (z != this.t0) {
                m0();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        r52 r52Var = this.d.i2;
        z0();
        if (this.x0 != null || this.y0 < 1.0f) {
            A0();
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
        spannableStringBuilder.append(cVar.q(j, false));
        s0(spannableStringBuilder, length, spannableStringBuilder.length(), getCurrencyDecimalSeparator());
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.C0);
    }

    @Override
    public int getButtonsHideOffset() {
        return pl.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        FrameLayout frameLayout = this.L;
        int top = frameLayout.getTop() + ((int) frameLayout.getTranslationY());
        if (top <= 0) {
            top = getListTopPadding();
        }
        return pl.M(13.0f) + Math.max(0, top - (pl.M(12.0f) + this.d.T.c));
    }

    @Override
    public int getCustomBackground() {
        return wtb.v0(wtb.d6, this.c);
    }

    @Override
    public int getFirstOffset() {
        return pl.M(5.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
        if (layoutParams == null) {
            return 0;
        }
        return layoutParams.topMargin;
    }

    public byte[] getPublicKey() {
        if (this.T == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.T;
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
            r7 r7Var = this.O;
            stb stbVar = this.c;
            if (r7Var != null) {
                r7Var.setIconColor(wtb.v0(wtb.G6, stbVar));
            }
            ShapeDrawable shapeDrawable = this.P;
            if (shapeDrawable != null) {
                wtb.A1(wtb.p1(0.08f, wtb.v0(wtb.z6, stbVar)), shapeDrawable);
                vn vnVar = this.i0;
                if (vnVar != null) {
                    vnVar.invalidate();
                }
            }
            t77 t77Var = this.Q;
            if (t77Var != null) {
                int v0 = wtb.v0(wtb.bm, stbVar);
                t77Var.c.setColor(v0);
                t77Var.w = Integer.valueOf(v0);
                TextView textView = this.j0;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            no2 no2Var = this.R;
            if (no2Var != null) {
                no2Var.y = wtb.v0(wtb.Fi, stbVar);
                oa6 oa6Var = this.k0;
                if (oa6Var != null) {
                    oa6Var.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final float i0(View view) {
        float f = 0.0f;
        while (view.getParent() instanceof View) {
            View view2 = (View) view.getParent();
            f += view.getY() - view2.getScrollY();
            view = view2;
        }
        int[] iArr = this.J0;
        view.getLocationOnScreen(iArr);
        return (f + iArr[1]) - this.d.E1;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.L);
        arrayList.add(this.M);
    }

    public final float j0(View view) {
        if (view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            return ((1.0f - view.getScaleY()) * view.getPivotY()) + (i0(view) - this.w0.getTranslationY());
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
        if (this.G0) {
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
        if (!this.W && !TextUtils.isEmpty(this.S)) {
            vl4 vl4Var = this.u0;
            byte[] bArr = null;
            if (vl4Var != null) {
                vl4Var.run();
                this.u0 = null;
            }
            this.s0 = -1L;
            x0();
            c D = c.D(this.J);
            if (this.t0) {
                String str = this.S;
                long max = Math.max(100000000L, getGramNanoAmount());
                String str2 = this.E0;
                if (this.F0) {
                    bArr = getPublicKey();
                }
                this.u0 = D.l(str, max, str2, bArr, new j52(this, (byte) 1));
            }
        }
    }

    public final void n0() {
        if (!this.W && !this.Y0 && this.Z0 == null && this.e1 == null) {
            q0();
            wt wtVar = new wt(this, SystemClock.uptimeMillis() + 1500, (byte) 7);
            this.Z0 = wtVar;
            post(wtVar);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.V0) {
            this.V0 = false;
            this.c0.setTranslationY(0.0f);
            this.v0.setTranslationY(0.0f);
            this.M.setTranslationY(0.0f);
            p0();
        } else if (this.M0) {
            B0();
        }
        z0();
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        if (!z) {
            u0();
        }
        super.onWindowFocusChanged(z);
    }

    public final void p0() {
        if (this.W0 && !this.M0 && !this.V0 && isAttachedToWindow() && Math.abs(getTranslationY()) < 0.5f && this.c0.getHeight() > 0 && this.v0.getHeight() > 0) {
            this.P0 = getBottomYOnScreen();
            this.Q0 = i0(this.M);
            this.m1 = this.L.getTop();
            this.O0 = true;
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    public final void q0() {
        if (!this.W && !this.Y0) {
            x22 x22Var = this.d;
            if (!x22Var.N) {
                if (!this.W0) {
                    this.X0 = true;
                    return;
                }
                this.X0 = false;
                EditTextBoldCursor editTextBoldCursor = this.h0;
                editTextBoldCursor.setFocusableInTouchMode(true);
                editTextBoldCursor.setShowSoftInputOnFocus(true);
                x22Var.A0(editTextBoldCursor, true);
                editTextBoldCursor.requestFocus();
                x22Var.v(editTextBoldCursor);
                editTextBoldCursor.postDelayed(new f52(this, (byte) 2), 220L);
            }
        }
    }

    @Override
    public final boolean r() {
        x22 x22Var = this.d;
        if (x22Var.y2.R() <= pl.M(20.0f)) {
            return false;
        }
        this.X0 = false;
        wt wtVar = this.Z0;
        if (wtVar != null) {
            removeCallbacks(wtVar);
            this.Z0 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.h0;
        editTextBoldCursor.clearFocus();
        x22Var.j(editTextBoldCursor);
        return true;
    }

    public final void r0() {
        boolean z;
        String h0;
        b61 b61Var = this.A0;
        if (b61Var.e0 && !b61Var.R) {
            c D = c.D(this.J);
            long gramNanoAmount = getGramNanoAmount();
            long A = D.A();
            if (WalletEngine2.isValidAddress(this.S) && gramNanoAmount > 0) {
                long f = ah7.s1(this.J).n4.y0.f();
                byte[] bArr = null;
                if (gramNanoAmount < f) {
                    if (this.G0) {
                        h0 = e0(f, getCurrencyPerGram());
                    } else {
                        h0 = h0(f);
                    }
                    this.h0.setText(h0);
                    this.h0.setSelection(h0.length());
                    EditTextBoldCursor editTextBoldCursor = this.h0;
                    int i = -this.H0;
                    this.H0 = i;
                    pl.C3(i, editTextBoldCursor, null);
                } else if (gramNanoAmount > A) {
                    wx0.APP_ERROR.a();
                    oa6 oa6Var = this.k0;
                    int i2 = -this.H0;
                    this.H0 = i2;
                    pl.C3(i2, oa6Var, null);
                } else {
                    ah7 s1 = ah7.s1(this.J);
                    long M1 = s1.M1(this.K.id);
                    if (s1.n4.x0.f && M1 > 0 && (gramNanoAmount / 1.0E9d) * s1.n4.k.i < (M1 / 1000.0d) * s1.n4.C3.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.d1 = z;
                    this.A0.setLoading(true);
                    this.Y0 = true;
                    this.X0 = false;
                    wt wtVar = this.Z0;
                    if (wtVar != null) {
                        removeCallbacks(wtVar);
                        this.Z0 = null;
                    }
                    this.a1 = null;
                    TLRPC.User user = this.K;
                    String str = this.S;
                    String str2 = this.E0;
                    if (this.F0) {
                        bArr = getPublicKey();
                    }
                    D.q0(user, str, gramNanoAmount, str2, bArr, null, null, new qic(this) {
                        public final q52 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            q52 q52Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    b61 b61Var2 = q52Var.A0;
                                    x22 x22Var = q52Var.d;
                                    if (!q52Var.W && !x22Var.N) {
                                        if (c.N(str3)) {
                                            b61Var2.setLoading(false);
                                            q52Var.Y0 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            x22Var.dismiss();
                                            return;
                                        } else {
                                            b61Var2.setLoading(false);
                                            q52Var.Y0 = false;
                                            c41.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    q52Var.a1 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    }, new qic(this) {
                        public final q52 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            q52 q52Var = this.b;
                            switch (b) {
                                case 0:
                                    String str3 = (String) obj;
                                    b61 b61Var2 = q52Var.A0;
                                    x22 x22Var = q52Var.d;
                                    if (!q52Var.W && !x22Var.N) {
                                        if (c.N(str3)) {
                                            b61Var2.setLoading(false);
                                            q52Var.Y0 = false;
                                            return;
                                        } else if (TextUtils.isEmpty(str3)) {
                                            x22Var.dismiss();
                                            return;
                                        } else {
                                            b61Var2.setLoading(false);
                                            q52Var.Y0 = false;
                                            c41.Y().f0(str3, false);
                                            return;
                                        }
                                    }
                                    return;
                                default:
                                    q52Var.a1 = (TL_wallet.walletTransaction) obj;
                                    return;
                            }
                        }
                    });
                }
            }
        }
    }

    public void setSendTransitionProgress(float f) {
        this.M.setAlpha(1.0f - f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(boolean z) {
        float f;
        float f2 = 0.0f;
        oa6 oa6Var = this.k0;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qf6.M0(2131742717, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) qf6.M0(2131742771, null));
            spannableStringBuilder.append((CharSequence) " >");
            no2 no2Var = new no2(2131232717, 0);
            no2Var.y = wtb.v0(wtb.Fi, this.c);
            float O = pl.O(0.66f);
            no2Var.r = 0.0f;
            no2Var.s = O;
            this.R = no2Var;
            spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new z31(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            oa6Var.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = oa6Var.animate();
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(k63.h).start();
    }

    public final void u0() {
        if (this.Y0 && !this.W) {
            this.X0 = false;
            EditTextBoldCursor editTextBoldCursor = this.h0;
            editTextBoldCursor.setShowSoftInputOnFocus(false);
            editTextBoldCursor.setFocusable(false);
            editTextBoldCursor.clearFocus();
            setFocusableInTouchMode(true);
            requestFocus();
        }
    }

    @Override
    public final void v() {
        if (this.W) {
            return;
        }
        this.W = true;
        d0();
        txc txcVar = this.b1;
        if (txcVar != null) {
            AnimatorSet animatorSet = txcVar.m;
            if (!txcVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    txcVar.a(false);
                }
            }
            this.b1 = null;
        }
        w0d w0dVar = this.c1;
        if (w0dVar != null) {
            AnimatorSet animatorSet2 = w0dVar.m;
            if (!w0dVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    w0dVar.b();
                }
            }
            this.c1 = null;
        }
        ValueAnimator valueAnimator = this.r0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r0 = null;
        }
        Activity activity = this.a0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.b0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
            this.a0 = null;
        }
        this.d0.animate().cancel();
        this.f0.animate().cancel();
        this.k0.animate().cancel();
        this.A0.animate().cancel();
        this.l0.animate().cancel();
        this.m0.animate().cancel();
        wt wtVar = this.Z0;
        if (wtVar != null) {
            removeCallbacks(wtVar);
            this.Z0 = null;
        }
        qd qdVar = this.e1;
        if (qdVar != null) {
            qdVar.dismiss();
        }
        vl4 vl4Var = this.u0;
        if (vl4Var != null) {
            vl4Var.run();
            this.u0 = null;
        }
        es7.f(this.J).n(this, es7.c4);
        x22 x22Var = this.d;
        x22Var.g2.w().removeView(this.N);
        x22Var.j(this.h0);
    }

    public final void v0() {
        String h0;
        BigDecimal currencyPerGram = getCurrencyPerGram();
        if (!this.G0 && currencyPerGram.signum() <= 0) {
            return;
        }
        long gramNanoAmount = getGramNanoAmount();
        this.G0 = !this.G0;
        this.g0.d(c.D(this.J), this.G0);
        if (gramNanoAmount <= 0) {
            h0 = "";
        } else if (this.G0) {
            h0 = e0(gramNanoAmount, currencyPerGram);
        } else {
            h0 = h0(gramNanoAmount);
        }
        EditTextBoldCursor editTextBoldCursor = this.h0;
        editTextBoldCursor.setText(h0);
        editTextBoldCursor.setSelection(h0.length());
    }

    public final void w0() {
        boolean z;
        boolean z2;
        boolean z3;
        CharSequence V;
        SpannableStringBuilder g0;
        String h0;
        y0();
        int i = this.J;
        c D = c.D(i);
        long A = D.A();
        long gramNanoAmount = getGramNanoAmount();
        long f = ah7.s1(i).n4.y0.f();
        int i2 = (gramNanoAmount > 0L ? 1 : (gramNanoAmount == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.h0;
        if (i2 > 0 && gramNanoAmount < f) {
            if (this.G0) {
                h0 = e0(f, getCurrencyPerGram());
            } else {
                h0 = h0(f);
            }
            editTextBoldCursor.setText(h0);
            editTextBoldCursor.setSelection(h0.length());
            int i3 = -this.H0;
            this.H0 = i3;
            pl.C3(i3, editTextBoldCursor, null);
            return;
        }
        boolean z4 = false;
        if (WalletEngine2.isValidAddress(this.S) && gramNanoAmount <= A) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(editTextBoldCursor.getText()) && gramNanoAmount > A) {
            z2 = true;
        } else {
            z2 = false;
        }
        t0(z2);
        String gramsText = getGramsText();
        if (this.S == null && this.U) {
            z3 = true;
        } else {
            z3 = false;
        }
        b61 b61Var = this.A0;
        b61Var.setLoading(z3);
        if (TextUtils.isEmpty(gramsText)) {
            V = qf6.M0(2131742634, null);
        } else {
            V = qf6.V(null, null, 2131742635, c.x(gramsText));
        }
        b61Var.i(V, true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z5 = !isEmpty;
        if (!isEmpty && z && !this.V) {
            z4 = true;
        }
        b61Var.setEnabled(z4);
        C0(z5, this.W0);
        x0();
        this.g0.d(c.D(i), this.G0);
        if (this.G0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.D0).append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            if (this.I0 == null) {
                DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                this.I0 = decimalFormat;
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            }
            spannableStringBuilder.append((CharSequence) this.I0.format(BigDecimal.valueOf(gramNanoAmount).movePointLeft(9)));
            s0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
            spannableStringBuilder.append((CharSequence) " ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) qf6.M0(2131749279, null));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
            g0 = spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.C0);
        } else {
            g0 = g0(D, gramNanoAmount);
        }
        this.i0.setText(g0);
    }

    public final void x0() {
        boolean z;
        boolean z2;
        float f;
        int i = this.J;
        c D = c.D(i);
        this.l0.setText(qf6.V(null, null, 2131742819, c.x(c.t(D.A(), true))));
        long f2 = ah7.s1(i).n4.y0.f();
        if (!D.O() && D.A() >= f2) {
            z = true;
        } else {
            z = false;
        }
        this.t0 = z;
        boolean z3 = this.p0 | (!TextUtils.isEmpty(this.h0.getText()));
        this.p0 = z3;
        if (this.t0 && z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.o0 != z2) {
            this.o0 = z2;
            ValueAnimator valueAnimator = this.r0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r0 = null;
            }
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.W0 && isAttachedToWindow()) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q0, f);
                this.r0 = ofFloat;
                ofFloat.setDuration(320L);
                this.r0.setInterpolator(k63.h);
                this.r0.addUpdateListener(new ht1(this, (byte) 5));
                this.r0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.s0;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.m0;
        if (i2 >= 0) {
            textView.setText(qf6.V(null, null, 2131742705, c.w(j, false)));
        } else {
            textView.setText(qf6.V(null, null, 2131742705, this.n0));
        }
    }

    public final void y0() {
        TextView textView;
        final boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        LinearLayout linearLayout = this.d0;
        if (linearLayout != null && (textView = this.f0) != null) {
            if (getGramNanoAmount() <= 0 && this.j0.getVisibility() != 0 && !this.K0) {
                z = false;
            } else {
                z = true;
            }
            if (z != this.f1) {
                this.f1 = z;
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
                    public final q52 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        q52 q52Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = q52Var.d0;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = q52Var.f0;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                k63 k63Var = k63.h;
                duration.setInterpolator(k63Var).start();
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
                    public final q52 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        q52 q52Var = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout2 = q52Var.d0;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout2.setVisibility(i);
                                return;
                            default:
                                TextView textView2 = q52Var.f0;
                                if (!z2) {
                                    i = 0;
                                }
                                textView2.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(k63Var).start();
            }
        }
    }

    public final void z0() {
        float f;
        View view = this.c0;
        if (view.getHeight() > 0) {
            FrameLayout frameLayout = this.v0;
            if (frameLayout.getHeight() > 0) {
                View view2 = this.L;
                float i0 = i0(view2);
                szc szcVar = this.M;
                if (szcVar.getVisibility() == 0) {
                    f = Math.max(i0, (szcVar.getScaleY() * (szcVar.getContentBottom() - szcVar.getPivotY())) + szcVar.getPivotY() + i0(szcVar));
                } else {
                    f = i0;
                }
                float max = Math.max(0.0f, Math.min(Math.min(Math.min((i0 + view2.getHeight()) - ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin, j0(this.l0)), j0(this.m0)), j0(this.A0)) - f);
                float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(pl.M(12.0f), max / 4.0f) * 2.0f)) / view.getHeight());
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
                view.setScaleX(min);
                view.setScaleY(min);
                float f2 = (max / 2.0f) + f;
                view.setTranslationY(f2 - ((view.getHeight() / 2.0f) + (i0(view) - view.getTranslationY())));
            }
        }
    }
}
