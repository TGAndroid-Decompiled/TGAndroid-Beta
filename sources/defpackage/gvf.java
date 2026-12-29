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
public final class gvf extends i8f implements ax7 {
    public int A0;
    public LinearLayout H;
    public fvf I;
    public ShapeDrawable J;
    public db7 K;
    public EditTextBoldCursor L;
    public boolean M;
    public final Runnable N;
    public final ViewTreeObserver.OnWindowFocusChangeListener O;
    public SpannableString P;
    public SpannableString Q;
    public vo R;
    public TextView S;
    public TextView T;
    public od6 U;
    public TextView V;
    public SpannableString W;
    public vy0 X;
    public SpannableString Y;
    public boolean Z;
    public boolean a0;
    public float b0;
    public ValueAnimator c0;
    public LinearLayout d0;
    public x4d e;
    public sza e0;
    public k2d f;
    public float f0;
    public float g0;
    public String h;
    public w61 h0;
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
    public wrf v0;
    public puf w;
    public tvf w0;
    public f7 x;
    public yv1 x0;
    public FrameLayout y;
    public qsf y0;
    public int z0;

    public gvf(int i, String str) {
        this.s = 0L;
        this.N = new uuf(this, (byte) 0);
        this.O = new vuf(this, (byte) 0);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        A0();
        this.r = true;
        c.F(this.currentAccount).q0(new wuf(this, (byte) 0), str);
    }

    public static BigDecimal C0(String str) {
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

    public static int m0(gvf gvfVar) {
        return gvfVar.currentAccount;
    }

    public static int q0(BigDecimal bigDecimal) {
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

    public static String u0(long j) {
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
                bArr = v0();
            } else {
                bArr = null;
            }
            F.n(str, 0L, str2, bArr, new wuf(this, (byte) 1));
        }
    }

    public final void B0() {
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        int i;
        int i2;
        int M;
        boolean z3;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            if (this.n0 - this.m0 > nm.M(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = fj6.M0(2131742614, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            l52 l52Var = new l52(this, parentActivity);
            l52Var.setTextSize(1, 18.0f);
            ane.X(l52Var, yle.d5, getResourceProvider());
            ane.D(l52Var, yle.n5, getResourceProvider());
            l52Var.setHint(fj6.M0(2131742577, null));
            l52Var.setText(this.k0);
            l52Var.setSelection(l52Var.length());
            l52Var.setInputType(147457);
            l52Var.setMaxLines(5);
            l52Var.setImeOptions(6);
            ane.F(l52Var, yle.e6, yle.f6, yle.j7, getResourceProvider());
            l52Var.setBackground(null);
            l52Var.setPadding(0, nm.M(10.0f), nm.M(48.0f), nm.M(10.0f));
            oi2 oi2Var = new oi2(1, getResourceProvider(), parentActivity);
            int i3 = yle.c6;
            qw9 d0 = yle.d0(yle.u0(i3, this.resourceProvider), 7, nm.M(12.0f));
            wme M2 = ane.M(i3);
            ule uleVar = this.resourceProvider;
            oi2Var.setBackground(d0);
            ane.j(oi2Var, d0, null, M2, uleVar);
            String M02 = fj6.M0(2131742484, null);
            if (this.l0 && v0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            oi2Var.e(M02, "", z2, false, false);
            oi2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oi2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            oi2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (fj6.a0) {
                i2 = nm.M(4.0f);
            } else {
                i2 = 0;
            }
            int M3 = nm.M(12.0f);
            if (fj6.a0) {
                M = 0;
            } else {
                M = nm.M(4.0f);
            }
            oi2Var.setPadding(i2, M3, M, nm.M(12.0f));
            if (v0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            oi2Var.setEnabled(z3);
            oi2Var.setOnClickListener(new aj(oi2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(l52Var, euh.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(oi2Var, euh.t(-1, -2, 83, 8, 0, 8, 0));
            zeVar.K = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            zeVar.a = nm.M(292.0f);
            alertDialog$Builder.g(fj6.M0(2131752532, null), new cze((byte) 26));
            alertDialog$Builder.j(fj6.M0(2131754479, null), new ue8(this, l52Var, oi2Var, (byte) 24));
            zeVar.setOnShowListener(new ci(l52Var, (byte) 5));
            zeVar.setOnDismissListener(new jk8(this, (byte) 19));
            if (z) {
                zeVar.r(250L);
            } else {
                zeVar.show();
            }
            zeVar.n0 = false;
            View d = zeVar.d(-1);
            if ((d instanceof TextView) && !TextUtils.isEmpty(this.k0)) {
                l52Var.addTextChangedListener(new m52(l52Var, (TextView) d, (byte) 0));
            }
        }
    }

    public final void D0() {
        lr5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && h50.g(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof pvf) {
                    ((ActionBarLayout) parentLayout).c0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (oq1.n(2, fragmentStack) instanceof wrf) && ((e) oq1.n(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.v0 = (wrf) oq1.n(2, fragmentStack);
            } else {
                wrf wrfVar = new wrf();
                wrfVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, wrfVar)) {
                    this.v0 = wrfVar;
                }
            }
            finishFragment();
        }
    }

    public final void E0() {
        String u0;
        w61 w61Var = this.h0;
        if (w61Var.h0 && !w61Var.U) {
            c F = c.F(this.currentAccount);
            long t0 = t0();
            long C = F.C();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && t0 > 0) {
                long f = mk7.w1(this.currentAccount).r4.F0.f();
                byte[] bArr = null;
                if (t0 < f) {
                    if (this.o0) {
                        u0 = p0(f, r0());
                    } else {
                        u0 = u0(f);
                    }
                    this.I.setAmountText(u0);
                    this.L.setSelection(u0.length());
                    EditTextBoldCursor editTextBoldCursor = this.L;
                    int i = -this.s0;
                    this.s0 = i;
                    nm.F3(i, editTextBoldCursor, null);
                } else if (t0 > C) {
                    oy0.APP_ERROR.a();
                    od6 od6Var = this.U;
                    int i2 = -this.s0;
                    this.s0 = i2;
                    nm.F3(i2, od6Var, null);
                } else {
                    long j = this.i0;
                    if (j >= 0 && t0 + j > C) {
                        t0 -= j;
                    }
                    boolean z = false;
                    this.M = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.L;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.N);
                        this.fragmentView.requestFocus();
                        nm.x1(this.L);
                    }
                    this.h0.setLoading(true);
                    this.u0 = null;
                    if (this.f != null && TextUtils.isEmpty(this.n)) {
                        this.t0 = true;
                        k2d k2dVar = this.f;
                        long j2 = t0;
                        String str = this.h;
                        String str2 = this.k0;
                        if (this.l0) {
                            bArr = v0();
                        }
                        F.u0(k2dVar, str, j2, str2, bArr, null, null, new xuf(this, (byte) 0), new xuf(this, (byte) 1));
                        return;
                    }
                    String str3 = this.k0;
                    if (this.l0) {
                        bArr = v0();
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
                        wallettransaction.amount = t0;
                        nm.x1(this.L);
                        wrf.V0(getParentActivity(), getCurrentAccount(), wallettransaction, new yuf(this, F, t0, (byte) 0), new wuf(this, (byte) 3), v0(), null, getResourceProvider());
                        nm.i3(new uuf(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = t0;
                    F.n(this.h, j3, str3, bArr, new mi7(this, str3, z, F, j3));
                }
            }
        }
    }

    public final void F0() {
        this.j0 = true;
    }

    public final void G0(float f) {
        int i;
        this.b0 = f;
        this.X.setAlpha(f);
        vy0 vy0Var = this.X;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        vy0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.X.getLayoutParams()).topMargin = Math.round(nm.M(4.0f) * f);
        this.X.requestLayout();
    }

    public final void I0(String str) {
        this.n = str;
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setTitle(fj6.M0(2131742403, null));
        }
    }

    public final void J0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131742491, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131742545, null));
            spannableStringBuilder.append((CharSequence) " >");
            to2 to2Var = new to2(2131232728, 0);
            float O = nm.O(0.66f);
            to2Var.r = 0.0f;
            to2Var.s = O;
            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new s41(this, (byte) 14), length, spannableStringBuilder.length(), 33);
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(i63.h).start();
    }

    public final void K0() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        CharSequence V;
        String u0;
        M0();
        if (this.L != null && this.h0 != null) {
            c F = c.F(this.currentAccount);
            long C = F.C();
            long t0 = t0();
            long f = mk7.w1(this.currentAccount).r4.F0.f();
            int i = (t0 > 0L ? 1 : (t0 == 0L ? 0 : -1));
            if (i > 0 && t0 < f) {
                if (this.o0) {
                    u0 = p0(f, r0());
                } else {
                    u0 = u0(f);
                }
                this.I.setAmountText(u0);
                this.L.setSelection(u0.length());
                EditTextBoldCursor editTextBoldCursor = this.L;
                int i2 = -this.s0;
                this.s0 = i2;
                nm.F3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && t0 <= C) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.L.getText()) && t0 > C) {
                z2 = true;
            } else {
                z2 = false;
            }
            J0(z2);
            long t02 = t0();
            DecimalFormat decimalFormat = this.q0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
                this.q0 = decimalFormat;
            }
            if (t02 > 0) {
                str = decimalFormat.format(BigDecimal.valueOf(t02, 9));
            } else {
                str = "";
            }
            w61 w61Var = this.h0;
            if (!this.r && !this.t0) {
                z3 = false;
            } else {
                z3 = true;
            }
            w61Var.setLoading(z3);
            w61 w61Var2 = this.h0;
            if (TextUtils.isEmpty(str)) {
                V = fj6.M0(2131742407, null);
            } else {
                V = fj6.V(null, null, 2131742408, c.z(str));
            }
            w61Var2.i(V, true, true);
            this.h0.setEnabled(z);
            L0();
            N0();
            boolean z4 = this.o0;
            vo voVar = this.R;
            if (z4) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) this.Q).append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                if (this.r0 == null) {
                    DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                    this.r0 = decimalFormat2;
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                }
                spannableStringBuilder.append((CharSequence) this.r0.format(BigDecimal.valueOf(t0).movePointLeft(9)));
                H0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
                spannableStringBuilder.append((CharSequence) " ");
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) fj6.M0(2131749175, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                voVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P));
                return;
            }
            voVar.setText(s0(F, t0));
        }
    }

    public final void L0() {
        boolean z;
        boolean z2;
        float f;
        if (this.V != null) {
            c F = c.F(this.currentAccount);
            this.V.setText(fj6.V(null, null, 2131742594, c.z(c.v(F.C(), false))));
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
                vy0 vy0Var = this.X;
                if (i >= 0) {
                    vy0Var.setText(fj6.V(null, null, 2131742479, c.y(j, false)));
                } else {
                    vy0Var.setText(fj6.V(null, null, 2131742479, this.Y));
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
                G0(f);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, f);
            this.c0 = ofFloat;
            ofFloat.setDuration(320L);
            this.c0.setInterpolator(i63.h);
            this.c0.addUpdateListener(new mtf(this, (byte) 3));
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
            if (t0() <= 0 && this.T.getVisibility() != 0) {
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
                    public final gvf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        gvf gvfVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = gvfVar.H;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = gvfVar.S;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                i63 i63Var = i63.h;
                duration.setInterpolator(i63Var).start();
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
                    public final gvf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        gvf gvfVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = gvfVar.H;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = gvfVar.S;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(i63Var).start();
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
        fvf fvfVar = this.I;
        float f4 = this.f0;
        if (this.e0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        fvfVar.e(f4, max, z);
        this.I.setTranslationY((((this.x.getHeight() / 2.0f) - this.I.getTop()) - (this.I.getHeight() / 2.0f)) * f2);
        this.R.setAlpha(this.g0);
        this.R.setTranslationY(nm.M(16.0f) * f3);
        this.y.setAlpha(this.g0);
        this.y.setTranslationY(nm.M(16.0f) * f3);
        this.d0.setAlpha(this.g0);
        for (int i = 0; i < this.d0.getChildCount(); i++) {
            this.d0.getChildAt(i).setTranslationY(nm.M(24.0f) * f3);
        }
    }

    public final void P0() {
        puf pufVar = this.w;
        if (pufVar != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pufVar.getLayoutParams();
            int M = nm.M(5.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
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
        int i = yle.X5;
        ane.h(i, getResourceProvider(), view);
        nva a = this.simpleActionBar.E().a(1, 2131231253);
        a.setContentDescription(fj6.M0(2131754834, null));
        a.e(2, 2131232059, fj6.M0(2131742545, null));
        a.e(3, 2131231791, fj6.M0(2131742614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new h8f(this, (byte) 5));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        puf pufVar = new puf(this.resourceProvider, context, new uuf(this, (byte) 5), new uuf(this, (byte) 6));
        this.w = pufVar;
        frameLayout.addView(pufVar, euh.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        P0();
        puf pufVar2 = this.w;
        if (pufVar2 != null) {
            pufVar2.a(this.f, this.h);
        }
        f7 f7Var = new f7(this, context);
        this.x = f7Var;
        f7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, euh.e(-1, -2, 17));
        fvf fvfVar = new fvf(0, getResourceProvider(), context);
        this.I = fvfVar;
        if (fvfVar.getDiamondView().f == null) {
            this.g0 = 1.0f;
            this.f0 = 1.0f;
        }
        this.x.addView(this.I, euh.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.I.getEditText();
        this.L = editText;
        editText.setFilters(new InputFilter[]{new f52(this, (byte) 3)});
        this.L.setImeOptions(33554438);
        this.L.setOnEditorActionListener(new g6f(this, (byte) 3));
        this.L.addTextChangedListener(new w5f(this, (byte) 5));
        long j = this.s;
        if (j > 0) {
            fvf fvfVar2 = this.I;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            fvfVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.L;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.P = new SpannableString("⇅");
        to2 to2Var = new to2(2131232855, 0);
        to2Var.x = 0.72f;
        SpannableString spannableString = this.P;
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        this.Q = new SpannableString("G");
        to2 to2Var2 = new to2(2131232859, 0);
        to2Var2.d = false;
        SpannableString spannableString2 = this.Q;
        spannableString2.setSpan(to2Var2, 0, spannableString2.length(), 33);
        vo voVar = new vo(context, false, true, true, true, true);
        this.R = voVar;
        voVar.c.m(0.35f, 320L, 3.5f, i63.h);
        this.R.setScaleProperty(0.25f);
        this.R.setText(s0(c.F(this.currentAccount), 0L));
        vo voVar2 = this.R;
        int i2 = yle.t6;
        wme p = ane.p(i, i2);
        ane.m(voVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.R.setTextSize(nm.M(14.0f));
        this.R.setTypeface(nm.r1("fonts/gram.ttf"));
        this.R.setGravity(17);
        this.R.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        this.R.setAllowCancel(true);
        int q1 = yle.q1(0.08f, getThemedColor(i2));
        vo voVar3 = this.R;
        ShapeDrawable Z = yle.Z(nm.M(14.0f), q1);
        this.J = Z;
        voVar3.setSizeableBackground(Z);
        this.x.addView(this.R, euh.t(-2, 28, 49, 0, 8, 0, 0));
        u0i.a(this.R);
        this.R.setOnClickListener(new View.OnClickListener(this) {
            public final gvf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String u0;
                byte b = r2;
                gvf gvfVar = this.b;
                switch (b) {
                    case 0:
                        gvfVar.B0();
                        return;
                    case 1:
                        gvfVar.E0();
                        return;
                    case 2:
                        BigDecimal r0 = gvfVar.r0();
                        if (gvfVar.o0 || r0.signum() > 0) {
                            long t0 = gvfVar.t0();
                            gvfVar.o0 = !gvfVar.o0;
                            gvfVar.N0();
                            if (t0 <= 0) {
                                u0 = "";
                            } else if (gvfVar.o0) {
                                u0 = gvfVar.p0(t0, r0);
                            } else {
                                u0 = gvf.u0(t0);
                            }
                            gvfVar.I.setAmountText(u0);
                            gvfVar.L.setSelection(u0.length());
                            return;
                        }
                        return;
                    default:
                        gvfVar.x0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, euh.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.H, euh.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.S;
        int i3 = yle.xi;
        ane.X(textView2, i3, getResourceProvider());
        ane.R(this.S, yle.X(yle.q1(0.1f, getThemedColor(i3)), yle.q1(0.25f, getThemedColor(i3)), 14, 14), ane.K(0.1f, i3), ane.K(0.25f, i3), getResourceProvider());
        this.S.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        this.S.setGravity(17);
        this.S.setTypeface(nm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131742545, null));
        spannableStringBuilder.append((CharSequence) " >");
        to2 to2Var3 = new to2(2131232728, 0);
        float O = nm.O(0.66f);
        to2Var3.r = 0.0f;
        to2Var3.s = O;
        spannableStringBuilder.setSpan(to2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.S.setText(spannableStringBuilder);
        this.y.addView(this.S, euh.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        u0i.a(this.S);
        this.S.setOnClickListener(new View.OnClickListener(this) {
            public final gvf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String u0;
                byte b = r2;
                gvf gvfVar = this.b;
                switch (b) {
                    case 0:
                        gvfVar.B0();
                        return;
                    case 1:
                        gvfVar.E0();
                        return;
                    case 2:
                        BigDecimal r0 = gvfVar.r0();
                        if (gvfVar.o0 || r0.signum() > 0) {
                            long t0 = gvfVar.t0();
                            gvfVar.o0 = !gvfVar.o0;
                            gvfVar.N0();
                            if (t0 <= 0) {
                                u0 = "";
                            } else if (gvfVar.o0) {
                                u0 = gvfVar.p0(t0, r0);
                            } else {
                                u0 = gvf.u0(t0);
                            }
                            gvfVar.I.setAmountText(u0);
                            gvfVar.L.setSelection(u0.length());
                            return;
                        }
                        return;
                    default:
                        gvfVar.x0();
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
        db7 db7Var = new db7(0, true, false, null);
        db7Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = db7Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, nm.O(0.5f)));
        int i4 = yle.Tl;
        paint.setColor(getThemedColor(i4));
        db7Var.w = Integer.valueOf(getThemedColor(i4));
        this.T.setPadding(nm.M(15.0f), nm.M(7.0f), nm.M(19.0f), nm.M(8.0f));
        this.T.setBackground(db7Var);
        this.K = db7Var;
        this.T.setTextSize(1, 14.0f);
        ane.X(this.T, i2, getResourceProvider());
        this.T.setTypeface(nm.o());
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
        this.H.addView(this.T, euh.t(-2, -2, 49, 32, 12, 32, 0));
        this.T.setOnClickListener(new View.OnClickListener(this) {
            public final gvf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String u0;
                byte b = r2;
                gvf gvfVar = this.b;
                switch (b) {
                    case 0:
                        gvfVar.B0();
                        return;
                    case 1:
                        gvfVar.E0();
                        return;
                    case 2:
                        BigDecimal r0 = gvfVar.r0();
                        if (gvfVar.o0 || r0.signum() > 0) {
                            long t0 = gvfVar.t0();
                            gvfVar.o0 = !gvfVar.o0;
                            gvfVar.N0();
                            if (t0 <= 0) {
                                u0 = "";
                            } else if (gvfVar.o0) {
                                u0 = gvfVar.p0(t0, r0);
                            } else {
                                u0 = gvf.u0(t0);
                            }
                            gvfVar.I.setAmountText(u0);
                            gvfVar.L.setSelection(u0.length());
                            return;
                        }
                        return;
                    default:
                        gvfVar.x0();
                        return;
                }
            }
        });
        u0i.b(this.T, 0.02f, 1.2f);
        M0();
        od6 od6Var = new od6(context, this.resourceProvider);
        this.U = od6Var;
        ane.X(od6Var, yle.k7, getResourceProvider());
        ane.G(this.U, i3, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setTypeface(nm.o());
        this.U.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        J0(false);
        this.H.addView(this.U, euh.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.d0.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        this.d0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.V = textView4;
        ane.X(textView4, i2, getResourceProvider());
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.d0.addView(this.V, euh.t(-1, -2, 55, 16, 0, 16, 0));
        this.W = new SpannableString(">");
        to2 to2Var4 = new to2(2131232728, 0);
        to2Var4.r = 0.0f;
        to2Var4.s = nm.M(1.0f);
        SpannableString spannableString3 = this.W;
        spannableString3.setSpan(to2Var4, 0, spannableString3.length(), 33);
        vy0 vy0Var = new vy0((byte) 11, context, this);
        this.X = vy0Var;
        ane.X(vy0Var, i2, getResourceProvider());
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.X.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        this.X.setVisibility(8);
        this.d0.addView(this.X, euh.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(fj6.M0(2131748415, null));
        this.Y = spannableString4;
        spannableString4.setSpan(new xh6(nm.M(80.0f), this.X), 0, this.Y.length(), 33);
        w61 w61Var = new w61(getResourceProvider(), context, true);
        w61Var.setRoundRadius(24);
        this.h0 = w61Var;
        w61Var.setText(fj6.M0(2131742407, null));
        this.h0.setEnabled(false);
        this.h0.setOnClickListener(new View.OnClickListener(this) {
            public final gvf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String u0;
                byte b = r2;
                gvf gvfVar = this.b;
                switch (b) {
                    case 0:
                        gvfVar.B0();
                        return;
                    case 1:
                        gvfVar.E0();
                        return;
                    case 2:
                        BigDecimal r0 = gvfVar.r0();
                        if (gvfVar.o0 || r0.signum() > 0) {
                            long t0 = gvfVar.t0();
                            gvfVar.o0 = !gvfVar.o0;
                            gvfVar.N0();
                            if (t0 <= 0) {
                                u0 = "";
                            } else if (gvfVar.o0) {
                                u0 = gvfVar.p0(t0, r0);
                            } else {
                                u0 = gvf.u0(t0);
                            }
                            gvfVar.I.setAmountText(u0);
                            gvfVar.L.setSelection(u0.length());
                            return;
                        }
                        return;
                    default:
                        gvfVar.x0();
                        return;
                }
            }
        });
        this.d0.addView(this.h0, euh.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.d0, euh.e(-1, -2, 87));
        K0();
        O0();
        di0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        nn0 l = awg.l(i, 808661811, getResourceProvider());
        this.simpleActionBar.setButtonsGlassColorProvider(l);
        this.simpleActionBar.setMenuGlassColorProvider(l);
        baseSimpleGlass.p = new ci0(this, frameLayout, (byte) 11);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.i4) {
            L0();
            K0();
        }
    }

    @Override
    public final int getSimpleGlassBackgroundColorKey() {
        return yle.X5;
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131742403, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void n0() {
        try {
            ShapeDrawable shapeDrawable = this.J;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(yle.q1(0.08f, getThemedColor(yle.t6)));
                this.J.invalidateSelf();
                vo voVar = this.R;
                if (voVar != null) {
                    voVar.invalidate();
                }
            }
            if (this.K != null) {
                int themedColor = getThemedColor(yle.Tl);
                this.K.c.setColor(themedColor);
                this.K.w = Integer.valueOf(themedColor);
                this.K.invalidateSelf();
                TextView textView = this.T;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void o0() {
        fvf fvfVar = this.I;
        if (fvfVar != null) {
            fvfVar.getDiamondView().l(null);
        }
        sza szaVar = this.e0;
        if (szaVar != null) {
            szaVar.d();
        }
        this.f0 = 1.0f;
        if (this.I != null) {
            O0();
        }
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        fvf fvfVar;
        View view2;
        if (!z && this.x0 != null && (wallettransaction = this.u0) != null && wallettransaction.localMessageId != 0 && (fvfVar = this.I) != null) {
            btf diamondView = fvfVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                qsf qsfVar = new qsf(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.x0, this.u0, runnable, null);
                this.y0 = qsfVar;
                return qsfVar.m;
            }
        }
        if (!z && this.v0 != null && this.u0 != null && this.I != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            tvf tvfVar = new tvf(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.v0, this.u0, runnable, null);
            this.w0 = tvfVar;
            return tvfVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.M = false;
        o0();
        qsf qsfVar = this.y0;
        if (qsfVar != null) {
            AnimatorSet animatorSet = qsfVar.m;
            if (!qsfVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    qsfVar.a(false);
                }
            }
            this.y0 = null;
        }
        tvf tvfVar = this.w0;
        if (tvfVar != null) {
            AnimatorSet animatorSet2 = tvfVar.m;
            if (!tvfVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    tvfVar.b();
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
        getNotificationCenter().n(this, ex7.i4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.m0 = i4;
        P0();
        if (this.d0 != null) {
            int max = Math.max(0, this.n0 - this.m0);
            this.d0.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f) + this.m0);
            if (this.z0 != max) {
                this.d0.animate().cancel();
                this.d0.animate().translationY(-max).setDuration(320L).setInterpolator(i63.h).start();
                this.z0 = max;
            }
        }
    }

    @Override
    public final b4g onInsetsInternal(View view, b4g b4gVar) {
        this.n0 = b4gVar.a.f(8).d;
        return super.onInsetsInternal(view, b4gVar);
    }

    @Override
    public final void onPause() {
        o0();
        this.M = false;
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.N);
            this.fragmentView.requestFocus();
            nm.x1(this.L);
        }
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        A0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
            int themedColor = getThemedColor(yle.X5);
            LinearLayout linearLayout = this.d0;
            if (linearLayout != null && themedColor != this.A0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.A0 = themedColor;
                ((GradientDrawable) this.d0.getBackground()).setColors(new int[]{yle.q1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
        fvf fvfVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (fvfVar = this.I) != null && this.f0 < 1.0f) {
            fvfVar.getDiamondView().l(new uuf(this, (byte) 1));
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

    public final String p0(long j, BigDecimal bigDecimal) {
        int i;
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        c0c w0 = w0();
        if (w0 != null) {
            i = w0.exp;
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
        int q0 = q0(bigDecimal);
        if (scale.scale() > q0) {
            scale = scale.setScale(q0, RoundingMode.DOWN);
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

    public final BigDecimal r0() {
        c F = c.F(this.currentAccount);
        F.h.f();
        double h = F.h.h();
        double d = mk7.w1(this.currentAccount).r4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    public final SpannableStringBuilder s0(c cVar, long j) {
        char c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        int length2 = spannableStringBuilder.length();
        c0c w0 = w0();
        if (w0 != null && !TextUtils.isEmpty(w0.decimalSeparator)) {
            c = w0.decimalSeparator.charAt(0);
        } else {
            c = '.';
        }
        H0(spannableStringBuilder, length, length2, c);
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P);
    }

    public final long t0() {
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            BigDecimal C0 = C0(editTextBoldCursor.getText().toString());
            if (this.o0) {
                BigDecimal r0 = r0();
                if (r0.signum() <= 0) {
                    return 0L;
                }
                C0 = C0.divide(r0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
            }
            BigInteger bigInteger = C0.movePointRight(9).toBigInteger();
            if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
                return Long.MAX_VALUE;
            }
            return bigInteger.longValue();
        }
        return 0L;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final byte[] v0() {
        x4d x4dVar = this.e;
        if (x4dVar == null || x4dVar.public_key == null) {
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

    public final c0c w0() {
        q63 q63Var = c.F(this.currentAccount).h;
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

    public final void x0() {
        wrf.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void y0(x4d x4dVar) {
        this.r = false;
        this.e = x4dVar;
        if (x4dVar != null && x4dVar.user_id != 0) {
            this.f = mk7.w1(this.currentAccount).b2(Long.valueOf(x4dVar.user_id));
        }
        xa xaVar = this.a;
        if (xaVar != null) {
            xaVar.j3.O(true);
        }
        K0();
        puf pufVar = this.w;
        if (pufVar != null) {
            pufVar.a(this.f, this.h);
        }
    }

    public final void z0(String str) {
        if (c.P(str)) {
            this.t0 = false;
            this.h0.setLoading(false);
        } else if (str != null) {
            this.t0 = false;
            this.h0.setLoading(false);
            v41.b0(this).f0(str, false);
        } else if (this.j0) {
            lr5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && h50.g(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof yv1) && eVar.getCurrentAccount() == this.currentAccount) {
                        yv1 yv1Var = (yv1) eVar;
                        if (yv1Var.a() == j && yv1Var.k4 == 0) {
                            this.x0 = yv1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.x0 == null) {
                    getNotificationCenter().k(ex7.u, Long.valueOf(j), Boolean.FALSE);
                    yv1 ra = yv1.ra(j);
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
            D0();
        }
    }

    public gvf(String str) {
        this(t9f.w0, str);
    }

    public gvf(k2d k2dVar) {
        this.s = 0L;
        this.N = new uuf(this, (byte) 0);
        this.O = new vuf(this, (byte) 0);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        this.f = k2dVar;
        this.h = null;
        this.r = true;
        c.F(this.currentAccount).p0(k2dVar, new wuf(this, (byte) 2));
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
    }
}
