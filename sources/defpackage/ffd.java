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
public final class ffd extends msc implements r18 {
    public int A0;
    public LinearLayout H;
    public efd I;
    public ShapeDrawable J;
    public sf7 K;
    public EditTextBoldCursor L;
    public boolean M;
    public final Runnable N;
    public final ViewTreeObserver.OnWindowFocusChangeListener O;
    public SpannableString P;
    public SpannableString Q;
    public ko R;
    public TextView S;
    public TextView T;
    public mi6 U;
    public TextView V;
    public SpannableString W;
    public bz0 X;
    public SpannableString Y;
    public boolean Z;
    public boolean a0;
    public float b0;
    public ValueAnimator c0;
    public LinearLayout d0;
    public TL_wallet.walletUserAddress e;
    public j7b e0;
    public TLRPC.User f;
    public float f0;
    public float g0;
    public String h;
    public f71 h0;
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
    public vbd v0;
    public ned w;
    public rfd w0;
    public h7 x;
    public zw1 x0;
    public FrameLayout y;
    public pcd y0;
    public int z0;

    public ffd(int i, String str) {
        this.s = 0L;
        this.N = new ted(this, (byte) 0);
        this.O = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                ffd ffdVar = ffd.this;
                Runnable runnable = ffdVar.N;
                if (z && ffdVar.M && (editTextBoldCursor = ffdVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    ffdVar.L.post(runnable);
                }
            }
        };
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        A0();
        this.r = true;
        c.D(this.currentAccount).m0(new ved(this, (byte) 0), str);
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

    public static int k0(ffd ffdVar) {
        return ffdVar.currentAccount;
    }

    public static int l0(ffd ffdVar) {
        return ffdVar.currentAccount;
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
        byte[] bArr;
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.i0 = -1L;
            L0();
            c D = c.D(this.currentAccount);
            if (D.O() && !c.b(D.y(), this.h) && this.f != null && TextUtils.isEmpty(this.n)) {
                return;
            }
            String str = this.h;
            String str2 = this.k0;
            if (this.l0) {
                bArr = u0();
            } else {
                bArr = null;
            }
            D.l(str, 0L, str2, bArr, new ved(this, (byte) 1));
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
            if (this.n0 - this.m0 > cm.M(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = on6.M0(2131742722, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            u62 u62Var = new u62(this, parentActivity);
            u62Var.setTextSize(1, 18.0f);
            m7c.X(u62Var, j6c.d5, getResourceProvider());
            m7c.D(u62Var, j6c.n5, getResourceProvider());
            u62Var.setHint(on6.M0(2131742685, null));
            u62Var.setText(this.k0);
            u62Var.setSelection(u62Var.length());
            u62Var.setInputType(147457);
            u62Var.setMaxLines(5);
            u62Var.setImeOptions(6);
            m7c.F(u62Var, j6c.e6, j6c.f6, j6c.j7, getResourceProvider());
            u62Var.setBackground(null);
            u62Var.setPadding(0, cm.M(10.0f), cm.M(48.0f), cm.M(10.0f));
            gk2 gk2Var = new gk2(1, getResourceProvider(), parentActivity);
            int i3 = j6c.c6;
            w2a c0 = j6c.c0(j6c.u0(i3, this.resourceProvider), 7, cm.M(12.0f));
            i7c M2 = m7c.M(i3);
            f6c f6cVar = this.resourceProvider;
            gk2Var.setBackground(c0);
            m7c.j(gk2Var, c0, null, M2, f6cVar);
            String M02 = on6.M0(2131742592, null);
            if (this.l0 && u0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            gk2Var.e(M02, "", z2, false, false);
            gk2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (on6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            gk2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (on6.a0) {
                i2 = cm.M(4.0f);
            } else {
                i2 = 0;
            }
            int M3 = cm.M(12.0f);
            if (on6.a0) {
                M = 0;
            } else {
                M = cm.M(4.0f);
            }
            gk2Var.setPadding(i2, M3, M, cm.M(12.0f));
            if (u0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            gk2Var.setEnabled(z3);
            gk2Var.setOnClickListener(new me(gk2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(u62Var, zdf.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(gk2Var, zdf.t(-1, -2, 83, 8, 0, 8, 0));
            eeVar.K = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            eeVar.a = cm.M(292.0f);
            alertDialog$Builder.g(on6.M0(2131752564, null), new nhc((byte) 22));
            alertDialog$Builder.j(on6.M0(2131754479, null), new xj8(this, u62Var, gk2Var, (byte) 24));
            eeVar.setOnShowListener(new dh(u62Var, (byte) 5));
            eeVar.setOnDismissListener(new rp8(this, (byte) 18));
            if (z) {
                eeVar.r(250L);
            } else {
                eeVar.show();
            }
            eeVar.n0 = false;
            View d = eeVar.d(-1);
            if ((d instanceof TextView) && !TextUtils.isEmpty(this.k0)) {
                u62Var.addTextChangedListener(new v62(u62Var, (TextView) d, (byte) 0));
            }
        }
    }

    public final void D0() {
        aw5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && y40.g(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof nfd) {
                    ((ActionBarLayout) parentLayout).b0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (fr1.n(2, fragmentStack) instanceof vbd) && ((e) fr1.n(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.v0 = (vbd) fr1.n(2, fragmentStack);
            } else {
                vbd vbdVar = new vbd();
                vbdVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, vbdVar)) {
                    this.v0 = vbdVar;
                }
            }
            finishFragment();
        }
    }

    public final void E0() {
        String t0;
        f71 f71Var = this.h0;
        if (f71Var.h0 && !f71Var.U) {
            c D = c.D(this.currentAccount);
            long s0 = s0();
            long A = D.A();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && s0 > 0) {
                long f = ep7.s1(this.currentAccount).q4.z0.f();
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
                    cm.D3(i, editTextBoldCursor, null);
                } else if (s0 > A) {
                    uy0.APP_ERROR.a();
                    mi6 mi6Var = this.U;
                    int i2 = -this.s0;
                    this.s0 = i2;
                    cm.D3(i2, mi6Var, null);
                } else {
                    long j = this.i0;
                    if (j >= 0 && s0 + j > A) {
                        s0 -= j;
                    }
                    boolean z = false;
                    this.M = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.L;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.N);
                        this.fragmentView.requestFocus();
                        cm.w1(this.L);
                    }
                    this.h0.setLoading(true);
                    this.u0 = null;
                    if (this.f != null && TextUtils.isEmpty(this.n)) {
                        this.t0 = true;
                        TLRPC.User user = this.f;
                        long j2 = s0;
                        String str = this.h;
                        String str2 = this.k0;
                        if (this.l0) {
                            bArr = u0();
                        }
                        D.r0(user, str, j2, str2, bArr, null, null, new wed(this, (byte) 0), new wed(this, (byte) 1));
                        return;
                    }
                    String str3 = this.k0;
                    if (this.l0) {
                        bArr = u0();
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
                        wallettransaction.fee = Math.max(0L, this.i0);
                        wallettransaction.gasless = true;
                        wallettransaction.amount = s0;
                        cm.w1(this.L);
                        vbd.T0(getParentActivity(), getCurrentAccount(), wallettransaction, new xed(this, D, s0, (byte) 0), new ved(this, (byte) 3), u0(), null, getResourceProvider());
                        cm.g3(new ted(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = s0;
                    D.l(this.h, j3, str3, bArr, new zm7(this, str3, z, D, j3));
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
        bz0 bz0Var = this.X;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        bz0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.X.getLayoutParams()).topMargin = Math.round(cm.M(4.0f) * f);
        this.X.requestLayout();
    }

    public final void I0(String str) {
        this.n = str;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setTitle(on6.M0(2131742511, null));
        }
    }

    public final void J0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) on6.M0(2131742599, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) on6.M0(2131742653, null));
            spannableStringBuilder.append((CharSequence) " >");
            mq2 mq2Var = new mq2(2131232727, 0);
            float O = cm.O(0.66f);
            mq2Var.r = 0.0f;
            mq2Var.s = O;
            spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new a51(this, (byte) 12), length, spannableStringBuilder.length(), 33);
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(i83.h).start();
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
            c D = c.D(this.currentAccount);
            long A = D.A();
            long s0 = s0();
            long f = ep7.s1(this.currentAccount).q4.z0.f();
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
                cm.D3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && s0 <= A) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.L.getText()) && s0 > A) {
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
            f71 f71Var = this.h0;
            if (!this.r && !this.t0) {
                z3 = false;
            } else {
                z3 = true;
            }
            f71Var.setLoading(z3);
            f71 f71Var2 = this.h0;
            if (TextUtils.isEmpty(str)) {
                V = on6.M0(2131742515, null);
            } else {
                V = on6.V(null, null, 2131742516, c.x(str));
            }
            f71Var2.i(V, true, true);
            this.h0.setEnabled(z);
            L0();
            N0();
            boolean z4 = this.o0;
            ko koVar = this.R;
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
                spannableStringBuilder.append((CharSequence) on6.M0(2131749218, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                koVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P));
                return;
            }
            koVar.setText(r0(D, s0));
        }
    }

    public final void L0() {
        boolean z;
        boolean z2;
        float f;
        if (this.V != null) {
            c D = c.D(this.currentAccount);
            this.V.setText(on6.V(null, null, 2131742702, c.x(c.t(D.A(), false))));
            boolean z3 = this.a0;
            EditTextBoldCursor editTextBoldCursor = this.L;
            if (editTextBoldCursor != null && !TextUtils.isEmpty(editTextBoldCursor.getText())) {
                z = true;
            } else {
                z = false;
            }
            this.a0 = z3 | z;
            if ((!D.O() || c.b(D.y(), this.h)) && this.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long j = this.i0;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                bz0 bz0Var = this.X;
                if (i >= 0) {
                    bz0Var.setText(on6.V(null, null, 2131742587, c.w(j, false)));
                } else {
                    bz0Var.setText(on6.V(null, null, 2131742587, this.Y));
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
            this.c0.setInterpolator(i83.h);
            this.c0.addUpdateListener(new oed(this, (byte) 1));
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
                    public final ffd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        ffd ffdVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = ffdVar.H;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = ffdVar.S;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                i83 i83Var = i83.h;
                duration.setInterpolator(i83Var).start();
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
                    public final ffd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        ffd ffdVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = ffdVar.H;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = ffdVar.S;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(i83Var).start();
            }
        }
    }

    public final void N0() {
        this.I.d(c.D(this.currentAccount), this.o0);
    }

    public final void O0() {
        boolean z;
        float f = this.f0;
        float f2 = 1.0f - f;
        float max = Math.max(this.g0, Math.max(0.0f, Math.min(1.0f, f)));
        this.g0 = max;
        float f3 = 1.0f - max;
        efd efdVar = this.I;
        float f4 = this.f0;
        if (this.e0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        efdVar.e(f4, max, z);
        this.I.setTranslationY((((this.x.getHeight() / 2.0f) - this.I.getTop()) - (this.I.getHeight() / 2.0f)) * f2);
        this.R.setAlpha(this.g0);
        this.R.setTranslationY(cm.M(16.0f) * f3);
        this.y.setAlpha(this.g0);
        this.y.setTranslationY(cm.M(16.0f) * f3);
        this.d0.setAlpha(this.g0);
        for (int i = 0; i < this.d0.getChildCount(); i++) {
            this.d0.getChildAt(i).setTranslationY(cm.M(24.0f) * f3);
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
        int i = j6c.X5;
        m7c.h(i, getResourceProvider(), view);
        m7c.h(i, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        t7 a = this.actionBar.w().a(1, 2131231252);
        a.setContentDescription(on6.M0(2131754834, null));
        a.e(2, 2131232058, on6.M0(2131742653, null));
        a.e(3, 2131231790, on6.M0(2131742722, null));
        this.actionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 29));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        ned nedVar = new ned(this.resourceProvider, context, new ted(this, (byte) 5), new ted(this, (byte) 6));
        this.w = nedVar;
        frameLayout.addView(nedVar, zdf.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        ned nedVar2 = this.w;
        if (nedVar2 != null) {
            nedVar2.a(this.h, this.f);
        }
        h7 h7Var = new h7(this, context);
        this.x = h7Var;
        h7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, zdf.e(-1, -2, 17));
        efd efdVar = new efd(0, getResourceProvider(), context);
        this.I = efdVar;
        if (efdVar.getDiamondView().f == null) {
            this.g0 = 1.0f;
            this.f0 = 1.0f;
        }
        this.x.addView(this.I, zdf.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.I.getEditText();
        this.L = editText;
        editText.setFilters(new InputFilter[]{new n62(this, (byte) 3)});
        this.L.setImeOptions(33554438);
        this.L.setOnEditorActionListener(new dvc(this, (byte) 2));
        this.L.addTextChangedListener(new xr6(this, (byte) 28));
        long j = this.s;
        if (j > 0) {
            efd efdVar2 = this.I;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            efdVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.L;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.P = new SpannableString("⇅");
        mq2 mq2Var = new mq2(2131232854, 0);
        mq2Var.x = 0.72f;
        SpannableString spannableString = this.P;
        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
        this.Q = new SpannableString("G");
        mq2 mq2Var2 = new mq2(2131232858, 0);
        mq2Var2.d = false;
        SpannableString spannableString2 = this.Q;
        spannableString2.setSpan(mq2Var2, 0, spannableString2.length(), 33);
        ko koVar = new ko(context, false, true, true, true, true);
        this.R = koVar;
        koVar.c.m(0.35f, 320L, 3.5f, i83.h);
        this.R.setScaleProperty(0.25f);
        this.R.setText(r0(c.D(this.currentAccount), 0L));
        ko koVar2 = this.R;
        int i2 = j6c.t6;
        i7c p = m7c.p(i, i2);
        m7c.m(koVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.R.setTextSize(cm.M(14.0f));
        this.R.setTypeface(cm.q1("fonts/gram.ttf"));
        this.R.setGravity(17);
        this.R.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        this.R.setAllowCancel(true);
        int p1 = j6c.p1(0.08f, getThemedColor(i2));
        ko koVar3 = this.R;
        ShapeDrawable Y = j6c.Y(cm.M(14.0f), p1);
        this.J = Y;
        koVar3.setSizeableBackground(Y);
        this.x.addView(this.R, zdf.t(-2, 28, 49, 0, 8, 0, 0));
        nkf.a(this.R);
        this.R.setOnClickListener(new View.OnClickListener(this) {
            public final ffd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String t0;
                byte b = r2;
                ffd ffdVar = this.b;
                switch (b) {
                    case 0:
                        ffdVar.B0();
                        return;
                    case 1:
                        ffdVar.E0();
                        return;
                    case 2:
                        BigDecimal q0 = ffdVar.q0();
                        if (ffdVar.o0 || q0.signum() > 0) {
                            long s0 = ffdVar.s0();
                            ffdVar.o0 = !ffdVar.o0;
                            ffdVar.N0();
                            if (s0 <= 0) {
                                t0 = "";
                            } else if (ffdVar.o0) {
                                t0 = ffdVar.o0(s0, q0);
                            } else {
                                t0 = ffd.t0(s0);
                            }
                            ffdVar.I.setAmountText(t0);
                            ffdVar.L.setSelection(t0.length());
                            return;
                        }
                        return;
                    default:
                        ffdVar.w0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, zdf.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.H, zdf.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.S;
        int i3 = j6c.xi;
        m7c.X(textView2, i3, getResourceProvider());
        m7c.R(this.S, j6c.W(j6c.p1(0.1f, getThemedColor(i3)), j6c.p1(0.25f, getThemedColor(i3)), 14, 14), m7c.K(0.1f, i3), m7c.K(0.25f, i3), getResourceProvider());
        this.S.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        this.S.setGravity(17);
        this.S.setTypeface(cm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131742653, null));
        spannableStringBuilder.append((CharSequence) " >");
        mq2 mq2Var3 = new mq2(2131232727, 0);
        float O = cm.O(0.66f);
        mq2Var3.r = 0.0f;
        mq2Var3.s = O;
        spannableStringBuilder.setSpan(mq2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.S.setText(spannableStringBuilder);
        this.y.addView(this.S, zdf.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        nkf.a(this.S);
        this.S.setOnClickListener(new View.OnClickListener(this) {
            public final ffd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String t0;
                byte b = r2;
                ffd ffdVar = this.b;
                switch (b) {
                    case 0:
                        ffdVar.B0();
                        return;
                    case 1:
                        ffdVar.E0();
                        return;
                    case 2:
                        BigDecimal q0 = ffdVar.q0();
                        if (ffdVar.o0 || q0.signum() > 0) {
                            long s0 = ffdVar.s0();
                            ffdVar.o0 = !ffdVar.o0;
                            ffdVar.N0();
                            if (s0 <= 0) {
                                t0 = "";
                            } else if (ffdVar.o0) {
                                t0 = ffdVar.o0(s0, q0);
                            } else {
                                t0 = ffd.t0(s0);
                            }
                            ffdVar.I.setAmountText(t0);
                            ffdVar.L.setSelection(t0.length());
                            return;
                        }
                        return;
                    default:
                        ffdVar.w0();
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
        sf7 sf7Var = new sf7(0, true, false, null);
        sf7Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = sf7Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, cm.O(0.5f)));
        int i4 = j6c.Tl;
        paint.setColor(getThemedColor(i4));
        sf7Var.w = Integer.valueOf(getThemedColor(i4));
        this.T.setPadding(cm.M(15.0f), cm.M(7.0f), cm.M(19.0f), cm.M(8.0f));
        this.T.setBackground(sf7Var);
        this.K = sf7Var;
        this.T.setTextSize(1, 14.0f);
        m7c.X(this.T, i2, getResourceProvider());
        this.T.setTypeface(cm.o());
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
        this.H.addView(this.T, zdf.t(-2, -2, 49, 32, 12, 32, 0));
        this.T.setOnClickListener(new View.OnClickListener(this) {
            public final ffd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String t0;
                byte b = r2;
                ffd ffdVar = this.b;
                switch (b) {
                    case 0:
                        ffdVar.B0();
                        return;
                    case 1:
                        ffdVar.E0();
                        return;
                    case 2:
                        BigDecimal q0 = ffdVar.q0();
                        if (ffdVar.o0 || q0.signum() > 0) {
                            long s0 = ffdVar.s0();
                            ffdVar.o0 = !ffdVar.o0;
                            ffdVar.N0();
                            if (s0 <= 0) {
                                t0 = "";
                            } else if (ffdVar.o0) {
                                t0 = ffdVar.o0(s0, q0);
                            } else {
                                t0 = ffd.t0(s0);
                            }
                            ffdVar.I.setAmountText(t0);
                            ffdVar.L.setSelection(t0.length());
                            return;
                        }
                        return;
                    default:
                        ffdVar.w0();
                        return;
                }
            }
        });
        nkf.b(this.T, 0.02f, 1.2f);
        M0();
        mi6 mi6Var = new mi6(context, this.resourceProvider);
        this.U = mi6Var;
        m7c.X(mi6Var, j6c.k7, getResourceProvider());
        m7c.G(this.U, i3, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setTypeface(cm.o());
        this.U.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        J0(false);
        this.H.addView(this.U, zdf.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.d0.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(12.0f));
        this.d0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.V = textView4;
        m7c.X(textView4, i2, getResourceProvider());
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.d0.addView(this.V, zdf.t(-1, -2, 55, 16, 0, 16, 0));
        this.W = new SpannableString(">");
        mq2 mq2Var4 = new mq2(2131232727, 0);
        mq2Var4.r = 0.0f;
        mq2Var4.s = cm.M(1.0f);
        SpannableString spannableString3 = this.W;
        spannableString3.setSpan(mq2Var4, 0, spannableString3.length(), 33);
        bz0 bz0Var = new bz0((byte) 11, context, this);
        this.X = bz0Var;
        m7c.X(bz0Var, i2, getResourceProvider());
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.X.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
        this.X.setVisibility(8);
        this.d0.addView(this.X, zdf.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(on6.M0(2131748461, null));
        this.Y = spannableString4;
        spannableString4.setSpan(new xm6(cm.M(80.0f), this.X), 0, this.Y.length(), 33);
        f71 f71Var = new f71(getResourceProvider(), context, true);
        f71Var.setRoundRadius(24);
        this.h0 = f71Var;
        f71Var.setText(on6.M0(2131742515, null));
        this.h0.setEnabled(false);
        this.h0.setOnClickListener(new View.OnClickListener(this) {
            public final ffd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String t0;
                byte b = r2;
                ffd ffdVar = this.b;
                switch (b) {
                    case 0:
                        ffdVar.B0();
                        return;
                    case 1:
                        ffdVar.E0();
                        return;
                    case 2:
                        BigDecimal q0 = ffdVar.q0();
                        if (ffdVar.o0 || q0.signum() > 0) {
                            long s0 = ffdVar.s0();
                            ffdVar.o0 = !ffdVar.o0;
                            ffdVar.N0();
                            if (s0 <= 0) {
                                t0 = "";
                            } else if (ffdVar.o0) {
                                t0 = ffdVar.o0(s0, q0);
                            } else {
                                t0 = ffd.t0(s0);
                            }
                            ffdVar.I.setAmountText(t0);
                            ffdVar.L.setSelection(t0.length());
                            return;
                        }
                        return;
                    default:
                        ffdVar.w0();
                        return;
                }
            }
        });
        this.d0.addView(this.h0, zdf.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.d0, zdf.e(-1, -2, 87));
        K0();
        O0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.e4) {
            L0();
            K0();
        }
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131742511, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void m0() {
        try {
            ShapeDrawable shapeDrawable = this.J;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(j6c.p1(0.08f, getThemedColor(j6c.t6)));
                this.J.invalidateSelf();
                ko koVar = this.R;
                if (koVar != null) {
                    koVar.invalidate();
                }
            }
            if (this.K != null) {
                int themedColor = getThemedColor(j6c.Tl);
                this.K.c.setColor(themedColor);
                this.K.w = Integer.valueOf(themedColor);
                this.K.invalidateSelf();
                TextView textView = this.T;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void n0() {
        efd efdVar = this.I;
        if (efdVar != null) {
            efdVar.getDiamondView().l(null);
        }
        j7b j7bVar = this.e0;
        if (j7bVar != null) {
            j7bVar.d();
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
        TL_wallet.currencyRate v0 = v0();
        if (v0 != null) {
            i = v0.exp;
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
        efd efdVar;
        View view2;
        if (!z && this.x0 != null && (wallettransaction = this.u0) != null && wallettransaction.localMessageId != 0 && (efdVar = this.I) != null) {
            add diamondView = efdVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                pcd pcdVar = new pcd(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.x0, this.u0, runnable, null);
                this.y0 = pcdVar;
                return pcdVar.m;
            }
        }
        if (!z && this.v0 != null && this.u0 != null && this.I != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            rfd rfdVar = new rfd(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.v0, this.u0, runnable, null);
            this.w0 = rfdVar;
            return rfdVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.M = false;
        n0();
        pcd pcdVar = this.y0;
        if (pcdVar != null) {
            AnimatorSet animatorSet = pcdVar.m;
            if (!pcdVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    pcdVar.a(false);
                }
            }
            this.y0 = null;
        }
        rfd rfdVar = this.w0;
        if (rfdVar != null) {
            AnimatorSet animatorSet2 = rfdVar.m;
            if (!rfdVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    rfdVar.b();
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
        getNotificationCenter().n(this, v18.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.m0 = i4;
        if (this.d0 != null) {
            int max = Math.max(0, this.n0 - i4);
            this.d0.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(12.0f) + this.m0);
            if (this.z0 != max) {
                this.d0.animate().cancel();
                this.d0.animate().translationY(-max).setDuration(320L).setInterpolator(i83.h).start();
                this.z0 = max;
            }
        }
    }

    @Override
    public final cod onInsetsInternal(View view, cod codVar) {
        this.n0 = codVar.a.f(8).d;
        return super.onInsetsInternal(view, codVar);
    }

    @Override
    public final void onPause() {
        n0();
        this.M = false;
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.N);
            this.fragmentView.requestFocus();
            cm.w1(this.L);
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
            m0();
            int themedColor = getThemedColor(j6c.X5);
            LinearLayout linearLayout = this.d0;
            if (linearLayout != null && themedColor != this.A0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.A0 = themedColor;
                ((GradientDrawable) this.d0.getBackground()).setColors(new int[]{j6c.p1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        efd efdVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (efdVar = this.I) != null && this.f0 < 1.0f) {
            efdVar.getDiamondView().l(new ted(this, (byte) 1));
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
        c D = c.D(this.currentAccount);
        D.h.f();
        double h = D.h.h();
        double d = ep7.s1(this.currentAccount).q4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    public final SpannableStringBuilder r0(c cVar, long j) {
        char c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.q(j, false));
        int length2 = spannableStringBuilder.length();
        TL_wallet.currencyRate v0 = v0();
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
            BigDecimal C0 = C0(editTextBoldCursor.getText().toString());
            if (this.o0) {
                BigDecimal q0 = q0();
                if (q0.signum() <= 0) {
                    return 0L;
                }
                C0 = C0.divide(q0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
            }
            BigInteger bigInteger = C0.movePointRight(9).toBigInteger();
            if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
                return Long.MAX_VALUE;
            }
            return bigInteger.longValue();
        }
        return 0L;
    }

    public final byte[] u0() {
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

    public final TL_wallet.currencyRate v0() {
        q83 q83Var = c.D(this.currentAccount).h;
        TL_wallet.currencyRates f = q83Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, q83Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public final void w0() {
        vbd.W0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void x0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = ep7.s1(this.currentAccount).X1(Long.valueOf(walletuseraddress.user_id));
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.k3.O(true);
        }
        K0();
        ned nedVar = this.w;
        if (nedVar != null) {
            nedVar.a(this.h, this.f);
        }
    }

    public final void y0(String str) {
        if (c.N(str)) {
            this.t0 = false;
            this.h0.setLoading(false);
        } else if (str != null) {
            this.t0 = false;
            this.h0.setLoading(false);
            d51.b0(this).f0(str, false);
        } else if (this.j0) {
            aw5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && y40.g(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof zw1) && eVar.getCurrentAccount() == this.currentAccount) {
                        zw1 zw1Var = (zw1) eVar;
                        if (zw1Var.a() == j && zw1Var.j4 == 0) {
                            this.x0 = zw1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).b0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.x0 == null) {
                    getNotificationCenter().k(v18.u, Long.valueOf(j), Boolean.FALSE);
                    zw1 ka = zw1.ka(j);
                    ka.setCurrentAccount(this.currentAccount);
                    if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, ka)) {
                        finishFragment();
                        return;
                    }
                    this.x0 = ka;
                }
                finishFragment();
            }
        } else {
            D0();
        }
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
    }

    public ffd(String str) {
        this(ztc.w0, str);
    }

    public ffd(TLRPC.User user) {
        this.s = 0L;
        this.N = new ted(this, (byte) 0);
        this.O = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                ffd ffdVar = ffd.this;
                Runnable runnable = ffdVar.N;
                if (z && ffdVar.M && (editTextBoldCursor = ffdVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    ffdVar.L.post(runnable);
                }
            }
        };
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.D(this.currentAccount).n0(user, new ved(this, (byte) 2));
    }
}
