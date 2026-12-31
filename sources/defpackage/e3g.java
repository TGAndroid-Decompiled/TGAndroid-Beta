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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class e3g extends mgf implements ss7 {
    public int A0;
    public LinearLayout H;
    public d3g I;
    public ShapeDrawable J;
    public c77 K;
    public EditTextBoldCursor L;
    public boolean M;
    public final Runnable N;
    public final ViewTreeObserver.OnWindowFocusChangeListener O;
    public SpannableString P;
    public SpannableString Q;
    public xo R;
    public TextView S;
    public TextView T;
    public aa6 U;
    public TextView V;
    public SpannableString W;
    public ky0 X;
    public SpannableString Y;
    public boolean Z;
    public boolean a0;
    public float b0;
    public ValueAnimator c0;
    public LinearLayout d0;
    public mcd e;
    public ata e0;
    public s8d f;
    public float f0;
    public float g0;
    public String h;
    public k61 h0;
    public long i0;
    public boolean j0;
    public String k0;
    public boolean l0;
    public int m0;
    public String n;
    public int n0;
    public boolean o0;
    public boolean p0;
    public DecimalFormat q0;
    public boolean r;
    public DecimalFormat r0;
    public long s;
    public int s0;
    public boolean t0;
    public TL_wallet.walletTransaction u0;
    public wzf v0;
    public n2g w;
    public q3g w0;
    public h7 x;
    public wu1 x0;
    public FrameLayout y;
    public q0g y0;
    public int z0;

    public e3g(int i, String str) {
        this.s = 0L;
        this.N = new s2g(this, (byte) 0);
        this.O = new t2g(this, (byte) 0);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        z0();
        this.r = true;
        c.F(this.currentAccount).q0(new u2g(this, (byte) 0), str);
    }

    public static BigDecimal B0(String str) {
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

    public static void H0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    public static int l0(e3g e3gVar) {
        return e3gVar.currentAccount;
    }

    public static int p0(BigDecimal bigDecimal) {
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

    public static String t0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public final void A0() {
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        int i;
        int i2;
        int M;
        boolean z3;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            if (this.n0 - this.m0 > pm.M(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = rf6.M0(2131742612, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            h42 h42Var = new h42(this, parentActivity);
            h42Var.setTextSize(1, 18.0f);
            bwe.X(h42Var, ave.d5, getResourceProvider());
            bwe.D(h42Var, ave.n5, getResourceProvider());
            h42Var.setHint(rf6.M0(2131742575, null));
            h42Var.setText(this.k0);
            h42Var.setSelection(h42Var.length());
            h42Var.setInputType(147457);
            h42Var.setMaxLines(5);
            h42Var.setImeOptions(6);
            bwe.F(h42Var, ave.e6, ave.f6, ave.j7, getResourceProvider());
            h42Var.setBackground(null);
            h42Var.setPadding(0, pm.M(10.0f), pm.M(48.0f), pm.M(10.0f));
            bh2 bh2Var = new bh2(1, getResourceProvider(), parentActivity);
            int i3 = ave.c6;
            rq9 d0 = ave.d0(ave.u0(i3, this.resourceProvider), 7, pm.M(12.0f));
            xve M2 = bwe.M(i3);
            wue wueVar = this.resourceProvider;
            bh2Var.setBackground(d0);
            bwe.j(bh2Var, d0, null, M2, wueVar);
            String M02 = rf6.M0(2131742482, null);
            if (this.l0 && u0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            bh2Var.e(M02, "", z2, false, false);
            bh2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (rf6.a0) {
                i2 = pm.M(4.0f);
            } else {
                i2 = 0;
            }
            int M3 = pm.M(12.0f);
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(4.0f);
            }
            bh2Var.setPadding(i2, M3, M, pm.M(12.0f));
            if (u0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            bh2Var.setEnabled(z3);
            bh2Var.setOnClickListener(new dj(bh2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(h42Var, g2i.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(bh2Var, g2i.t(-1, -2, 83, 8, 0, 8, 0));
            bfVar.K = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            bfVar.a = pm.M(292.0f);
            alertDialog$Builder.g(rf6.M0(2131752532, null), new v8f((byte) 24));
            alertDialog$Builder.j(rf6.M0(2131754479, null), new da8(this, h42Var, bh2Var, (byte) 24));
            bfVar.setOnShowListener(new fi(h42Var, (byte) 5));
            bfVar.setOnDismissListener(new of8(this, (byte) 19));
            if (z) {
                bfVar.r(250L);
            } else {
                bfVar.show();
            }
            bfVar.n0 = false;
            View d = bfVar.d(-1);
            if ((d instanceof TextView) && !TextUtils.isEmpty(this.k0)) {
                h42Var.addTextChangedListener(new i42(h42Var, (TextView) d, (byte) 0));
            }
        }
    }

    public final void C0() {
        fo5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && c50.g(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof m3g) {
                    ((ActionBarLayout) parentLayout).c0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (vp1.n(2, fragmentStack) instanceof wzf) && ((e) vp1.n(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.v0 = (wzf) vp1.n(2, fragmentStack);
            } else {
                wzf wzfVar = new wzf();
                wzfVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, wzfVar)) {
                    this.v0 = wzfVar;
                }
            }
            finishFragment();
        }
    }

    public final void D0() {
        String t0;
        k61 k61Var = this.h0;
        if (k61Var.h0 && !k61Var.U) {
            c F = c.F(this.currentAccount);
            long s0 = s0();
            long C = F.C();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && s0 > 0) {
                long f = gg7.w1(this.currentAccount).r4.F0.f();
                byte[] bArr = null;
                if (s0 < f) {
                    if (this.o0) {
                        t0 = o0(f, q0());
                    } else {
                        t0 = t0(f);
                    }
                    this.I.setAmountText(t0);
                    this.L.setSelection(t0.length());
                    EditTextBoldCursor editTextBoldCursor = this.L;
                    int i = -this.s0;
                    this.s0 = i;
                    pm.F3(i, editTextBoldCursor, null);
                } else if (s0 > C) {
                    dy0.APP_ERROR.a();
                    aa6 aa6Var = this.U;
                    int i2 = -this.s0;
                    this.s0 = i2;
                    pm.F3(i2, aa6Var, null);
                } else {
                    long j = this.i0;
                    if (j >= 0 && s0 + j > C) {
                        s0 -= j;
                    }
                    boolean z = false;
                    this.M = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.L;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.N);
                        this.fragmentView.requestFocus();
                        pm.x1(this.L);
                    }
                    this.h0.setLoading(true);
                    this.u0 = null;
                    if (this.f != null && TextUtils.isEmpty(this.n)) {
                        this.t0 = true;
                        s8d s8dVar = this.f;
                        long j2 = s0;
                        String str = this.h;
                        String str2 = this.k0;
                        if (this.l0) {
                            bArr = u0();
                        }
                        F.u0(s8dVar, str, j2, str2, bArr, null, null, new v2g(this, (byte) 0), new v2g(this, (byte) 1));
                        return;
                    }
                    String str3 = this.k0;
                    if (this.l0) {
                        bArr = u0();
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
                        wallettransaction.fee = Math.max(0L, this.i0);
                        wallettransaction.gasless = true;
                        wallettransaction.amount = s0;
                        pm.x1(this.L);
                        wzf.V0(getParentActivity(), getCurrentAccount(), wallettransaction, new w2g(this, F, s0, (byte) 0), new u2g(this, (byte) 3), u0(), null, getResourceProvider());
                        pm.i3(new s2g(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = s0;
                    F.n(this.h, j3, str3, bArr, new de7(this, str3, z, F, j3));
                }
            }
        }
    }

    public final void E0() {
        this.j0 = true;
    }

    public final void F0(float f) {
        int i;
        this.b0 = f;
        this.X.setAlpha(f);
        ky0 ky0Var = this.X;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        ky0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.X.getLayoutParams()).topMargin = Math.round(pm.M(4.0f) * f);
        this.X.requestLayout();
    }

    public final void I0(String str) {
        this.n = str;
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setTitle(rf6.M0(2131742401, null));
        }
    }

    public final void J0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) rf6.M0(2131742489, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) rf6.M0(2131742543, null));
            spannableStringBuilder.append((CharSequence) " >");
            fn2 fn2Var = new fn2(2131232728, 0);
            float O = pm.O(0.66f);
            fn2Var.r = 0.0f;
            fn2Var.s = O;
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new g41(this, (byte) 15), length, spannableStringBuilder.length(), 33);
            this.U.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = this.U.animate();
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

    public final void K0() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        CharSequence V;
        String t0;
        M0();
        if (this.L != null && this.h0 != null) {
            c F = c.F(this.currentAccount);
            long C = F.C();
            long s0 = s0();
            long f = gg7.w1(this.currentAccount).r4.F0.f();
            int i = (s0 > 0L ? 1 : (s0 == 0L ? 0 : -1));
            if (i > 0 && s0 < f) {
                if (this.o0) {
                    t0 = o0(f, q0());
                } else {
                    t0 = t0(f);
                }
                this.I.setAmountText(t0);
                this.L.setSelection(t0.length());
                EditTextBoldCursor editTextBoldCursor = this.L;
                int i2 = -this.s0;
                this.s0 = i2;
                pm.F3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && s0 <= C) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.L.getText()) && s0 > C) {
                z2 = true;
            } else {
                z2 = false;
            }
            J0(z2);
            long s02 = s0();
            DecimalFormat decimalFormat = this.q0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
                this.q0 = decimalFormat;
            }
            if (s02 > 0) {
                str = decimalFormat.format(BigDecimal.valueOf(s02, 9));
            } else {
                str = "";
            }
            k61 k61Var = this.h0;
            if (!this.r && !this.t0) {
                z3 = false;
            } else {
                z3 = true;
            }
            k61Var.setLoading(z3);
            k61 k61Var2 = this.h0;
            if (TextUtils.isEmpty(str)) {
                V = rf6.M0(2131742405, null);
            } else {
                V = rf6.V(null, null, 2131742406, c.z(str));
            }
            k61Var2.i(V, true, true);
            this.h0.setEnabled(z);
            L0();
            N0();
            boolean z4 = this.o0;
            xo xoVar = this.R;
            if (z4) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) this.Q).append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                if (this.r0 == null) {
                    DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                    this.r0 = decimalFormat2;
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                }
                spannableStringBuilder.append((CharSequence) this.r0.format(BigDecimal.valueOf(s0).movePointLeft(9)));
                H0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
                spannableStringBuilder.append((CharSequence) " ");
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) rf6.M0(2131749175, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                xoVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P));
                return;
            }
            xoVar.setText(r0(F, s0));
        }
    }

    public final void L0() {
        boolean z;
        boolean z2;
        float f;
        if (this.V != null) {
            c F = c.F(this.currentAccount);
            this.V.setText(rf6.V(null, null, 2131742592, c.z(c.v(F.C(), false))));
            boolean z3 = this.a0;
            EditTextBoldCursor editTextBoldCursor = this.L;
            if (editTextBoldCursor != null && !TextUtils.isEmpty(editTextBoldCursor.getText())) {
                z = true;
            } else {
                z = false;
            }
            this.a0 = z3 | z;
            if ((!F.Q() || c.b(F.A(), this.h)) && this.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long j = this.i0;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                ky0 ky0Var = this.X;
                if (i >= 0) {
                    ky0Var.setText(rf6.V(null, null, 2131742477, c.y(j, false)));
                } else {
                    ky0Var.setText(rf6.V(null, null, 2131742477, this.Y));
                }
            }
            if (this.Z == z2) {
                return;
            }
            this.Z = z2;
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.c0 = null;
            }
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!this.X.isAttachedToWindow()) {
                F0(f);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, f);
            this.c0 = ofFloat;
            ofFloat.setDuration(320L);
            this.c0.setInterpolator(t43.h);
            this.c0.addUpdateListener(new m1g(this, (byte) 3));
            this.c0.start();
        }
    }

    public final void M0() {
        final boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        if (this.H != null && this.S != null) {
            if (s0() <= 0 && this.T.getVisibility() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z != this.p0) {
                this.p0 = z;
                this.H.setVisibility(0);
                this.S.setVisibility(0);
                ViewPropertyAnimator animate = this.H.animate();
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
                    public final e3g b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        e3g e3gVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = e3gVar.H;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = e3gVar.S;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                ViewPropertyAnimator animate2 = this.S.animate();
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
                    public final e3g b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        e3g e3gVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = e3gVar.H;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = e3gVar.S;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(t43Var).start();
            }
        }
    }

    public final void N0() {
        this.I.d(c.F(this.currentAccount), this.o0);
    }

    public final void O0() {
        boolean z;
        float f = this.f0;
        float f2 = 1.0f - f;
        float max = Math.max(this.g0, Math.max(0.0f, Math.min(1.0f, f)));
        this.g0 = max;
        float f3 = 1.0f - max;
        d3g d3gVar = this.I;
        float f4 = this.f0;
        if (this.e0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        d3gVar.e(f4, max, z);
        this.I.setTranslationY((((this.x.getHeight() / 2.0f) - this.I.getTop()) - (this.I.getHeight() / 2.0f)) * f2);
        this.R.setAlpha(this.g0);
        this.R.setTranslationY(pm.M(16.0f) * f3);
        this.y.setAlpha(this.g0);
        this.y.setTranslationY(pm.M(16.0f) * f3);
        this.d0.setAlpha(this.g0);
        for (int i = 0; i < this.d0.getChildCount(); i++) {
            this.d0.getChildAt(i).setTranslationY(pm.M(24.0f) * f3);
        }
    }

    public final void P0() {
        n2g n2gVar = this.w;
        if (n2gVar != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n2gVar.getLayoutParams();
            int M = pm.M(5.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.w.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        BigDecimal stripTrailingZeros;
        View createView = super.createView(context);
        this.fragmentView = createView;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = ave.X5;
        bwe.h(i, getResourceProvider(), view);
        woa a = this.simpleActionBar.E().a(1, 2131231253);
        a.setContentDescription(rf6.M0(2131754834, null));
        a.e(2, 2131232059, rf6.M0(2131742543, null));
        a.e(3, 2131231791, rf6.M0(2131742612, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 9));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        n2g n2gVar = new n2g(this.resourceProvider, context, new s2g(this, (byte) 5), new s2g(this, (byte) 6));
        this.w = n2gVar;
        frameLayout.addView(n2gVar, g2i.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        P0();
        n2g n2gVar2 = this.w;
        if (n2gVar2 != null) {
            n2gVar2.a(this.f, this.h);
        }
        h7 h7Var = new h7(this, context);
        this.x = h7Var;
        h7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, g2i.e(-1, -2, 17));
        d3g d3gVar = new d3g(0, getResourceProvider(), context);
        this.I = d3gVar;
        if (d3gVar.getDiamondView().f == null) {
            this.g0 = 1.0f;
            this.f0 = 1.0f;
        }
        this.x.addView(this.I, g2i.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.I.getEditText();
        this.L = editText;
        editText.setFilters(new InputFilter[]{new b42(this, (byte) 3)});
        this.L.setImeOptions(33554438);
        this.L.setOnEditorActionListener(new lef(this, (byte) 3));
        this.L.addTextChangedListener(new yhb(this, (byte) 10));
        long j = this.s;
        if (j > 0) {
            d3g d3gVar2 = this.I;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            d3gVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.L;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.P = new SpannableString("⇅");
        fn2 fn2Var = new fn2(2131232855, 0);
        fn2Var.x = 0.72f;
        SpannableString spannableString = this.P;
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        this.Q = new SpannableString("G");
        fn2 fn2Var2 = new fn2(2131232859, 0);
        fn2Var2.d = false;
        SpannableString spannableString2 = this.Q;
        spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
        xo xoVar = new xo(context, false, true, true, true, true);
        this.R = xoVar;
        xoVar.c.m(0.35f, 320L, 3.5f, t43.h);
        this.R.setScaleProperty(0.25f);
        this.R.setText(r0(c.F(this.currentAccount), 0L));
        xo xoVar2 = this.R;
        int i2 = ave.t6;
        xve p = bwe.p(i, i2);
        bwe.m(xoVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.R.setTextSize(pm.M(14.0f));
        this.R.setTypeface(pm.r1("fonts/gram.ttf"));
        this.R.setGravity(17);
        this.R.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        this.R.setAllowCancel(true);
        int q1 = ave.q1(0.08f, getThemedColor(i2));
        xo xoVar3 = this.R;
        ShapeDrawable Z = ave.Z(pm.M(14.0f), q1);
        this.J = Z;
        xoVar3.setSizeableBackground(Z);
        this.x.addView(this.R, g2i.t(-2, 28, 49, 0, 8, 0, 0));
        u8i.a(this.R);
        this.R.setOnClickListener(new View.OnClickListener(this) {
            public final e3g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String t0;
                byte b = r2;
                e3g e3gVar = this.b;
                switch (b) {
                    case 0:
                        e3gVar.A0();
                        return;
                    case 1:
                        e3gVar.D0();
                        return;
                    case 2:
                        BigDecimal q0 = e3gVar.q0();
                        if (e3gVar.o0 || q0.signum() > 0) {
                            long s0 = e3gVar.s0();
                            e3gVar.o0 = !e3gVar.o0;
                            e3gVar.N0();
                            if (s0 <= 0) {
                                t0 = "";
                            } else if (e3gVar.o0) {
                                t0 = e3gVar.o0(s0, q0);
                            } else {
                                t0 = e3g.t0(s0);
                            }
                            e3gVar.I.setAmountText(t0);
                            e3gVar.L.setSelection(t0.length());
                            return;
                        }
                        return;
                    default:
                        e3gVar.w0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, g2i.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.H, g2i.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.S;
        int i3 = ave.xi;
        bwe.X(textView2, i3, getResourceProvider());
        bwe.R(this.S, ave.X(ave.q1(0.1f, getThemedColor(i3)), ave.q1(0.25f, getThemedColor(i3)), 14, 14), bwe.K(0.1f, i3), bwe.K(0.25f, i3), getResourceProvider());
        this.S.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        this.S.setGravity(17);
        this.S.setTypeface(pm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131742543, null));
        spannableStringBuilder.append((CharSequence) " >");
        fn2 fn2Var3 = new fn2(2131232728, 0);
        float O = pm.O(0.66f);
        fn2Var3.r = 0.0f;
        fn2Var3.s = O;
        spannableStringBuilder.setSpan(fn2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.S.setText(spannableStringBuilder);
        this.y.addView(this.S, g2i.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        u8i.a(this.S);
        this.S.setOnClickListener(new View.OnClickListener(this) {
            public final e3g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String t0;
                byte b = r2;
                e3g e3gVar = this.b;
                switch (b) {
                    case 0:
                        e3gVar.A0();
                        return;
                    case 1:
                        e3gVar.D0();
                        return;
                    case 2:
                        BigDecimal q0 = e3gVar.q0();
                        if (e3gVar.o0 || q0.signum() > 0) {
                            long s0 = e3gVar.s0();
                            e3gVar.o0 = !e3gVar.o0;
                            e3gVar.N0();
                            if (s0 <= 0) {
                                t0 = "";
                            } else if (e3gVar.o0) {
                                t0 = e3gVar.o0(s0, q0);
                            } else {
                                t0 = e3g.t0(s0);
                            }
                            e3gVar.I.setAmountText(t0);
                            e3gVar.L.setSelection(t0.length());
                            return;
                        }
                        return;
                    default:
                        e3gVar.w0();
                        return;
                }
            }
        });
        this.H.setVisibility(4);
        this.H.setAlpha(0.0f);
        this.H.setScaleX(0.8f);
        this.H.setScaleY(0.8f);
        this.S.setVisibility(0);
        this.S.setAlpha(1.0f);
        this.S.setScaleX(1.0f);
        this.S.setScaleY(1.0f);
        this.p0 = false;
        this.T = new TextView(context);
        c77 c77Var = new c77(0, true, false, null);
        c77Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = c77Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, pm.O(0.5f)));
        int i4 = ave.Tl;
        paint.setColor(getThemedColor(i4));
        c77Var.w = Integer.valueOf(getThemedColor(i4));
        this.T.setPadding(pm.M(15.0f), pm.M(7.0f), pm.M(19.0f), pm.M(8.0f));
        this.T.setBackground(c77Var);
        this.K = c77Var;
        this.T.setTextSize(1, 14.0f);
        bwe.X(this.T, i2, getResourceProvider());
        this.T.setTypeface(pm.o());
        this.T.setEllipsize(TextUtils.TruncateAt.END);
        this.T.setMaxLines(4);
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        TextView textView3 = this.T;
        if (isEmpty) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(this.k0);
            this.T.setVisibility(0);
        }
        this.H.addView(this.T, g2i.t(-2, -2, 49, 32, 12, 32, 0));
        this.T.setOnClickListener(new View.OnClickListener(this) {
            public final e3g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String t0;
                byte b = r2;
                e3g e3gVar = this.b;
                switch (b) {
                    case 0:
                        e3gVar.A0();
                        return;
                    case 1:
                        e3gVar.D0();
                        return;
                    case 2:
                        BigDecimal q0 = e3gVar.q0();
                        if (e3gVar.o0 || q0.signum() > 0) {
                            long s0 = e3gVar.s0();
                            e3gVar.o0 = !e3gVar.o0;
                            e3gVar.N0();
                            if (s0 <= 0) {
                                t0 = "";
                            } else if (e3gVar.o0) {
                                t0 = e3gVar.o0(s0, q0);
                            } else {
                                t0 = e3g.t0(s0);
                            }
                            e3gVar.I.setAmountText(t0);
                            e3gVar.L.setSelection(t0.length());
                            return;
                        }
                        return;
                    default:
                        e3gVar.w0();
                        return;
                }
            }
        });
        u8i.b(this.T, 0.02f, 1.2f);
        M0();
        aa6 aa6Var = new aa6(context, this.resourceProvider);
        this.U = aa6Var;
        bwe.X(aa6Var, ave.k7, getResourceProvider());
        bwe.G(this.U, i3, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setTypeface(pm.o());
        this.U.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        J0(false);
        this.H.addView(this.U, g2i.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.d0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        this.d0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.V = textView4;
        bwe.X(textView4, i2, getResourceProvider());
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.d0.addView(this.V, g2i.t(-1, -2, 55, 16, 0, 16, 0));
        this.W = new SpannableString(">");
        fn2 fn2Var4 = new fn2(2131232728, 0);
        fn2Var4.r = 0.0f;
        fn2Var4.s = pm.M(1.0f);
        SpannableString spannableString3 = this.W;
        spannableString3.setSpan(fn2Var4, 0, spannableString3.length(), 33);
        ky0 ky0Var = new ky0((byte) 11, context, this);
        this.X = ky0Var;
        bwe.X(ky0Var, i2, getResourceProvider());
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.X.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        this.X.setVisibility(8);
        this.d0.addView(this.X, g2i.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(rf6.M0(2131748415, null));
        this.Y = spannableString4;
        spannableString4.setSpan(new je6(pm.M(80.0f), this.X), 0, this.Y.length(), 33);
        k61 k61Var = new k61(getResourceProvider(), context, true);
        k61Var.setRoundRadius(24);
        this.h0 = k61Var;
        k61Var.setText(rf6.M0(2131742405, null));
        this.h0.setEnabled(false);
        this.h0.setOnClickListener(new View.OnClickListener(this) {
            public final e3g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String t0;
                byte b = r2;
                e3g e3gVar = this.b;
                switch (b) {
                    case 0:
                        e3gVar.A0();
                        return;
                    case 1:
                        e3gVar.D0();
                        return;
                    case 2:
                        BigDecimal q0 = e3gVar.q0();
                        if (e3gVar.o0 || q0.signum() > 0) {
                            long s0 = e3gVar.s0();
                            e3gVar.o0 = !e3gVar.o0;
                            e3gVar.N0();
                            if (s0 <= 0) {
                                t0 = "";
                            } else if (e3gVar.o0) {
                                t0 = e3gVar.o0(s0, q0);
                            } else {
                                t0 = e3g.t0(s0);
                            }
                            e3gVar.I.setAmountText(t0);
                            e3gVar.L.setSelection(t0.length());
                            return;
                        }
                        return;
                    default:
                        e3gVar.w0();
                        return;
                }
            }
        });
        this.d0.addView(this.h0, g2i.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.d0, g2i.e(-1, -2, 87));
        K0();
        O0();
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        hn0 l = u3h.l(i, 808661811, getResourceProvider());
        this.simpleActionBar.setButtonsGlassColorProvider(l);
        this.simpleActionBar.setMenuGlassColorProvider(l);
        baseSimpleGlass.p = new wh0(this, frameLayout, (byte) 11);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.i4) {
            L0();
            K0();
        }
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131742401, null);
    }

    @Override
    public final int getSimpleGlassBackgroundColorKey() {
        return ave.X5;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void m0() {
        try {
            ShapeDrawable shapeDrawable = this.J;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(ave.q1(0.08f, getThemedColor(ave.t6)));
                this.J.invalidateSelf();
                xo xoVar = this.R;
                if (xoVar != null) {
                    xoVar.invalidate();
                }
            }
            if (this.K != null) {
                int themedColor = getThemedColor(ave.Tl);
                this.K.c.setColor(themedColor);
                this.K.w = Integer.valueOf(themedColor);
                this.K.invalidateSelf();
                TextView textView = this.T;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void n0() {
        d3g d3gVar = this.I;
        if (d3gVar != null) {
            d3gVar.getDiamondView().l(null);
        }
        ata ataVar = this.e0;
        if (ataVar != null) {
            ataVar.d();
        }
        this.f0 = 1.0f;
        if (this.I != null) {
            O0();
        }
    }

    public final String o0(long j, BigDecimal bigDecimal) {
        int i;
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        mub v0 = v0();
        if (v0 != null) {
            i = v0.exp;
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
        int p0 = p0(bigDecimal);
        if (scale.scale() > p0) {
            scale = scale.setScale(p0, RoundingMode.DOWN);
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
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        d3g d3gVar;
        View view2;
        if (!z && this.x0 != null && (wallettransaction = this.u0) != null && wallettransaction.localMessageId != 0 && (d3gVar = this.I) != null) {
            b1g diamondView = d3gVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                q0g q0gVar = new q0g(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.x0, this.u0, runnable, null);
                this.y0 = q0gVar;
                return q0gVar.m;
            }
        }
        if (!z && this.v0 != null && this.u0 != null && this.I != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            q3g q3gVar = new q3g(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.v0, this.u0, runnable, null);
            this.w0 = q3gVar;
            return q3gVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.M = false;
        n0();
        q0g q0gVar = this.y0;
        if (q0gVar != null) {
            AnimatorSet animatorSet = q0gVar.m;
            if (!q0gVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    q0gVar.a(false);
                }
            }
            this.y0 = null;
        }
        q3g q3gVar = this.w0;
        if (q3gVar != null) {
            AnimatorSet animatorSet2 = q3gVar.m;
            if (!q3gVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    q3gVar.b();
                }
            }
            this.w0 = null;
        }
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.c0 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.N);
        }
        getNotificationCenter().n(this, ws7.i4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.m0 = i4;
        P0();
        if (this.d0 != null) {
            int max = Math.max(0, this.n0 - this.m0);
            this.d0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f) + this.m0);
            if (this.z0 != max) {
                this.d0.animate().cancel();
                this.d0.animate().translationY(-max).setDuration(320L).setInterpolator(t43.h).start();
                this.z0 = max;
            }
        }
    }

    @Override
    public final qbg onInsetsInternal(View view, qbg qbgVar) {
        this.n0 = qbgVar.a.f(8).d;
        return super.onInsetsInternal(view, qbgVar);
    }

    @Override
    public final void onPause() {
        n0();
        this.M = false;
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.N);
            this.fragmentView.requestFocus();
            pm.x1(this.L);
        }
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        z0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
            int themedColor = getThemedColor(ave.X5);
            LinearLayout linearLayout = this.d0;
            if (linearLayout != null && themedColor != this.A0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.A0 = themedColor;
                ((GradientDrawable) this.d0.getBackground()).setColors(new int[]{ave.q1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && this.M && (editTextBoldCursor = this.L) != null) {
            Runnable runnable = this.N;
            editTextBoldCursor.removeCallbacks(runnable);
            this.L.post(runnable);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        d3g d3gVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (d3gVar = this.I) != null && this.f0 < 1.0f) {
            d3gVar.getDiamondView().l(new s2g(this, (byte) 1));
        }
        if (z && !z2 && (editTextBoldCursor = this.L) != null) {
            Runnable runnable = this.N;
            editTextBoldCursor.removeCallbacks(runnable);
            if (this.s > 0) {
                EditTextBoldCursor editTextBoldCursor2 = this.L;
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
            }
            this.M = true;
            this.L.requestFocus();
            this.L.post(runnable);
        }
    }

    public final BigDecimal q0() {
        c F = c.F(this.currentAccount);
        F.h.f();
        double h = F.h.h();
        double d = gg7.w1(this.currentAccount).r4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    public final SpannableStringBuilder r0(c cVar, long j) {
        char c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        int length2 = spannableStringBuilder.length();
        mub v0 = v0();
        if (v0 != null && !TextUtils.isEmpty(v0.decimalSeparator)) {
            c = v0.decimalSeparator.charAt(0);
        } else {
            c = '.';
        }
        H0(spannableStringBuilder, length, length2, c);
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P);
    }

    public final long s0() {
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            BigDecimal B0 = B0(editTextBoldCursor.getText().toString());
            if (this.o0) {
                BigDecimal q0 = q0();
                if (q0.signum() <= 0) {
                    return 0L;
                }
                B0 = B0.divide(q0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
            }
            BigInteger bigInteger = B0.movePointRight(9).toBigInteger();
            if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
                return Long.MAX_VALUE;
            }
            return bigInteger.longValue();
        }
        return 0L;
    }

    public final byte[] u0() {
        mcd mcdVar = this.e;
        if (mcdVar == null || mcdVar.public_key == null) {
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
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final mub v0() {
        b53 b53Var = c.F(this.currentAccount).h;
        dqd f = b53Var.f();
        if (f == null) {
            return null;
        }
        ArrayList<mub> arrayList = f.rates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            mub mubVar = arrayList.get(i);
            i++;
            mub mubVar2 = mubVar;
            if (mubVar2 != null && TextUtils.equals(mubVar2.currency, b53Var.g())) {
                return mubVar2;
            }
        }
        return null;
    }

    public final void w0() {
        wzf.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void x0(mcd mcdVar) {
        this.r = false;
        this.e = mcdVar;
        if (mcdVar != null && mcdVar.user_id != 0) {
            this.f = gg7.w1(this.currentAccount).b2(Long.valueOf(mcdVar.user_id));
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
        K0();
        n2g n2gVar = this.w;
        if (n2gVar != null) {
            n2gVar.a(this.f, this.h);
        }
    }

    public final void y0(String str) {
        if (c.P(str)) {
            this.t0 = false;
            this.h0.setLoading(false);
        } else if (str != null) {
            this.t0 = false;
            this.h0.setLoading(false);
            j41.b0(this).g0(str, false);
        } else if (this.j0) {
            fo5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && c50.g(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof wu1) && eVar.getCurrentAccount() == this.currentAccount) {
                        wu1 wu1Var = (wu1) eVar;
                        if (wu1Var.a() == j && wu1Var.k4 == 0) {
                            this.x0 = wu1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.x0 == null) {
                    getNotificationCenter().k(ws7.u, Long.valueOf(j), Boolean.FALSE);
                    wu1 ra = wu1.ra(j);
                    ra.setCurrentAccount(this.currentAccount);
                    if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, ra)) {
                        finishFragment();
                        return;
                    }
                    this.x0 = ra;
                }
                finishFragment();
            }
        } else {
            C0();
        }
    }

    public final void z0() {
        byte[] bArr;
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.i0 = -1L;
            L0();
            c F = c.F(this.currentAccount);
            if (F.Q() && !c.b(F.A(), this.h) && this.f != null && TextUtils.isEmpty(this.n)) {
                return;
            }
            String str = this.h;
            String str2 = this.k0;
            if (this.l0) {
                bArr = u0();
            } else {
                bArr = null;
            }
            F.n(str, 0L, str2, bArr, new u2g(this, (byte) 1));
        }
    }

    public e3g(String str) {
        this(zhf.w0, str);
    }

    public e3g(s8d s8dVar) {
        this.s = 0L;
        this.N = new s2g(this, (byte) 0);
        this.O = new t2g(this, (byte) 0);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        this.f = s8dVar;
        this.h = null;
        this.r = true;
        c.F(this.currentAccount).p0(s8dVar, new u2g(this, (byte) 2));
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
    }
}
