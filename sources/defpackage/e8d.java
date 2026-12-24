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
public final class e8d extends lmc implements tw7 {
    public LinearLayout E;
    public d8d F;
    public ShapeDrawable G;
    public eb7 H;
    public EditTextBoldCursor I;
    public boolean J;
    public final Runnable K;
    public final ViewTreeObserver.OnWindowFocusChangeListener L;
    public SpannableString M;
    public SpannableString N;
    public jo O;
    public TextView P;
    public TextView Q;
    public ud6 R;
    public TextView S;
    public SpannableString T;
    public jy0 U;
    public SpannableString V;
    public boolean W;
    public boolean X;
    public float Y;
    public ValueAnimator Z;
    public LinearLayout a0;
    public l1b b0;
    public float c0;
    public float d0;
    public TL_wallet.walletUserAddress e;
    public l61 e0;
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
    public s4d s0;
    public q8d t0;
    public zv1 u0;
    public n5d v0;
    public l7d w;
    public int w0;
    public h7 x;
    public int x0;
    public FrameLayout y;

    public e8d(int i, String str) {
        this.s = 0L;
        this.K = new r7d(this, (byte) 0);
        this.L = new s7d(this, (byte) 0);
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        t0();
        this.r = true;
        c.F(this.currentAccount).p0(new t7d(this, (byte) 0), str);
    }

    public static void A0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    public static int e0(e8d e8dVar) {
        return e8dVar.currentAccount;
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

    public static BigDecimal v0(String str) {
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

    public final void B0(String str) {
        this.n = str;
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setTitle(wi6.M0(2131742466, null));
        }
    }

    public final void C0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) wi6.M0(2131742554, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) wi6.M0(2131742608, null));
            spannableStringBuilder.append((CharSequence) " >");
            gp2 gp2Var = new gp2(2131232727, 0);
            float O = bm.O(0.66f);
            gp2Var.r = 0.0f;
            gp2Var.s = O;
            spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new g41(this, (byte) 12), length, spannableStringBuilder.length(), 33);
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(a73.h).start();
    }

    public final void D0() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        CharSequence V;
        String m0;
        F0();
        if (this.I != null && this.e0 != null) {
            c F = c.F(this.currentAccount);
            long C = F.C();
            long l0 = l0();
            long f = pk7.u1(this.currentAccount).n4.D0.f();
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
                bm.E3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && l0 <= C) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.I.getText()) && l0 > C) {
                z2 = true;
            } else {
                z2 = false;
            }
            C0(z2);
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
            l61 l61Var = this.e0;
            if (!this.r && !this.q0) {
                z3 = false;
            } else {
                z3 = true;
            }
            l61Var.setLoading(z3);
            l61 l61Var2 = this.e0;
            if (TextUtils.isEmpty(str)) {
                V = wi6.M0(2131742470, null);
            } else {
                V = wi6.V(null, null, 2131742471, c.z(str));
            }
            l61Var2.i(V, true, true);
            this.e0.setEnabled(z);
            E0();
            G0();
            boolean z4 = this.l0;
            jo joVar = this.O;
            if (z4) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) this.N).append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                if (this.o0 == null) {
                    DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                    this.o0 = decimalFormat2;
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                }
                spannableStringBuilder.append((CharSequence) this.o0.format(BigDecimal.valueOf(l0).movePointLeft(9)));
                A0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
                spannableStringBuilder.append((CharSequence) " ");
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) wi6.M0(2131749205, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                joVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M));
                return;
            }
            joVar.setText(k0(F, l0));
        }
    }

    public final void E0() {
        boolean z;
        boolean z2;
        float f;
        if (this.S != null) {
            c F = c.F(this.currentAccount);
            this.S.setText(wi6.V(null, null, 2131742657, c.z(c.v(F.C(), false))));
            boolean z3 = this.X;
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !TextUtils.isEmpty(editTextBoldCursor.getText())) {
                z = true;
            } else {
                z = false;
            }
            this.X = z3 | z;
            if ((!F.Q() || c.b(F.A(), this.h)) && this.X) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long j = this.f0;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                jy0 jy0Var = this.U;
                if (i >= 0) {
                    jy0Var.setText(wi6.V(null, null, 2131742542, c.y(j, false)));
                } else {
                    jy0Var.setText(wi6.V(null, null, 2131742542, this.V));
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
                z0(f);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y, f);
            this.Z = ofFloat;
            ofFloat.setDuration(320L);
            this.Z.setInterpolator(a73.h);
            this.Z.addUpdateListener(new p7d(this, (byte) 0));
            this.Z.start();
        }
    }

    public final void F0() {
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
                    public final e8d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        e8d e8dVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = e8dVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = e8dVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                a73 a73Var = a73.h;
                duration.setInterpolator(a73Var).start();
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
                    public final e8d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        e8d e8dVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = e8dVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = e8dVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(a73Var).start();
            }
        }
    }

    public final void G0() {
        this.F.d(c.F(this.currentAccount), this.l0);
    }

    public final void H0() {
        boolean z;
        float f = this.c0;
        float f2 = 1.0f - f;
        float max = Math.max(this.d0, Math.max(0.0f, Math.min(1.0f, f)));
        this.d0 = max;
        float f3 = 1.0f - max;
        d8d d8dVar = this.F;
        float f4 = this.c0;
        if (this.b0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        d8dVar.e(f4, max, z);
        this.F.setTranslationY((((this.x.getHeight() / 2.0f) - this.F.getTop()) - (this.F.getHeight() / 2.0f)) * f2);
        this.O.setAlpha(this.d0);
        this.O.setTranslationY(bm.M(16.0f) * f3);
        this.y.setAlpha(this.d0);
        this.y.setTranslationY(bm.M(16.0f) * f3);
        this.a0.setAlpha(this.d0);
        for (int i = 0; i < this.a0.getChildCount(); i++) {
            this.a0.getChildAt(i).setTranslationY(bm.M(24.0f) * f3);
        }
    }

    public final void I0() {
        l7d l7dVar = this.w;
        if (l7dVar != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) l7dVar.getLayoutParams();
            int M = bm.M(5.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.w.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131742466, null);
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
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
        int i = p0c.X5;
        r1c.h(i, getResourceProvider(), view);
        kxa a = this.simpleActionBar.D().a(1, 2131231252);
        a.setContentDescription(wi6.M0(2131754834, null));
        a.e(2, 2131232058, wi6.M0(2131742608, null));
        a.e(3, 2131231790, wi6.M0(2131742677, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y7d(this, (byte) 0));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        l7d l7dVar = new l7d(this.resourceProvider, context, new r7d(this, (byte) 5), new r7d(this, (byte) 6));
        this.w = l7dVar;
        frameLayout.addView(l7dVar, o6f.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        I0();
        l7d l7dVar2 = this.w;
        if (l7dVar2 != null) {
            l7dVar2.a(this.h, this.f);
        }
        h7 h7Var = new h7(this, context);
        this.x = h7Var;
        h7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, o6f.e(-1, -2, 17));
        d8d d8dVar = new d8d(0, getResourceProvider(), context);
        this.F = d8dVar;
        if (d8dVar.getDiamondView().f == null) {
            this.d0 = 1.0f;
            this.c0 = 1.0f;
        }
        this.x.addView(this.F, o6f.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.F.getEditText();
        this.I = editText;
        editText.setFilters(new InputFilter[]{new f52(this, (byte) 3)});
        this.I.setImeOptions(33554438);
        this.I.setOnEditorActionListener(new hpc(this, (byte) 2));
        this.I.addTextChangedListener(new fn6(this, (byte) 28));
        long j = this.s;
        if (j > 0) {
            d8d d8dVar2 = this.F;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            d8dVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.I;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.M = new SpannableString("⇅");
        gp2 gp2Var = new gp2(2131232854, 0);
        gp2Var.x = 0.72f;
        SpannableString spannableString = this.M;
        spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
        this.N = new SpannableString("G");
        gp2 gp2Var2 = new gp2(2131232858, 0);
        gp2Var2.d = false;
        SpannableString spannableString2 = this.N;
        spannableString2.setSpan(gp2Var2, 0, spannableString2.length(), 33);
        jo joVar = new jo(context, false, true, true, true, true);
        this.O = joVar;
        joVar.c.m(0.35f, 320L, 3.5f, a73.h);
        this.O.setScaleProperty(0.25f);
        this.O.setText(k0(c.F(this.currentAccount), 0L));
        jo joVar2 = this.O;
        int i2 = p0c.t6;
        n1c p = r1c.p(i, i2);
        r1c.m(joVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.O.setTextSize(bm.M(14.0f));
        this.O.setTypeface(bm.r1("fonts/gram.ttf"));
        this.O.setGravity(17);
        this.O.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        this.O.setAllowCancel(true);
        int p1 = p0c.p1(0.08f, getThemedColor(i2));
        jo joVar3 = this.O;
        ShapeDrawable Z = p0c.Z(bm.M(14.0f), p1);
        this.G = Z;
        joVar3.setSizeableBackground(Z);
        this.x.addView(this.O, o6f.t(-2, 28, 49, 0, 8, 0, 0));
        cdf.a(this.O);
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final e8d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                e8d e8dVar = this.b;
                switch (b) {
                    case 0:
                        e8dVar.u0();
                        return;
                    case 1:
                        e8dVar.x0();
                        return;
                    case 2:
                        BigDecimal j0 = e8dVar.j0();
                        if (e8dVar.l0 || j0.signum() > 0) {
                            long l0 = e8dVar.l0();
                            e8dVar.l0 = !e8dVar.l0;
                            e8dVar.G0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (e8dVar.l0) {
                                m0 = e8dVar.h0(l0, j0);
                            } else {
                                m0 = e8d.m0(l0);
                            }
                            e8dVar.F.setAmountText(m0);
                            e8dVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        e8dVar.q0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, o6f.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.E, o6f.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.P;
        int i3 = p0c.xi;
        r1c.X(textView2, i3, getResourceProvider());
        r1c.R(this.P, p0c.X(p0c.p1(0.1f, getThemedColor(i3)), p0c.p1(0.25f, getThemedColor(i3)), 14, 14), r1c.K(0.1f, i3), r1c.K(0.25f, i3), getResourceProvider());
        this.P.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        this.P.setGravity(17);
        this.P.setTypeface(bm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131742608, null));
        spannableStringBuilder.append((CharSequence) " >");
        gp2 gp2Var3 = new gp2(2131232727, 0);
        float O = bm.O(0.66f);
        gp2Var3.r = 0.0f;
        gp2Var3.s = O;
        spannableStringBuilder.setSpan(gp2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.P.setText(spannableStringBuilder);
        this.y.addView(this.P, o6f.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        cdf.a(this.P);
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final e8d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                e8d e8dVar = this.b;
                switch (b) {
                    case 0:
                        e8dVar.u0();
                        return;
                    case 1:
                        e8dVar.x0();
                        return;
                    case 2:
                        BigDecimal j0 = e8dVar.j0();
                        if (e8dVar.l0 || j0.signum() > 0) {
                            long l0 = e8dVar.l0();
                            e8dVar.l0 = !e8dVar.l0;
                            e8dVar.G0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (e8dVar.l0) {
                                m0 = e8dVar.h0(l0, j0);
                            } else {
                                m0 = e8d.m0(l0);
                            }
                            e8dVar.F.setAmountText(m0);
                            e8dVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        e8dVar.q0();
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
        eb7 eb7Var = new eb7(0, true, false, null);
        eb7Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = eb7Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, bm.O(0.5f)));
        int i4 = p0c.Tl;
        paint.setColor(getThemedColor(i4));
        eb7Var.w = Integer.valueOf(getThemedColor(i4));
        this.Q.setPadding(bm.M(15.0f), bm.M(7.0f), bm.M(19.0f), bm.M(8.0f));
        this.Q.setBackground(eb7Var);
        this.H = eb7Var;
        this.Q.setTextSize(1, 14.0f);
        r1c.X(this.Q, i2, getResourceProvider());
        this.Q.setTypeface(bm.o());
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
        this.E.addView(this.Q, o6f.t(-2, -2, 49, 32, 12, 32, 0));
        this.Q.setOnClickListener(new View.OnClickListener(this) {
            public final e8d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                e8d e8dVar = this.b;
                switch (b) {
                    case 0:
                        e8dVar.u0();
                        return;
                    case 1:
                        e8dVar.x0();
                        return;
                    case 2:
                        BigDecimal j0 = e8dVar.j0();
                        if (e8dVar.l0 || j0.signum() > 0) {
                            long l0 = e8dVar.l0();
                            e8dVar.l0 = !e8dVar.l0;
                            e8dVar.G0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (e8dVar.l0) {
                                m0 = e8dVar.h0(l0, j0);
                            } else {
                                m0 = e8d.m0(l0);
                            }
                            e8dVar.F.setAmountText(m0);
                            e8dVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        e8dVar.q0();
                        return;
                }
            }
        });
        cdf.b(this.Q, 0.02f, 1.2f);
        F0();
        ud6 ud6Var = new ud6(context, this.resourceProvider);
        this.R = ud6Var;
        r1c.X(ud6Var, p0c.k7, getResourceProvider());
        r1c.G(this.R, i3, getResourceProvider());
        this.R.setTextSize(1, 14.0f);
        this.R.setGravity(17);
        this.R.setTypeface(bm.o());
        this.R.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        C0(false);
        this.E.addView(this.R, o6f.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.a0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        this.a0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.S = textView4;
        r1c.X(textView4, i2, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setGravity(17);
        this.a0.addView(this.S, o6f.t(-1, -2, 55, 16, 0, 16, 0));
        this.T = new SpannableString(">");
        gp2 gp2Var4 = new gp2(2131232727, 0);
        gp2Var4.r = 0.0f;
        gp2Var4.s = bm.M(1.0f);
        SpannableString spannableString3 = this.T;
        spannableString3.setSpan(gp2Var4, 0, spannableString3.length(), 33);
        jy0 jy0Var = new jy0((byte) 11, context, this);
        this.U = jy0Var;
        r1c.X(jy0Var, i2, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        this.U.setVisibility(8);
        this.a0.addView(this.U, o6f.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(wi6.M0(2131748448, null));
        this.V = spannableString4;
        spannableString4.setSpan(new fi6(bm.M(80.0f), this.U), 0, this.V.length(), 33);
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.e0 = l61Var;
        l61Var.setText(wi6.M0(2131742470, null));
        this.e0.setEnabled(false);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final e8d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                e8d e8dVar = this.b;
                switch (b) {
                    case 0:
                        e8dVar.u0();
                        return;
                    case 1:
                        e8dVar.x0();
                        return;
                    case 2:
                        BigDecimal j0 = e8dVar.j0();
                        if (e8dVar.l0 || j0.signum() > 0) {
                            long l0 = e8dVar.l0();
                            e8dVar.l0 = !e8dVar.l0;
                            e8dVar.G0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (e8dVar.l0) {
                                m0 = e8dVar.h0(l0, j0);
                            } else {
                                m0 = e8d.m0(l0);
                            }
                            e8dVar.F.setAmountText(m0);
                            e8dVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        e8dVar.q0();
                        return;
                }
            }
        });
        this.a0.addView(this.e0, o6f.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.a0, o6f.e(-1, -2, 87));
        D0();
        H0();
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        vm0 l = v7e.l(i, 808661811, getResourceProvider());
        this.simpleActionBar.setButtonsGlassColorProvider(l);
        this.simpleActionBar.setMenuGlassColorProvider(l);
        baseSimpleGlass.p = new nh0(this, frameLayout, (byte) 11);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.h4) {
            E0();
            D0();
        }
    }

    public final void f0() {
        try {
            ShapeDrawable shapeDrawable = this.G;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(p0c.p1(0.08f, getThemedColor(p0c.t6)));
                this.G.invalidateSelf();
                jo joVar = this.O;
                if (joVar != null) {
                    joVar.invalidate();
                }
            }
            if (this.H != null) {
                int themedColor = getThemedColor(p0c.Tl);
                this.H.c.setColor(themedColor);
                this.H.w = Integer.valueOf(themedColor);
                this.H.invalidateSelf();
                TextView textView = this.Q;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void g0() {
        d8d d8dVar = this.F;
        if (d8dVar != null) {
            d8dVar.getDiamondView().l(null);
        }
        l1b l1bVar = this.b0;
        if (l1bVar != null) {
            l1bVar.d();
        }
        this.c0 = 1.0f;
        if (this.F != null) {
            H0();
        }
    }

    @Override
    public final int getSimpleGlassBackgroundColorKey() {
        return p0c.X5;
    }

    public final String h0(long j, BigDecimal bigDecimal) {
        int i;
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        TL_wallet.currencyRate p0 = p0();
        if (p0 != null) {
            i = p0.exp;
        } else if (TextUtils.equals(c.F(this.currentAccount).h.g(), "USD")) {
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
        c F = c.F(this.currentAccount);
        F.h.f();
        double h = F.h.h();
        double d = pk7.u1(this.currentAccount).n4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    public final SpannableStringBuilder k0(c cVar, long j) {
        char c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        int length2 = spannableStringBuilder.length();
        TL_wallet.currencyRate p0 = p0();
        if (p0 != null && !TextUtils.isEmpty(p0.decimalSeparator)) {
            c = p0.decimalSeparator.charAt(0);
        } else {
            c = '.';
        }
        A0(spannableStringBuilder, length, length2, c);
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M);
    }

    public final long l0() {
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            BigDecimal v0 = v0(editTextBoldCursor.getText().toString());
            if (this.l0) {
                BigDecimal j0 = j0();
                if (j0.signum() <= 0) {
                    return 0L;
                }
                v0 = v0.divide(j0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
            }
            BigInteger bigInteger = v0.movePointRight(9).toBigInteger();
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

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        d8d d8dVar;
        View view2;
        if (!z && this.u0 != null && (wallettransaction = this.r0) != null && wallettransaction.localMessageId != 0 && (d8dVar = this.F) != null) {
            y5d diamondView = d8dVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                n5d n5dVar = new n5d(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.u0, this.r0, runnable, null);
                this.v0 = n5dVar;
                return n5dVar.m;
            }
        }
        if (!z && this.s0 != null && this.r0 != null && this.F != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            q8d q8dVar = new q8d(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.s0, this.r0, runnable, null);
            this.t0 = q8dVar;
            return q8dVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.h4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.J = false;
        g0();
        n5d n5dVar = this.v0;
        if (n5dVar != null) {
            AnimatorSet animatorSet = n5dVar.m;
            if (!n5dVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    n5dVar.a(false);
                }
            }
            this.v0 = null;
        }
        q8d q8dVar = this.t0;
        if (q8dVar != null) {
            AnimatorSet animatorSet2 = q8dVar.m;
            if (!q8dVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    q8dVar.b();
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
        getNotificationCenter().n(this, xw7.h4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.j0 = i4;
        I0();
        if (this.a0 != null) {
            int max = Math.max(0, this.k0 - this.j0);
            this.a0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f) + this.j0);
            if (this.w0 != max) {
                this.a0.animate().cancel();
                this.a0.animate().translationY(-max).setDuration(320L).setInterpolator(a73.h).start();
                this.w0 = max;
            }
        }
    }

    @Override
    public final bhd onInsetsInternal(View view, bhd bhdVar) {
        this.k0 = bhdVar.a.f(8).d;
        return super.onInsetsInternal(view, bhdVar);
    }

    @Override
    public final void onPause() {
        g0();
        this.J = false;
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
            this.fragmentView.requestFocus();
            bm.x1(this.I);
        }
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        t0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
            int themedColor = getThemedColor(p0c.X5);
            LinearLayout linearLayout = this.a0;
            if (linearLayout != null && themedColor != this.x0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.x0 = themedColor;
                ((GradientDrawable) this.a0.getBackground()).setColors(new int[]{p0c.p1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
        d8d d8dVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (d8dVar = this.F) != null && this.c0 < 1.0f) {
            d8dVar.getDiamondView().l(new r7d(this, (byte) 1));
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

    public final TL_wallet.currencyRate p0() {
        i73 i73Var = c.F(this.currentAccount).h;
        TL_wallet.currencyRates f = i73Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, i73Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public final void q0() {
        s4d.P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void r0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = pk7.u1(this.currentAccount).Z1(Long.valueOf(walletuseraddress.user_id));
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.g3.O(true);
        }
        D0();
        l7d l7dVar = this.w;
        if (l7dVar != null) {
            l7dVar.a(this.h, this.f);
        }
    }

    public final void s0(String str) {
        if (c.P(str)) {
            this.q0 = false;
            this.e0.setLoading(false);
        } else if (str != null) {
            this.q0 = false;
            this.e0.setLoading(false);
            j41.b0(this).f0(str, false);
        } else if (this.g0) {
            tr5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && o40.h(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof zv1) && eVar.getCurrentAccount() == this.currentAccount) {
                        zv1 zv1Var = (zv1) eVar;
                        if (zv1Var.a() == j && zv1Var.h4 == 0) {
                            this.u0 = zv1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).b0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.u0 == null) {
                    getNotificationCenter().k(xw7.u, Long.valueOf(j), Boolean.FALSE);
                    zv1 fa = zv1.fa(j);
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
            w0();
        }
    }

    public final void t0() {
        byte[] bArr;
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.f0 = -1L;
            E0();
            c F = c.F(this.currentAccount);
            if (F.Q() && !c.b(F.A(), this.h) && this.f != null && TextUtils.isEmpty(this.n)) {
                return;
            }
            String str = this.h;
            String str2 = this.h0;
            if (this.i0) {
                bArr = n0();
            } else {
                bArr = null;
            }
            F.n(str, 0L, str2, bArr, new t7d(this, (byte) 1));
        }
    }

    public final void u0() {
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        int i;
        int i2;
        int M;
        boolean z3;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            if (this.k0 - this.j0 > bm.M(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = wi6.M0(2131742677, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            m52 m52Var = new m52(this, parentActivity);
            m52Var.setTextSize(1, 18.0f);
            r1c.X(m52Var, p0c.d5, getResourceProvider());
            r1c.D(m52Var, p0c.n5, getResourceProvider());
            m52Var.setHint(wi6.M0(2131742640, null));
            m52Var.setText(this.h0);
            m52Var.setSelection(m52Var.length());
            m52Var.setInputType(147457);
            m52Var.setMaxLines(5);
            m52Var.setImeOptions(6);
            r1c.F(m52Var, p0c.e6, p0c.f6, p0c.j7, getResourceProvider());
            m52Var.setBackground(null);
            m52Var.setPadding(0, bm.M(10.0f), bm.M(48.0f), bm.M(10.0f));
            dj2 dj2Var = new dj2(1, getResourceProvider(), parentActivity);
            int i3 = p0c.c6;
            tx9 d0 = p0c.d0(p0c.u0(i3, this.resourceProvider), 7, bm.M(12.0f));
            n1c M2 = r1c.M(i3);
            k0c k0cVar = this.resourceProvider;
            dj2Var.setBackground(d0);
            r1c.j(dj2Var, d0, null, M2, k0cVar);
            String M02 = wi6.M0(2131742547, null);
            if (this.i0 && n0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            dj2Var.e(M02, "", z2, false, false);
            dj2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (wi6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (wi6.a0) {
                i2 = bm.M(4.0f);
            } else {
                i2 = 0;
            }
            int M3 = bm.M(12.0f);
            if (wi6.a0) {
                M = 0;
            } else {
                M = bm.M(4.0f);
            }
            dj2Var.setPadding(i2, M3, M, bm.M(12.0f));
            if (n0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            dj2Var.setEnabled(z3);
            dj2Var.setOnClickListener(new le(dj2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(m52Var, o6f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(dj2Var, o6f.t(-1, -2, 83, 8, 0, 8, 0));
            deVar.H = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            deVar.a = bm.M(292.0f);
            alertDialog$Builder.g(wi6.M0(2131752564, null), new xhc((byte) 17));
            alertDialog$Builder.j(wi6.M0(2131754479, null), new ve8(this, m52Var, dj2Var, (byte) 24));
            deVar.setOnShowListener(new ch(m52Var, (byte) 5));
            deVar.setOnDismissListener(new qk8(this, (byte) 19));
            if (z) {
                deVar.r(250L);
            } else {
                deVar.show();
            }
            deVar.k0 = false;
            View d = deVar.d(-1);
            if ((d instanceof TextView) && !TextUtils.isEmpty(this.h0)) {
                m52Var.addTextChangedListener(new n52(m52Var, (TextView) d, (byte) 0));
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        tr5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && o40.h(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof m8d) {
                    ((ActionBarLayout) parentLayout).b0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (xr1.p(2, fragmentStack) instanceof s4d) && ((e) xr1.p(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.s0 = (s4d) xr1.p(2, fragmentStack);
            } else {
                s4d s4dVar = new s4d();
                s4dVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, s4dVar)) {
                    this.s0 = s4dVar;
                }
            }
            finishFragment();
        }
    }

    public final void x0() {
        String m0;
        l61 l61Var = this.e0;
        if (l61Var.e0 && !l61Var.R) {
            c F = c.F(this.currentAccount);
            long l0 = l0();
            long C = F.C();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && l0 > 0) {
                long f = pk7.u1(this.currentAccount).n4.D0.f();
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
                    bm.E3(i, editTextBoldCursor, null);
                } else if (l0 > C) {
                    cy0.APP_ERROR.a();
                    ud6 ud6Var = this.R;
                    int i2 = -this.p0;
                    this.p0 = i2;
                    bm.E3(i2, ud6Var, null);
                } else {
                    long j = this.f0;
                    if (j >= 0 && l0 + j > C) {
                        l0 -= j;
                    }
                    boolean z = false;
                    this.J = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.I;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.K);
                        this.fragmentView.requestFocus();
                        bm.x1(this.I);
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
                        F.u0(user, str, j2, str2, bArr, null, null, new u7d(this, (byte) 0), new u7d(this, (byte) 1));
                        return;
                    }
                    String str3 = this.h0;
                    if (this.i0) {
                        bArr = n0();
                    }
                    if (bArr != null) {
                        z = true;
                    }
                    if (F.Q()) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.peer = c.i(this.f, this.h, this.n);
                        wallettransaction.comment = str3;
                        wallettransaction.comment_encrypted = z;
                        wallettransaction.date = getConnectionsManager().getCurrentTime();
                        wallettransaction.fee = Math.max(0L, this.f0);
                        wallettransaction.gasless = true;
                        wallettransaction.amount = l0;
                        bm.x1(this.I);
                        s4d.M0(getParentActivity(), getCurrentAccount(), wallettransaction, new v7d(this, F, l0, (byte) 0), new t7d(this, (byte) 3), n0(), null, getResourceProvider());
                        bm.h3(new r7d(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = l0;
                    F.n(this.h, j3, str3, bArr, new pi7(this, str3, z, F, j3));
                }
            }
        }
    }

    public final void y0() {
        this.g0 = true;
    }

    public final void z0(float f) {
        int i;
        this.Y = f;
        this.U.setAlpha(f);
        jy0 jy0Var = this.U;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        jy0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.U.getLayoutParams()).topMargin = Math.round(bm.M(4.0f) * f);
        this.U.requestLayout();
    }

    public e8d(String str) {
        this(znc.t0, str);
    }

    public e8d(TLRPC.User user) {
        this.s = 0L;
        this.K = new r7d(this, (byte) 0);
        this.L = new s7d(this, (byte) 0);
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.F(this.currentAccount).q0(user, new t7d(this, (byte) 2));
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
    }
}
