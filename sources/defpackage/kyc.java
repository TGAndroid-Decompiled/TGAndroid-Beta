package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class kyc extends ldc implements hq7 {
    public LinearLayout E;
    public jyc F;
    public ShapeDrawable G;
    public a67 H;
    public EditTextBoldCursor I;
    public boolean J;
    public final Runnable K;
    public final ViewTreeObserver.OnWindowFocusChangeListener L;
    public SpannableString M;
    public SpannableString N;
    public in O;
    public TextView P;
    public TextView Q;
    public v86 R;
    public TextView S;
    public SpannableString T;
    public fx0 U;
    public SpannableString V;
    public boolean W;
    public boolean X;
    public float Y;
    public ValueAnimator Z;
    public LinearLayout a0;
    public pta b0;
    public float c0;
    public float d0;
    public TL_wallet.walletUserAddress e;
    public d51 e0;
    public TLRPC.User f;
    public long f0;
    public boolean g0;
    public String h;
    public String h0;
    public boolean i0;
    public int j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public String n;
    public DecimalFormat n0;
    public DecimalFormat o0;
    public int p0;
    public boolean q0;
    public boolean r;
    public TL_wallet.walletTransaction r0;
    public long s;
    public zuc s0;
    public xyc t0;
    public cv1 u0;
    public tvc v0;
    public rxc w;
    public int w0;
    public f7 x;
    public int x0;
    public FrameLayout y;

    public kyc(int i, String str) {
        this.s = 0L;
        this.K = new wxc(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                kyc kycVar = kyc.this;
                Runnable runnable = kycVar.K;
                if (z && kycVar.J && (editTextBoldCursor = kycVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    kycVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        r0();
        this.r = true;
        c.D(this.currentAccount).m0(new yxc(this, (byte) 0), str);
    }

    public static int c0(kyc kycVar) {
        return kycVar.currentAccount;
    }

    public static int d0(kyc kycVar) {
        return kycVar.currentAccount;
    }

    public static int h0(BigDecimal bigDecimal) {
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

    public static String l0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal t0(String str) {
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

    public static void y0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    public final void A0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) xd6.M0(2131742726, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) xd6.M0(2131742780, null));
            spannableStringBuilder.append((CharSequence) " >");
            gn2 gn2Var = new gn2(2131232716, 0);
            float O = hl.O(0.66f);
            gn2Var.r = 0.0f;
            gn2Var.s = O;
            spannableStringBuilder.setSpan(gn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new b31(this, (byte) 11), length, spannableStringBuilder.length(), 33);
            this.R.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = this.R.animate();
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(v43.h).start();
    }

    public final void B0() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        CharSequence V;
        String l0;
        D0();
        if (this.I != null && this.e0 != null) {
            c D = c.D(this.currentAccount);
            long A = D.A();
            long k0 = k0();
            long f = ef7.s1(this.currentAccount).l4.x0.f();
            int i = (k0 > 0L ? 1 : (k0 == 0L ? 0 : -1));
            if (i > 0 && k0 < f) {
                if (this.l0) {
                    l0 = g0(f, i0());
                } else {
                    l0 = l0(f);
                }
                this.F.setAmountText(l0);
                this.I.setSelection(l0.length());
                EditTextBoldCursor editTextBoldCursor = this.I;
                int i2 = -this.p0;
                this.p0 = i2;
                hl.B3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && k0 <= A) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.I.getText()) && k0 > A) {
                z2 = true;
            } else {
                z2 = false;
            }
            A0(z2);
            long k02 = k0();
            DecimalFormat decimalFormat = this.n0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
                this.n0 = decimalFormat;
            }
            if (k02 > 0) {
                str = decimalFormat.format(BigDecimal.valueOf(k02, 9));
            } else {
                str = "";
            }
            d51 d51Var = this.e0;
            if (!this.r && !this.q0) {
                z3 = false;
            } else {
                z3 = true;
            }
            d51Var.setLoading(z3);
            d51 d51Var2 = this.e0;
            if (TextUtils.isEmpty(str)) {
                V = xd6.M0(2131742643, null);
            } else {
                V = xd6.V(null, null, 2131742644, c.x(str));
            }
            d51Var2.i(V, true, true);
            this.e0.setEnabled(z);
            C0();
            E0();
            boolean z4 = this.l0;
            in inVar = this.O;
            if (z4) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) this.N).append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                if (this.o0 == null) {
                    DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                    this.o0 = decimalFormat2;
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                }
                spannableStringBuilder.append((CharSequence) this.o0.format(BigDecimal.valueOf(k0).movePointLeft(9)));
                y0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
                spannableStringBuilder.append((CharSequence) " ");
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) xd6.M0(2131749279, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                inVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M));
                return;
            }
            inVar.setText(j0(D, k0));
        }
    }

    public final void C0() {
        boolean z;
        boolean z2;
        float f;
        if (this.S != null) {
            c D = c.D(this.currentAccount);
            this.S.setText(xd6.V(null, null, 2131742828, c.x(c.t(D.A(), false))));
            boolean z3 = this.X;
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !TextUtils.isEmpty(editTextBoldCursor.getText())) {
                z = true;
            } else {
                z = false;
            }
            this.X = z3 | z;
            if ((!D.O() || c.b(D.y(), this.h)) && this.X) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long j = this.f0;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                fx0 fx0Var = this.U;
                if (i >= 0) {
                    fx0Var.setText(xd6.V(null, null, 2131742714, c.w(j, false)));
                } else {
                    fx0Var.setText(xd6.V(null, null, 2131742714, this.V));
                }
            }
            if (this.W == z2) {
                return;
            }
            this.W = z2;
            ValueAnimator valueAnimator = this.Z;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Z = null;
            }
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!this.U.isAttachedToWindow()) {
                x0(f);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y, f);
            this.Z = ofFloat;
            ofFloat.setDuration(320L);
            this.Z.setInterpolator(v43.h);
            this.Z.addUpdateListener(new o3c(this, (byte) 17));
            this.Z.start();
        }
    }

    public final void D0() {
        final boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        if (this.E != null && this.P != null) {
            if (k0() <= 0 && this.Q.getVisibility() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z != this.m0) {
                this.m0 = z;
                this.E.setVisibility(0);
                this.P.setVisibility(0);
                ViewPropertyAnimator animate = this.E.animate();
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
                    public final kyc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        kyc kycVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = kycVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = kycVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                v43 v43Var = v43.h;
                duration.setInterpolator(v43Var).start();
                ViewPropertyAnimator animate2 = this.P.animate();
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
                    public final kyc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        kyc kycVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = kycVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = kycVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(v43Var).start();
            }
        }
    }

    public final void E0() {
        this.F.d(c.D(this.currentAccount), this.l0);
    }

    public final void F0() {
        boolean z;
        float f = this.c0;
        float f2 = 1.0f - f;
        float max = Math.max(this.d0, Math.max(0.0f, Math.min(1.0f, f)));
        this.d0 = max;
        float f3 = 1.0f - max;
        jyc jycVar = this.F;
        float f4 = this.c0;
        if (this.b0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        jycVar.e(f4, max, z);
        this.F.setTranslationY((((this.x.getHeight() / 2.0f) - this.F.getTop()) - (this.F.getHeight() / 2.0f)) * f2);
        this.O.setAlpha(this.d0);
        this.O.setTranslationY(hl.M(16.0f) * f3);
        this.y.setAlpha(this.d0);
        this.y.setTranslationY(hl.M(16.0f) * f3);
        this.a0.setAlpha(this.d0);
        for (int i = 0; i < this.a0.getChildCount(); i++) {
            this.a0.getChildAt(i).setTranslationY(hl.M(24.0f) * f3);
        }
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131742639, null);
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        BigDecimal stripTrailingZeros;
        View createView = super.createView(context);
        this.fragmentView = createView;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = xrb.d6;
        vsb.h(i, getResourceProvider(), view);
        vsb.h(i, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        r7 a = this.actionBar.t().a(1, 2131231250);
        a.setContentDescription(xd6.M0(2131754834, null));
        a.e(2, 2131232052, xd6.M0(2131742780, null));
        a.e(3, 2131231785, xd6.M0(2131742848, null));
        this.actionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 28));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        rxc rxcVar = new rxc(this.resourceProvider, context, new wxc(this, (byte) 5), new wxc(this, (byte) 6));
        this.w = rxcVar;
        frameLayout.addView(rxcVar, rwe.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        rxc rxcVar2 = this.w;
        if (rxcVar2 != null) {
            rxcVar2.a(this.h, this.f);
        }
        f7 f7Var = new f7(this, context);
        this.x = f7Var;
        f7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, rwe.e(-1, -2, 17));
        jyc jycVar = new jyc(0, getResourceProvider(), context);
        this.F = jycVar;
        if (jycVar.getDiamondView().f == null) {
            this.d0 = 1.0f;
            this.c0 = 1.0f;
        }
        this.x.addView(this.F, rwe.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.F.getEditText();
        this.I = editText;
        editText.setFilters(new InputFilter[]{new c42(this, (byte) 3)});
        this.I.setImeOptions(33554438);
        this.I.setOnEditorActionListener(new dyc(this, (byte) 0));
        this.I.addTextChangedListener(new xj6(this, (byte) 26));
        long j = this.s;
        if (j > 0) {
            jyc jycVar2 = this.F;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            jycVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.I;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.M = new SpannableString("⇅");
        gn2 gn2Var = new gn2(2131232842, 0);
        gn2Var.x = 0.72f;
        SpannableString spannableString = this.M;
        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
        this.N = new SpannableString("G");
        gn2 gn2Var2 = new gn2(2131232846, 0);
        gn2Var2.d = false;
        SpannableString spannableString2 = this.N;
        spannableString2.setSpan(gn2Var2, 0, spannableString2.length(), 33);
        in inVar = new in(context, false, true, true, true, true);
        this.O = inVar;
        inVar.c.m(0.35f, 320L, 3.5f, v43.h);
        this.O.setScaleProperty(0.25f);
        this.O.setText(j0(c.D(this.currentAccount), 0L));
        in inVar2 = this.O;
        int i2 = xrb.z6;
        rsb p = vsb.p(i, i2);
        vsb.m(inVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.O.setTextSize(hl.M(14.0f));
        this.O.setTypeface(hl.o1("fonts/gram.ttf"));
        this.O.setGravity(17);
        this.O.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        this.O.setAllowCancel(true);
        int p1 = xrb.p1(0.08f, getThemedColor(i2));
        in inVar3 = this.O;
        ShapeDrawable b0 = xrb.b0(hl.M(14.0f), p1);
        this.G = b0;
        inVar3.setSizeableBackground(b0);
        this.x.addView(this.O, rwe.t(-2, 28, 49, 0, 8, 0, 0));
        c3f.a(this.O);
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final kyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String l0;
                byte b = r2;
                kyc kycVar = this.b;
                switch (b) {
                    case 0:
                        kycVar.s0();
                        return;
                    case 1:
                        kycVar.v0();
                        return;
                    case 2:
                        BigDecimal i0 = kycVar.i0();
                        if (kycVar.l0 || i0.signum() > 0) {
                            long k0 = kycVar.k0();
                            kycVar.l0 = !kycVar.l0;
                            kycVar.E0();
                            if (k0 <= 0) {
                                l0 = "";
                            } else if (kycVar.l0) {
                                l0 = kycVar.g0(k0, i0);
                            } else {
                                l0 = kyc.l0(k0);
                            }
                            kycVar.F.setAmountText(l0);
                            kycVar.I.setSelection(l0.length());
                            return;
                        }
                        return;
                    default:
                        kycVar.o0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, rwe.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.E, rwe.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.P;
        int i3 = xrb.Fi;
        vsb.X(textView2, i3, getResourceProvider());
        vsb.R(this.P, xrb.Z(xrb.p1(0.1f, getThemedColor(i3)), xrb.p1(0.25f, getThemedColor(i3)), 14, 14), vsb.K(0.1f, i3), vsb.K(0.25f, i3), getResourceProvider());
        this.P.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        this.P.setGravity(17);
        this.P.setTypeface(hl.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131742780, null));
        spannableStringBuilder.append((CharSequence) " >");
        gn2 gn2Var3 = new gn2(2131232716, 0);
        float O = hl.O(0.66f);
        gn2Var3.r = 0.0f;
        gn2Var3.s = O;
        spannableStringBuilder.setSpan(gn2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.P.setText(spannableStringBuilder);
        this.y.addView(this.P, rwe.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        c3f.a(this.P);
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final kyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String l0;
                byte b = r2;
                kyc kycVar = this.b;
                switch (b) {
                    case 0:
                        kycVar.s0();
                        return;
                    case 1:
                        kycVar.v0();
                        return;
                    case 2:
                        BigDecimal i0 = kycVar.i0();
                        if (kycVar.l0 || i0.signum() > 0) {
                            long k0 = kycVar.k0();
                            kycVar.l0 = !kycVar.l0;
                            kycVar.E0();
                            if (k0 <= 0) {
                                l0 = "";
                            } else if (kycVar.l0) {
                                l0 = kycVar.g0(k0, i0);
                            } else {
                                l0 = kyc.l0(k0);
                            }
                            kycVar.F.setAmountText(l0);
                            kycVar.I.setSelection(l0.length());
                            return;
                        }
                        return;
                    default:
                        kycVar.o0();
                        return;
                }
            }
        });
        this.E.setVisibility(4);
        this.E.setAlpha(0.0f);
        this.E.setScaleX(0.8f);
        this.E.setScaleY(0.8f);
        this.P.setVisibility(0);
        this.P.setAlpha(1.0f);
        this.P.setScaleX(1.0f);
        this.P.setScaleY(1.0f);
        this.m0 = false;
        this.Q = new TextView(context);
        a67 a67Var = new a67(0, true, false, null);
        a67Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = a67Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, hl.O(0.5f)));
        int i4 = xrb.bm;
        paint.setColor(getThemedColor(i4));
        a67Var.w = Integer.valueOf(getThemedColor(i4));
        this.Q.setPadding(hl.M(15.0f), hl.M(7.0f), hl.M(19.0f), hl.M(8.0f));
        this.Q.setBackground(a67Var);
        this.H = a67Var;
        this.Q.setTextSize(1, 14.0f);
        vsb.X(this.Q, i2, getResourceProvider());
        this.Q.setTypeface(hl.o());
        this.Q.setEllipsize(TextUtils.TruncateAt.END);
        this.Q.setMaxLines(4);
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        TextView textView3 = this.Q;
        if (isEmpty) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(this.h0);
            this.Q.setVisibility(0);
        }
        this.E.addView(this.Q, rwe.t(-2, -2, 49, 32, 12, 32, 0));
        this.Q.setOnClickListener(new View.OnClickListener(this) {
            public final kyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String l0;
                byte b = r2;
                kyc kycVar = this.b;
                switch (b) {
                    case 0:
                        kycVar.s0();
                        return;
                    case 1:
                        kycVar.v0();
                        return;
                    case 2:
                        BigDecimal i0 = kycVar.i0();
                        if (kycVar.l0 || i0.signum() > 0) {
                            long k0 = kycVar.k0();
                            kycVar.l0 = !kycVar.l0;
                            kycVar.E0();
                            if (k0 <= 0) {
                                l0 = "";
                            } else if (kycVar.l0) {
                                l0 = kycVar.g0(k0, i0);
                            } else {
                                l0 = kyc.l0(k0);
                            }
                            kycVar.F.setAmountText(l0);
                            kycVar.I.setSelection(l0.length());
                            return;
                        }
                        return;
                    default:
                        kycVar.o0();
                        return;
                }
            }
        });
        c3f.b(this.Q, 0.02f, 1.2f);
        D0();
        v86 v86Var = new v86(context, this.resourceProvider);
        this.R = v86Var;
        vsb.X(v86Var, xrb.q7, getResourceProvider());
        vsb.G(this.R, i3, getResourceProvider());
        this.R.setTextSize(1, 14.0f);
        this.R.setGravity(17);
        this.R.setTypeface(hl.o());
        this.R.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        A0(false);
        this.E.addView(this.R, rwe.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.a0.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f));
        this.a0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.S = textView4;
        vsb.X(textView4, i2, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setGravity(17);
        this.a0.addView(this.S, rwe.t(-1, -2, 55, 16, 0, 16, 0));
        this.T = new SpannableString(">");
        gn2 gn2Var4 = new gn2(2131232716, 0);
        gn2Var4.r = 0.0f;
        gn2Var4.s = hl.M(1.0f);
        SpannableString spannableString3 = this.T;
        spannableString3.setSpan(gn2Var4, 0, spannableString3.length(), 33);
        fx0 fx0Var = new fx0((byte) 10, context, this);
        this.U = fx0Var;
        vsb.X(fx0Var, i2, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setPadding(0, hl.M(4.0f), 0, hl.M(4.0f));
        this.U.setVisibility(8);
        this.a0.addView(this.U, rwe.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(xd6.M0(2131748525, null));
        this.V = spannableString4;
        spannableString4.setSpan(new gd6(hl.M(80.0f), this.U), 0, this.V.length(), 33);
        d51 d51Var = new d51(getResourceProvider(), context, true);
        d51Var.setRoundRadius(24);
        this.e0 = d51Var;
        d51Var.setText(xd6.M0(2131742643, null));
        this.e0.setEnabled(false);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final kyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String l0;
                byte b = r2;
                kyc kycVar = this.b;
                switch (b) {
                    case 0:
                        kycVar.s0();
                        return;
                    case 1:
                        kycVar.v0();
                        return;
                    case 2:
                        BigDecimal i0 = kycVar.i0();
                        if (kycVar.l0 || i0.signum() > 0) {
                            long k0 = kycVar.k0();
                            kycVar.l0 = !kycVar.l0;
                            kycVar.E0();
                            if (k0 <= 0) {
                                l0 = "";
                            } else if (kycVar.l0) {
                                l0 = kycVar.g0(k0, i0);
                            } else {
                                l0 = kyc.l0(k0);
                            }
                            kycVar.F.setAmountText(l0);
                            kycVar.I.setSelection(l0.length());
                            return;
                        }
                        return;
                    default:
                        kycVar.o0();
                        return;
                }
            }
        });
        this.a0.addView(this.e0, rwe.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.a0, rwe.e(-1, -2, 87));
        B0();
        F0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.c4) {
            C0();
            B0();
        }
    }

    public final void e0() {
        try {
            ShapeDrawable shapeDrawable = this.G;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(xrb.p1(0.08f, getThemedColor(xrb.z6)));
                this.G.invalidateSelf();
                in inVar = this.O;
                if (inVar != null) {
                    inVar.invalidate();
                }
            }
            if (this.H != null) {
                int themedColor = getThemedColor(xrb.bm);
                this.H.c.setColor(themedColor);
                this.H.w = Integer.valueOf(themedColor);
                this.H.invalidateSelf();
                TextView textView = this.Q;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void f0() {
        jyc jycVar = this.F;
        if (jycVar != null) {
            jycVar.getDiamondView().l(null);
        }
        pta ptaVar = this.b0;
        if (ptaVar != null) {
            ptaVar.d();
        }
        this.c0 = 1.0f;
        if (this.F != null) {
            F0();
        }
    }

    public final String g0(long j, BigDecimal bigDecimal) {
        int i;
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        TL_wallet.currencyRate n0 = n0();
        if (n0 != null) {
            i = n0.exp;
        } else if (TextUtils.equals(c.D(this.currentAccount).h.g(), "USD")) {
            i = 2;
        } else {
            i = 0;
        }
        int max = Math.max(0, Math.min(i, 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int h0 = h0(bigDecimal);
        if (scale.scale() > h0) {
            scale = scale.setScale(h0, RoundingMode.DOWN);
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

    public final BigDecimal i0() {
        c D = c.D(this.currentAccount);
        D.h.f();
        double h = D.h.h();
        double d = ef7.s1(this.currentAccount).l4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final SpannableStringBuilder j0(c cVar, long j) {
        char c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.q(j, false));
        int length2 = spannableStringBuilder.length();
        TL_wallet.currencyRate n0 = n0();
        if (n0 != null && !TextUtils.isEmpty(n0.decimalSeparator)) {
            c = n0.decimalSeparator.charAt(0);
        } else {
            c = '.';
        }
        y0(spannableStringBuilder, length, length2, c);
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M);
    }

    public final long k0() {
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            BigDecimal t0 = t0(editTextBoldCursor.getText().toString());
            if (this.l0) {
                BigDecimal i0 = i0();
                if (i0.signum() <= 0) {
                    return 0L;
                }
                t0 = t0.divide(i0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
            }
            BigInteger bigInteger = t0.movePointRight(9).toBigInteger();
            if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
                return Long.MAX_VALUE;
            }
            return bigInteger.longValue();
        }
        return 0L;
    }

    public final byte[] m0() {
        TL_wallet.walletUserAddress walletuseraddress = this.e;
        if (walletuseraddress == null || walletuseraddress.public_key == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.e.public_key;
            if (i >= bArr.length) {
                return null;
            }
            if (bArr[i] != 0) {
                return bArr;
            }
            i++;
        }
    }

    public final TL_wallet.currencyRate n0() {
        d53 d53Var = c.D(this.currentAccount).h;
        TL_wallet.currencyRates f = d53Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, d53Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public final void o0() {
        zuc.N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        jyc jycVar;
        View view2;
        if (!z && this.u0 != null && (wallettransaction = this.r0) != null && wallettransaction.localMessageId != 0 && (jycVar = this.F) != null) {
            ewc diamondView = jycVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                tvc tvcVar = new tvc(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.u0, this.r0, runnable, null);
                this.v0 = tvcVar;
                return tvcVar.m;
            }
        }
        if (!z && this.s0 != null && this.r0 != null && this.F != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            xyc xycVar = new xyc(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.s0, this.r0, runnable, null);
            this.t0 = xycVar;
            return xycVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.J = false;
        f0();
        tvc tvcVar = this.v0;
        if (tvcVar != null) {
            AnimatorSet animatorSet = tvcVar.m;
            if (!tvcVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    tvcVar.a(false);
                }
            }
            this.v0 = null;
        }
        xyc xycVar = this.t0;
        if (xycVar != null) {
            AnimatorSet animatorSet2 = xycVar.m;
            if (!xycVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    xycVar.b();
                }
            }
            this.t0 = null;
        }
        ValueAnimator valueAnimator = this.Z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
        }
        getNotificationCenter().n(this, lq7.c4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.j0 = i4;
        if (this.a0 != null) {
            int max = Math.max(0, this.k0 - i4);
            this.a0.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f) + this.j0);
            if (this.w0 != max) {
                this.a0.animate().cancel();
                this.a0.animate().translationY(-max).setDuration(320L).setInterpolator(v43.h).start();
                this.w0 = max;
            }
        }
    }

    @Override
    public final a7d onInsetsInternal(View view, a7d a7dVar) {
        this.k0 = a7dVar.a.f(8).d;
        return super.onInsetsInternal(view, a7dVar);
    }

    @Override
    public final void onPause() {
        f0();
        this.J = false;
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
            this.fragmentView.requestFocus();
            hl.u1(this.I);
        }
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        r0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
            int themedColor = getThemedColor(xrb.d6);
            LinearLayout linearLayout = this.a0;
            if (linearLayout != null && themedColor != this.x0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.x0 = themedColor;
                ((GradientDrawable) this.a0.getBackground()).setColors(new int[]{xrb.p1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && this.J && (editTextBoldCursor = this.I) != null) {
            Runnable runnable = this.K;
            editTextBoldCursor.removeCallbacks(runnable);
            this.I.post(runnable);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        jyc jycVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (jycVar = this.F) != null && this.c0 < 1.0f) {
            jycVar.getDiamondView().l(new wxc(this, (byte) 1));
        }
        if (z && !z2 && (editTextBoldCursor = this.I) != null) {
            Runnable runnable = this.K;
            editTextBoldCursor.removeCallbacks(runnable);
            if (this.s > 0) {
                EditTextBoldCursor editTextBoldCursor2 = this.I;
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
            }
            this.J = true;
            this.I.requestFocus();
            this.I.post(runnable);
        }
    }

    public final void p0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = ef7.s1(this.currentAccount).X1(Long.valueOf(walletuseraddress.user_id));
        }
        wa waVar = this.a;
        if (waVar != null) {
            waVar.g3.O(true);
        }
        B0();
        rxc rxcVar = this.w;
        if (rxcVar != null) {
            rxcVar.a(this.h, this.f);
        }
    }

    public final void q0(String str) {
        if (c.N(str)) {
            this.q0 = false;
            this.e0.setLoading(false);
        } else if (str != null) {
            this.q0 = false;
            this.e0.setLoading(false);
            e31.b0(this).f0(str, false);
        } else if (this.g0) {
            zm5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && b00.g(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof cv1) && eVar.getCurrentAccount() == this.currentAccount) {
                        cv1 cv1Var = (cv1) eVar;
                        if (cv1Var.a() == j && cv1Var.g4 == 0) {
                            this.u0 = cv1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.u0 == null) {
                    getNotificationCenter().k(lq7.u, Long.valueOf(j), Boolean.FALSE);
                    cv1 fa = cv1.fa(j);
                    fa.setCurrentAccount(this.currentAccount);
                    if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, fa)) {
                        finishFragment();
                        return;
                    }
                    this.u0 = fa;
                }
                finishFragment();
            }
        } else {
            u0();
        }
    }

    public final void r0() {
        byte[] bArr;
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.f0 = -1L;
            C0();
            c D = c.D(this.currentAccount);
            if (D.O() && !c.b(D.y(), this.h) && this.f != null && TextUtils.isEmpty(this.n)) {
                return;
            }
            String str = this.h;
            String str2 = this.h0;
            if (this.i0) {
                bArr = m0();
            } else {
                bArr = null;
            }
            D.l(str, 0L, str2, bArr, new yxc(this, (byte) 1));
        }
    }

    public final void s0() {
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        int i;
        int i2;
        int M;
        boolean z3;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            if (this.k0 - this.j0 > hl.M(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = xd6.M0(2131742848, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            k42 k42Var = new k42(this, parentActivity);
            k42Var.setTextSize(1, 18.0f);
            vsb.X(k42Var, xrb.j5, getResourceProvider());
            vsb.D(k42Var, xrb.t5, getResourceProvider());
            k42Var.setHint(xd6.M0(2131742812, null));
            k42Var.setText(this.h0);
            k42Var.setSelection(k42Var.length());
            k42Var.setInputType(147457);
            k42Var.setMaxLines(5);
            k42Var.setImeOptions(6);
            vsb.F(k42Var, xrb.k6, xrb.l6, xrb.p7, getResourceProvider());
            k42Var.setBackground(null);
            k42Var.setPadding(0, hl.M(10.0f), hl.M(48.0f), hl.M(10.0f));
            ch2 ch2Var = new ch2(1, getResourceProvider(), parentActivity);
            int i3 = xrb.i6;
            hf0 f0 = xrb.f0(xrb.v0(i3, this.resourceProvider), 7, hl.M(12.0f));
            rsb M2 = vsb.M(i3);
            trb trbVar = this.resourceProvider;
            ch2Var.setBackground(f0);
            vsb.j(ch2Var, f0, null, M2, trbVar);
            String M02 = xd6.M0(2131742719, null);
            if (this.i0 && m0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            ch2Var.e(M02, "", z2, false, false);
            ch2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ch2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (xd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            ch2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (xd6.a0) {
                i2 = hl.M(4.0f);
            } else {
                i2 = 0;
            }
            int M3 = hl.M(12.0f);
            if (xd6.a0) {
                M = 0;
            } else {
                M = hl.M(4.0f);
            }
            ch2Var.setPadding(i2, M3, M, hl.M(12.0f));
            if (m0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ch2Var.setEnabled(z3);
            ch2Var.setOnClickListener(new qd(ch2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(k42Var, rwe.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(ch2Var, rwe.t(-1, -2, 83, 8, 0, 8, 0));
            idVar.H = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            idVar.a = hl.M(292.0f);
            alertDialog$Builder.g(xd6.M0(2131752562, null), new fhc((byte) 5));
            alertDialog$Builder.j(xd6.M0(2131754479, null), new u78(this, k42Var, ch2Var, (byte) 24));
            idVar.setOnShowListener(new ig(k42Var, (byte) 6));
            idVar.setOnDismissListener(new oo8(this, (byte) 17));
            if (z) {
                idVar.q(250L);
            } else {
                idVar.show();
            }
            idVar.k0 = false;
            View c = idVar.c(-1);
            if ((c instanceof TextView) && !TextUtils.isEmpty(this.h0)) {
                k42Var.addTextChangedListener(new l42(k42Var, (TextView) c, (byte) 0));
            }
        }
    }

    public final void u0() {
        zm5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && b00.g(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof syc) {
                    ((ActionBarLayout) parentLayout).c0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (dp1.m(2, fragmentStack) instanceof zuc) && ((e) dp1.m(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.s0 = (zuc) dp1.m(2, fragmentStack);
            } else {
                zuc zucVar = new zuc();
                zucVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, zucVar)) {
                    this.s0 = zucVar;
                }
            }
            finishFragment();
        }
    }

    public final void v0() {
        String l0;
        d51 d51Var = this.e0;
        if (d51Var.e0 && !d51Var.R) {
            c D = c.D(this.currentAccount);
            long k0 = k0();
            long A = D.A();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && k0 > 0) {
                long f = ef7.s1(this.currentAccount).l4.x0.f();
                byte[] bArr = null;
                if (k0 < f) {
                    if (this.l0) {
                        l0 = g0(f, i0());
                    } else {
                        l0 = l0(f);
                    }
                    this.F.setAmountText(l0);
                    this.I.setSelection(l0.length());
                    EditTextBoldCursor editTextBoldCursor = this.I;
                    int i = -this.p0;
                    this.p0 = i;
                    hl.B3(i, editTextBoldCursor, null);
                } else if (k0 > A) {
                    yw0.APP_ERROR.a();
                    v86 v86Var = this.R;
                    int i2 = -this.p0;
                    this.p0 = i2;
                    hl.B3(i2, v86Var, null);
                } else {
                    long j = this.f0;
                    if (j >= 0 && k0 + j > A) {
                        k0 -= j;
                    }
                    boolean z = false;
                    this.J = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.I;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.K);
                        this.fragmentView.requestFocus();
                        hl.u1(this.I);
                    }
                    this.e0.setLoading(true);
                    this.r0 = null;
                    if (this.f != null && TextUtils.isEmpty(this.n)) {
                        this.q0 = true;
                        TLRPC.User user = this.f;
                        long j2 = k0;
                        String str = this.h;
                        String str2 = this.h0;
                        if (this.i0) {
                            bArr = m0();
                        }
                        D.q0(user, str, j2, str2, bArr, null, null, new zxc(this, (byte) 0), new zxc(this, (byte) 1));
                        return;
                    }
                    String str3 = this.h0;
                    if (this.i0) {
                        bArr = m0();
                    }
                    if (bArr != null) {
                        z = true;
                    }
                    if (D.O()) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.peer = c.h(this.f, this.h, this.n);
                        wallettransaction.comment = str3;
                        wallettransaction.comment_encrypted = z;
                        wallettransaction.date = getConnectionsManager().getCurrentTime();
                        wallettransaction.fee = Math.max(0L, this.f0);
                        wallettransaction.gasless = true;
                        wallettransaction.amount = k0;
                        hl.u1(this.I);
                        zuc.K0(getParentActivity(), getCurrentAccount(), wallettransaction, new ayc(this, D, k0, (byte) 0), new yxc(this, (byte) 3), m0(), null, getResourceProvider());
                        hl.e3(new wxc(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = k0;
                    D.l(this.h, j3, str3, bArr, new ed7(this, str3, z, D, j3));
                }
            }
        }
    }

    public final void w0() {
        this.g0 = true;
    }

    public final void x0(float f) {
        int i;
        this.Y = f;
        this.U.setAlpha(f);
        fx0 fx0Var = this.U;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        fx0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.U.getLayoutParams()).topMargin = Math.round(hl.M(4.0f) * f);
        this.U.requestLayout();
    }

    public final void z0(String str) {
        this.n = str;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setTitle(xd6.M0(2131742639, null));
        }
    }

    public kyc(String str) {
        this(wec.t0, str);
    }

    public kyc(TLRPC.User user) {
        this.s = 0L;
        this.K = new wxc(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                kyc kycVar = kyc.this;
                Runnable runnable = kycVar.K;
                if (z && kycVar.J && (editTextBoldCursor = kycVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    kycVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.D(this.currentAccount).n0(user, new yxc(this, (byte) 2));
    }

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
    }

    @Override
    public final void a0(acc accVar, View view) {
    }
}
