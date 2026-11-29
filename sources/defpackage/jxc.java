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
public final class jxc extends pcc implements kp7 {
    public LinearLayout E;
    public ixc F;
    public ShapeDrawable G;
    public s57 H;
    public EditTextBoldCursor I;
    public boolean J;
    public final Runnable K;
    public final ViewTreeObserver.OnWindowFocusChangeListener L;
    public SpannableString M;
    public SpannableString N;
    public jo O;
    public TextView P;
    public TextView Q;
    public n86 R;
    public TextView S;
    public SpannableString T;
    public ey0 U;
    public SpannableString V;
    public boolean W;
    public boolean X;
    public float Y;
    public ValueAnimator Z;
    public LinearLayout a0;
    public qsa b0;
    public float c0;
    public float d0;
    public TL_wallet.walletUserAddress e;
    public c61 e0;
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
    public ytc s0;
    public vxc t0;
    public zv1 u0;
    public suc v0;
    public qwc w;
    public int w0;
    public f7 x;
    public int x0;
    public FrameLayout y;

    public jxc(int i, String str) {
        this.s = 0L;
        this.K = new xwc(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                jxc jxcVar = jxc.this;
                Runnable runnable = jxcVar.K;
                if (z && jxcVar.J && (editTextBoldCursor = jxcVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    jxcVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        s0();
        this.r = true;
        c.C(this.currentAccount).j0(new zwc(this, (byte) 0), str);
    }

    public static int d0(jxc jxcVar) {
        return jxcVar.currentAccount;
    }

    public static int e0(jxc jxcVar) {
        return jxcVar.currentAccount;
    }

    public static int i0(BigDecimal bigDecimal) {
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

    public static String m0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal u0(String str) {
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

    public static void z0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    public final void A0(String str) {
        this.n = str;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setTitle(nd6.M0(2131742615, null));
        }
    }

    public final void B0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) nd6.M0(2131742702, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) nd6.M0(2131742756, null));
            spannableStringBuilder.append((CharSequence) " >");
            do2 do2Var = new do2(2131232714, 0);
            float N = hm.N(0.66f);
            do2Var.r = 0.0f;
            do2Var.s = N;
            spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new a41(this, (byte) 11), length, spannableStringBuilder.length(), 33);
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(r53.h).start();
    }

    public final void C0() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        CharSequence V;
        String m0;
        E0();
        if (this.I != null && this.e0 != null) {
            c C = c.C(this.currentAccount);
            long z4 = C.z();
            long l0 = l0();
            long f = ye7.t1(this.currentAccount).m4.x0.f();
            int i = (l0 > 0L ? 1 : (l0 == 0L ? 0 : -1));
            if (i > 0 && l0 < f) {
                if (this.l0) {
                    m0 = h0(f, j0());
                } else {
                    m0 = m0(f);
                }
                this.F.setAmountText(m0);
                this.I.setSelection(m0.length());
                EditTextBoldCursor editTextBoldCursor = this.I;
                int i2 = -this.p0;
                this.p0 = i2;
                hm.A3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && l0 <= z4) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.I.getText()) && l0 > z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            B0(z2);
            long l02 = l0();
            DecimalFormat decimalFormat = this.n0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
                this.n0 = decimalFormat;
            }
            if (l02 > 0) {
                str = decimalFormat.format(BigDecimal.valueOf(l02, 9));
            } else {
                str = "";
            }
            c61 c61Var = this.e0;
            if (!this.r && !this.q0) {
                z3 = false;
            } else {
                z3 = true;
            }
            c61Var.setLoading(z3);
            c61 c61Var2 = this.e0;
            if (TextUtils.isEmpty(str)) {
                V = nd6.M0(2131742619, null);
            } else {
                V = nd6.V(null, null, 2131742620, c.p("Grams", str, 2131749229));
            }
            c61Var2.i(V, true, true);
            this.e0.setEnabled(z);
            D0();
            F0();
            boolean z5 = this.l0;
            jo joVar = this.O;
            if (z5) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) this.N).append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                if (this.o0 == null) {
                    DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                    this.o0 = decimalFormat2;
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                }
                spannableStringBuilder.append((CharSequence) this.o0.format(BigDecimal.valueOf(l0).movePointLeft(9)));
                z0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
                spannableStringBuilder.append((CharSequence) " ");
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) nd6.M0(2131749255, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                joVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M));
                return;
            }
            joVar.setText(k0(C, l0));
        }
    }

    public final void D0() {
        boolean z;
        boolean z2;
        float f;
        if (this.S != null) {
            c C = c.C(this.currentAccount);
            this.S.setText(nd6.V(null, null, 2131742804, c.p("Grams", c.t(C.z(), false), 2131749229)));
            boolean z3 = this.X;
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !TextUtils.isEmpty(editTextBoldCursor.getText())) {
                z = true;
            } else {
                z = false;
            }
            this.X = z3 | z;
            if ((!C.L() || c.b(C.x(), this.h)) && this.X) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long j = this.f0;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                ey0 ey0Var = this.U;
                if (i >= 0) {
                    ey0Var.setText(nd6.V(null, null, 2131742690, c.w(j, false)));
                } else {
                    ey0Var.setText(nd6.V(null, null, 2131742690, this.V));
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
                y0(f);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y, f);
            this.Z = ofFloat;
            ofFloat.setDuration(320L);
            this.Z.setInterpolator(r53.h);
            this.Z.addUpdateListener(new w1c(this, (byte) 19));
            this.Z.start();
        }
    }

    public final void E0() {
        final boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        if (this.E != null && this.P != null) {
            if (l0() <= 0 && this.Q.getVisibility() != 0) {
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
                    public final jxc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        jxc jxcVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = jxcVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = jxcVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                r53 r53Var = r53.h;
                duration.setInterpolator(r53Var).start();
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
                    public final jxc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        jxc jxcVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = jxcVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = jxcVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(r53Var).start();
            }
        }
    }

    public final void F0() {
        this.F.d(c.C(this.currentAccount), this.l0);
    }

    public final void G0() {
        boolean z;
        float f = this.c0;
        float f2 = 1.0f - f;
        float max = Math.max(this.d0, Math.max(0.0f, Math.min(1.0f, f)));
        this.d0 = max;
        float f3 = 1.0f - max;
        ixc ixcVar = this.F;
        float f4 = this.c0;
        if (this.b0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        ixcVar.e(f4, max, z);
        this.F.setTranslationY((((this.x.getHeight() / 2.0f) - this.F.getTop()) - (this.F.getHeight() / 2.0f)) * f2);
        this.O.setAlpha(this.d0);
        this.O.setTranslationY(hm.L(16.0f) * f3);
        this.y.setAlpha(this.d0);
        this.y.setTranslationY(hm.L(16.0f) * f3);
        this.a0.setAlpha(this.d0);
        for (int i = 0; i < this.a0.getChildCount(); i++) {
            this.a0.getChildAt(i).setTranslationY(hm.L(24.0f) * f3);
        }
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131742615, null);
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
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
        int i = brb.d6;
        asb.h(i, getResourceProvider(), view);
        asb.h(i, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        r7 a = this.actionBar.u().a(1, 2131231248);
        a.setContentDescription(nd6.M0(2131754834, null));
        a.e(2, 2131232050, nd6.M0(2131742756, null));
        a.e(3, 2131231783, nd6.M0(2131742824, null));
        this.actionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 28));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        qwc qwcVar = new qwc(this.resourceProvider, context, new xwc(this, (byte) 5), new xwc(this, (byte) 6));
        this.w = qwcVar;
        frameLayout.addView(qwcVar, dve.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        qwc qwcVar2 = this.w;
        if (qwcVar2 != null) {
            qwcVar2.a(this.h, this.f);
        }
        f7 f7Var = new f7(this, context);
        this.x = f7Var;
        f7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, dve.e(-1, -2, 17));
        ixc ixcVar = new ixc(context, getResourceProvider());
        this.F = ixcVar;
        if (ixcVar.getDiamondView().f == null) {
            this.d0 = 1.0f;
            this.c0 = 1.0f;
        }
        this.x.addView(this.F, dve.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.F.getEditText();
        this.I = editText;
        editText.setFilters(new InputFilter[]{new y42(this, (byte) 3)});
        this.I.setImeOptions(33554438);
        this.I.setOnEditorActionListener(new rwc(this, (byte) 1));
        this.I.addTextChangedListener(new ti6(this, (byte) 27));
        long j = this.s;
        if (j > 0) {
            ixc ixcVar2 = this.F;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            ixcVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.I;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.M = new SpannableString("⇅");
        do2 do2Var = new do2(2131232840, 0);
        do2Var.x = 0.72f;
        SpannableString spannableString = this.M;
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        this.N = new SpannableString("G");
        do2 do2Var2 = new do2(2131232844, 0);
        do2Var2.d = false;
        SpannableString spannableString2 = this.N;
        spannableString2.setSpan(do2Var2, 0, spannableString2.length(), 33);
        jo joVar = new jo(context, false, true, true, true, true);
        this.O = joVar;
        joVar.c.m(0.35f, 320L, 3.5f, r53.h);
        this.O.setScaleProperty(0.25f);
        this.O.setText(k0(c.C(this.currentAccount), 0L));
        jo joVar2 = this.O;
        int i2 = brb.z6;
        wrb p = asb.p(i, i2);
        asb.m(joVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.O.setTextSize(hm.L(14.0f));
        this.O.setTypeface(hm.n1("fonts/gram.ttf"));
        this.O.setGravity(17);
        this.O.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        this.O.setAllowCancel(true);
        int p1 = brb.p1(0.08f, getThemedColor(i2));
        jo joVar3 = this.O;
        ShapeDrawable b0 = brb.b0(hm.L(14.0f), p1);
        this.G = b0;
        joVar3.setSizeableBackground(b0);
        this.x.addView(this.O, dve.t(-2, 28, 49, 0, 8, 0, 0));
        s1f.a(this.O);
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final jxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                jxc jxcVar = this.b;
                switch (b) {
                    case 0:
                        jxcVar.t0();
                        return;
                    case 1:
                        jxcVar.w0();
                        return;
                    case 2:
                        BigDecimal j0 = jxcVar.j0();
                        if (jxcVar.l0 || j0.signum() > 0) {
                            long l0 = jxcVar.l0();
                            jxcVar.l0 = !jxcVar.l0;
                            jxcVar.F0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (jxcVar.l0) {
                                m0 = jxcVar.h0(l0, j0);
                            } else {
                                m0 = jxc.m0(l0);
                            }
                            jxcVar.F.setAmountText(m0);
                            jxcVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        jxcVar.p0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, dve.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.E, dve.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.P;
        int i3 = brb.Fi;
        asb.X(textView2, i3, getResourceProvider());
        asb.R(this.P, brb.Z(brb.p1(0.1f, getThemedColor(i3)), brb.p1(0.25f, getThemedColor(i3)), 14, 14), asb.K(0.1f, i3), asb.K(0.25f, i3), getResourceProvider());
        this.P.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        this.P.setGravity(17);
        this.P.setTypeface(hm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131742756, null));
        spannableStringBuilder.append((CharSequence) " >");
        do2 do2Var3 = new do2(2131232714, 0);
        float N = hm.N(0.66f);
        do2Var3.r = 0.0f;
        do2Var3.s = N;
        spannableStringBuilder.setSpan(do2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.P.setText(spannableStringBuilder);
        this.y.addView(this.P, dve.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        s1f.a(this.P);
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final jxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                jxc jxcVar = this.b;
                switch (b) {
                    case 0:
                        jxcVar.t0();
                        return;
                    case 1:
                        jxcVar.w0();
                        return;
                    case 2:
                        BigDecimal j0 = jxcVar.j0();
                        if (jxcVar.l0 || j0.signum() > 0) {
                            long l0 = jxcVar.l0();
                            jxcVar.l0 = !jxcVar.l0;
                            jxcVar.F0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (jxcVar.l0) {
                                m0 = jxcVar.h0(l0, j0);
                            } else {
                                m0 = jxc.m0(l0);
                            }
                            jxcVar.F.setAmountText(m0);
                            jxcVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        jxcVar.p0();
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
        s57 s57Var = new s57(0, true, false, null);
        s57Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = s57Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, hm.N(0.5f)));
        int i4 = brb.bm;
        paint.setColor(getThemedColor(i4));
        s57Var.w = Integer.valueOf(getThemedColor(i4));
        this.Q.setPadding(hm.L(15.0f), hm.L(7.0f), hm.L(19.0f), hm.L(8.0f));
        this.Q.setBackground(s57Var);
        this.H = s57Var;
        this.Q.setTextSize(1, 14.0f);
        asb.X(this.Q, i2, getResourceProvider());
        this.Q.setTypeface(hm.o());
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
        this.E.addView(this.Q, dve.t(-2, -2, 49, 32, 12, 32, 0));
        this.Q.setOnClickListener(new View.OnClickListener(this) {
            public final jxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                jxc jxcVar = this.b;
                switch (b) {
                    case 0:
                        jxcVar.t0();
                        return;
                    case 1:
                        jxcVar.w0();
                        return;
                    case 2:
                        BigDecimal j0 = jxcVar.j0();
                        if (jxcVar.l0 || j0.signum() > 0) {
                            long l0 = jxcVar.l0();
                            jxcVar.l0 = !jxcVar.l0;
                            jxcVar.F0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (jxcVar.l0) {
                                m0 = jxcVar.h0(l0, j0);
                            } else {
                                m0 = jxc.m0(l0);
                            }
                            jxcVar.F.setAmountText(m0);
                            jxcVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        jxcVar.p0();
                        return;
                }
            }
        });
        s1f.b(this.Q, 0.02f, 1.2f);
        E0();
        n86 n86Var = new n86(context, this.resourceProvider);
        this.R = n86Var;
        asb.X(n86Var, brb.q7, getResourceProvider());
        asb.G(this.R, i3, getResourceProvider());
        this.R.setTextSize(1, 14.0f);
        this.R.setGravity(17);
        this.R.setTypeface(hm.o());
        this.R.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        B0(false);
        this.E.addView(this.R, dve.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.a0.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(12.0f));
        this.a0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.S = textView4;
        asb.X(textView4, i2, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setGravity(17);
        this.a0.addView(this.S, dve.t(-1, -2, 55, 16, 0, 16, 0));
        this.T = new SpannableString(">");
        do2 do2Var4 = new do2(2131232714, 0);
        do2Var4.r = 0.0f;
        do2Var4.s = hm.L(1.0f);
        SpannableString spannableString3 = this.T;
        spannableString3.setSpan(do2Var4, 0, spannableString3.length(), 33);
        ey0 ey0Var = new ey0((byte) 10, context, this);
        this.U = ey0Var;
        asb.X(ey0Var, i2, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
        this.U.setVisibility(8);
        this.a0.addView(this.U, dve.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(nd6.M0(2131748501, null));
        this.V = spannableString4;
        spannableString4.setSpan(new xc6(hm.L(80.0f), this.U), 0, this.V.length(), 33);
        c61 c61Var = new c61(getResourceProvider(), context, true);
        c61Var.setRoundRadius(24);
        this.e0 = c61Var;
        c61Var.setText(nd6.M0(2131742619, null));
        this.e0.setEnabled(false);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final jxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                jxc jxcVar = this.b;
                switch (b) {
                    case 0:
                        jxcVar.t0();
                        return;
                    case 1:
                        jxcVar.w0();
                        return;
                    case 2:
                        BigDecimal j0 = jxcVar.j0();
                        if (jxcVar.l0 || j0.signum() > 0) {
                            long l0 = jxcVar.l0();
                            jxcVar.l0 = !jxcVar.l0;
                            jxcVar.F0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (jxcVar.l0) {
                                m0 = jxcVar.h0(l0, j0);
                            } else {
                                m0 = jxc.m0(l0);
                            }
                            jxcVar.F.setAmountText(m0);
                            jxcVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        jxcVar.p0();
                        return;
                }
            }
        });
        this.a0.addView(this.e0, dve.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.a0, dve.e(-1, -2, 87));
        C0();
        G0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.d4) {
            D0();
            C0();
        }
    }

    public final void f0() {
        try {
            ShapeDrawable shapeDrawable = this.G;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(brb.p1(0.08f, getThemedColor(brb.z6)));
                this.G.invalidateSelf();
                jo joVar = this.O;
                if (joVar != null) {
                    joVar.invalidate();
                }
            }
            if (this.H != null) {
                int themedColor = getThemedColor(brb.bm);
                this.H.c.setColor(themedColor);
                this.H.w = Integer.valueOf(themedColor);
                this.H.invalidateSelf();
                TextView textView = this.Q;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void g0() {
        ixc ixcVar = this.F;
        if (ixcVar != null) {
            ixcVar.getDiamondView().l(null);
        }
        qsa qsaVar = this.b0;
        if (qsaVar != null) {
            qsaVar.d();
        }
        this.c0 = 1.0f;
        if (this.F != null) {
            G0();
        }
    }

    public final String h0(long j, BigDecimal bigDecimal) {
        int i;
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        TL_wallet.currencyRate o0 = o0();
        if (o0 != null) {
            i = o0.exp;
        } else if (TextUtils.equals(c.C(this.currentAccount).h.g(), "USD")) {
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
        int i0 = i0(bigDecimal);
        if (scale.scale() > i0) {
            scale = scale.setScale(i0, RoundingMode.DOWN);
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final BigDecimal j0() {
        c C = c.C(this.currentAccount);
        C.h.f();
        double h = C.h.h();
        double d = ye7.t1(this.currentAccount).m4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    public final SpannableStringBuilder k0(c cVar, long j) {
        char c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.q(j, false));
        int length2 = spannableStringBuilder.length();
        TL_wallet.currencyRate o0 = o0();
        if (o0 != null && !TextUtils.isEmpty(o0.decimalSeparator)) {
            c = o0.decimalSeparator.charAt(0);
        } else {
            c = '.';
        }
        z0(spannableStringBuilder, length, length2, c);
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M);
    }

    public final long l0() {
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            BigDecimal u0 = u0(editTextBoldCursor.getText().toString());
            if (this.l0) {
                BigDecimal j0 = j0();
                if (j0.signum() <= 0) {
                    return 0L;
                }
                u0 = u0.divide(j0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
            }
            BigInteger bigInteger = u0.movePointRight(9).toBigInteger();
            if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
                return Long.MAX_VALUE;
            }
            return bigInteger.longValue();
        }
        return 0L;
    }

    public final byte[] n0() {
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

    public final TL_wallet.currencyRate o0() {
        z53 z53Var = c.C(this.currentAccount).h;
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

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        ixc ixcVar;
        View view2;
        if (!z && this.u0 != null && (wallettransaction = this.r0) != null && wallettransaction.localMessageId != 0 && (ixcVar = this.F) != null) {
            evc diamondView = ixcVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                suc sucVar = new suc(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.u0, this.r0, runnable, null);
                this.v0 = sucVar;
                return sucVar.m;
            }
        }
        if (!z && this.s0 != null && this.r0 != null && this.F != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            vxc vxcVar = new vxc(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.s0, this.r0, runnable, null);
            this.t0 = vxcVar;
            return vxcVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.d4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.J = false;
        g0();
        suc sucVar = this.v0;
        if (sucVar != null) {
            AnimatorSet animatorSet = sucVar.m;
            if (!sucVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    sucVar.a(false);
                }
            }
            this.v0 = null;
        }
        vxc vxcVar = this.t0;
        if (vxcVar != null) {
            AnimatorSet animatorSet2 = vxcVar.m;
            if (!vxcVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    vxcVar.b();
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
        getNotificationCenter().n(this, op7.d4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.j0 = i4;
        if (this.a0 != null) {
            int max = Math.max(0, this.k0 - i4);
            this.a0.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(12.0f) + this.j0);
            if (this.w0 != max) {
                this.a0.animate().cancel();
                this.a0.animate().translationY(-max).setDuration(320L).setInterpolator(r53.h).start();
                this.w0 = max;
            }
        }
    }

    @Override
    public final t5d onInsetsInternal(View view, t5d t5dVar) {
        this.k0 = t5dVar.a.f(8).d;
        return super.onInsetsInternal(view, t5dVar);
    }

    @Override
    public final void onPause() {
        g0();
        this.J = false;
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
            this.fragmentView.requestFocus();
            hm.t1(this.I);
        }
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        s0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
            int themedColor = getThemedColor(brb.d6);
            LinearLayout linearLayout = this.a0;
            if (linearLayout != null && themedColor != this.x0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.x0 = themedColor;
                ((GradientDrawable) this.a0.getBackground()).setColors(new int[]{brb.p1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            fd4.g(e, true);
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
        ixc ixcVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (ixcVar = this.F) != null && this.c0 < 1.0f) {
            ixcVar.getDiamondView().l(new xwc(this, (byte) 1));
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

    public final void p0() {
        ytc.L0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void q0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = ye7.t1(this.currentAccount).Y1(Long.valueOf(walletuseraddress.user_id));
        }
        wa waVar = this.a;
        if (waVar != null) {
            waVar.g3.O(true);
        }
        C0();
        qwc qwcVar = this.w;
        if (qwcVar != null) {
            qwcVar.a(this.h, this.f);
        }
    }

    public final void r0(String str) {
        if (c.K(str)) {
            this.q0 = false;
            this.e0.setLoading(false);
        } else if (str != null) {
            this.q0 = false;
            this.e0.setLoading(false);
            d41.b0(this).f0(str, false);
        } else if (this.g0) {
            qm5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && b10.g(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof zv1) && eVar.getCurrentAccount() == this.currentAccount) {
                        zv1 zv1Var = (zv1) eVar;
                        if (zv1Var.a() == j && zv1Var.g4 == 0) {
                            this.u0 = zv1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.u0 == null) {
                    getNotificationCenter().k(op7.u, Long.valueOf(j), Boolean.FALSE);
                    zv1 ha = zv1.ha(j);
                    ha.setCurrentAccount(this.currentAccount);
                    if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, ha)) {
                        finishFragment();
                        return;
                    }
                    this.u0 = ha;
                }
                finishFragment();
            }
        } else {
            v0();
        }
    }

    public final void s0() {
        byte[] bArr;
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.f0 = -1L;
            D0();
            c C = c.C(this.currentAccount);
            if (C.L() && !c.b(C.x(), this.h) && this.f != null && TextUtils.isEmpty(this.n)) {
                return;
            }
            String str = this.h;
            String str2 = this.h0;
            if (this.i0) {
                bArr = n0();
            } else {
                bArr = null;
            }
            C.l(str, 0L, str2, bArr, new zwc(this, (byte) 1));
        }
    }

    public final void t0() {
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        int i;
        int i2;
        int L;
        boolean z3;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            if (this.k0 - this.j0 > hm.L(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = nd6.M0(2131742824, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            g52 g52Var = new g52(this, parentActivity);
            g52Var.setTextSize(1, 18.0f);
            asb.X(g52Var, brb.j5, getResourceProvider());
            asb.D(g52Var, brb.t5, getResourceProvider());
            g52Var.setHint(nd6.M0(2131742788, null));
            g52Var.setText(this.h0);
            g52Var.setSelection(g52Var.length());
            g52Var.setInputType(147457);
            g52Var.setMaxLines(5);
            g52Var.setImeOptions(6);
            asb.F(g52Var, brb.k6, brb.l6, brb.p7, getResourceProvider());
            g52Var.setBackground(null);
            g52Var.setPadding(0, hm.L(10.0f), hm.L(48.0f), hm.L(10.0f));
            ai2 ai2Var = new ai2(1, getResourceProvider(), parentActivity);
            int i3 = brb.i6;
            hg0 f0 = brb.f0(brb.v0(i3, this.resourceProvider), 7, hm.L(12.0f));
            wrb M = asb.M(i3);
            wqb wqbVar = this.resourceProvider;
            ai2Var.setBackground(f0);
            asb.j(ai2Var, f0, null, M, wqbVar);
            String M02 = nd6.M0(2131742695, null);
            if (this.i0 && n0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            ai2Var.e(M02, "", z2, false, false);
            ai2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ai2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (nd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            ai2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (nd6.a0) {
                i2 = hm.L(4.0f);
            } else {
                i2 = 0;
            }
            int L2 = hm.L(12.0f);
            if (nd6.a0) {
                L = 0;
            } else {
                L = hm.L(4.0f);
            }
            ai2Var.setPadding(i2, L2, L, hm.L(12.0f));
            if (n0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ai2Var.setEnabled(z3);
            ai2Var.setOnClickListener(new qe(ai2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(g52Var, dve.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(ai2Var, dve.t(-1, -2, 83, 8, 0, 8, 0));
            ieVar.H = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            ieVar.a = hm.L(292.0f);
            alertDialog$Builder.g(nd6.M0(2131752538, null), new xjc((byte) 3));
            alertDialog$Builder.j(nd6.M0(2131754479, null), new w68(this, g52Var, ai2Var, (byte) 24));
            ieVar.setOnShowListener(new ih(g52Var, (byte) 6));
            ieVar.setOnDismissListener(new pn8(this, (byte) 17));
            if (z) {
                ieVar.q(250L);
            } else {
                ieVar.show();
            }
            ieVar.k0 = false;
            View c = ieVar.c(-1);
            if ((c instanceof TextView) && !TextUtils.isEmpty(this.h0)) {
                g52Var.addTextChangedListener(new h52(g52Var, (TextView) c, (byte) 0));
            }
        }
    }

    public final void v0() {
        qm5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && b10.g(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof rxc) {
                    ((ActionBarLayout) parentLayout).c0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (bq1.m(2, fragmentStack) instanceof ytc) && ((e) bq1.m(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.s0 = (ytc) bq1.m(2, fragmentStack);
            } else {
                ytc ytcVar = new ytc();
                ytcVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, ytcVar)) {
                    this.s0 = ytcVar;
                }
            }
            finishFragment();
        }
    }

    public final void w0() {
        String m0;
        c61 c61Var = this.e0;
        if (c61Var.e0 && !c61Var.R) {
            c C = c.C(this.currentAccount);
            long l0 = l0();
            long z = C.z();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && l0 > 0) {
                long f = ye7.t1(this.currentAccount).m4.x0.f();
                byte[] bArr = null;
                if (l0 < f) {
                    if (this.l0) {
                        m0 = h0(f, j0());
                    } else {
                        m0 = m0(f);
                    }
                    this.F.setAmountText(m0);
                    this.I.setSelection(m0.length());
                    EditTextBoldCursor editTextBoldCursor = this.I;
                    int i = -this.p0;
                    this.p0 = i;
                    hm.A3(i, editTextBoldCursor, null);
                } else if (l0 > z) {
                    xx0.APP_ERROR.a();
                    n86 n86Var = this.R;
                    int i2 = -this.p0;
                    this.p0 = i2;
                    hm.A3(i2, n86Var, null);
                } else {
                    long j = this.f0;
                    if (j >= 0 && l0 + j > z) {
                        l0 -= j;
                    }
                    boolean z2 = false;
                    this.J = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.I;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.K);
                        this.fragmentView.requestFocus();
                        hm.t1(this.I);
                    }
                    this.e0.setLoading(true);
                    this.r0 = null;
                    if (this.f != null && TextUtils.isEmpty(this.n)) {
                        this.q0 = true;
                        TLRPC.User user = this.f;
                        long j2 = l0;
                        String str = this.h;
                        String str2 = this.h0;
                        if (this.i0) {
                            bArr = n0();
                        }
                        C.n0(user, str, j2, str2, bArr, null, null, new axc(this, (byte) 0), new axc(this, (byte) 1));
                        return;
                    }
                    String str3 = this.h0;
                    if (this.i0) {
                        bArr = n0();
                    }
                    if (bArr != null) {
                        z2 = true;
                    }
                    if (C.L()) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.peer = c.h(this.f, this.h, this.n);
                        wallettransaction.comment = str3;
                        wallettransaction.comment_encrypted = z2;
                        wallettransaction.date = getConnectionsManager().getCurrentTime();
                        wallettransaction.fee = Math.max(0L, this.f0);
                        wallettransaction.gasless = true;
                        wallettransaction.amount = l0;
                        hm.t1(this.I);
                        ytc.I0(getParentActivity(), getCurrentAccount(), wallettransaction, new bxc(this, C, l0, (byte) 0), new zwc(this, (byte) 3), n0(), null, getResourceProvider());
                        hm.d3(new xwc(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = l0;
                    C.l(this.h, j3, str3, bArr, new yc7(this, str3, z2, C, j3));
                }
            }
        }
    }

    public final void x0() {
        this.g0 = true;
    }

    public final void y0(float f) {
        int i;
        this.Y = f;
        this.U.setAlpha(f);
        ey0 ey0Var = this.U;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        ey0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.U.getLayoutParams()).topMargin = Math.round(hm.L(4.0f) * f);
        this.U.requestLayout();
    }

    public jxc(String str) {
        this(aec.t0, str);
    }

    public jxc(TLRPC.User user) {
        this.s = 0L;
        this.K = new xwc(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                jxc jxcVar = jxc.this;
                Runnable runnable = jxcVar.K;
                if (z && jxcVar.J && (editTextBoldCursor = jxcVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    jxcVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.C(this.currentAccount).k0(user, new zwc(this, (byte) 2));
    }

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
    }
}
