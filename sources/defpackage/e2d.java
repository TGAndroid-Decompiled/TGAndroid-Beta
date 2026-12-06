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
public final class e2d extends jhc implements ut7 {
    public LinearLayout E;
    public d2d F;
    public ShapeDrawable G;
    public j87 H;
    public EditTextBoldCursor I;
    public boolean J;
    public final Runnable K;
    public final ViewTreeObserver.OnWindowFocusChangeListener L;
    public SpannableString M;
    public SpannableString N;
    public ao O;
    public TextView P;
    public TextView Q;
    public db6 R;
    public TextView S;
    public SpannableString T;
    public iy0 U;
    public SpannableString V;
    public boolean W;
    public boolean X;
    public float Y;
    public ValueAnimator Z;
    public LinearLayout a0;
    public jxa b0;
    public float c0;
    public float d0;
    public TL_wallet.walletUserAddress e;
    public g61 e0;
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
    public wyc s0;
    public q2d t0;
    public gw1 u0;
    public rzc v0;
    public n1d w;
    public int w0;
    public h7 x;
    public int x0;
    public FrameLayout y;

    public e2d(int i, String str) {
        this.s = 0L;
        this.K = new s1d(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                e2d e2dVar = e2d.this;
                Runnable runnable = e2dVar.K;
                if (z && e2dVar.J && (editTextBoldCursor = e2dVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    e2dVar.I.post(runnable);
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
        c.D(this.currentAccount).m0(new u1d(this, (byte) 0), str);
    }

    public static int d0(e2d e2dVar) {
        return e2dVar.currentAccount;
    }

    public static int e0(e2d e2dVar) {
        return e2dVar.currentAccount;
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
            aVar.setTitle(fg6.M0(2131742589, null));
        }
    }

    public final void B0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fg6.M0(2131742676, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fg6.M0(2131742730, null));
            spannableStringBuilder.append((CharSequence) " >");
            ro2 ro2Var = new ro2(2131232721, 0);
            float O = ul.O(0.66f);
            ro2Var.r = 0.0f;
            ro2Var.s = O;
            spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new e41(this, (byte) 12), length, spannableStringBuilder.length(), 33);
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(n63.h).start();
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
            c D = c.D(this.currentAccount);
            long A = D.A();
            long l0 = l0();
            long f = qh7.s1(this.currentAccount).n4.z0.f();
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
                ul.C3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && l0 <= A) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.I.getText()) && l0 > A) {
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
            g61 g61Var = this.e0;
            if (!this.r && !this.q0) {
                z3 = false;
            } else {
                z3 = true;
            }
            g61Var.setLoading(z3);
            g61 g61Var2 = this.e0;
            if (TextUtils.isEmpty(str)) {
                V = fg6.M0(2131742593, null);
            } else {
                V = fg6.V(null, null, 2131742594, c.x(str));
            }
            g61Var2.i(V, true, true);
            this.e0.setEnabled(z);
            D0();
            F0();
            boolean z4 = this.l0;
            ao aoVar = this.O;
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
                z0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
                spannableStringBuilder.append((CharSequence) " ");
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) fg6.M0(2131749280, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                aoVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M));
                return;
            }
            aoVar.setText(k0(D, l0));
        }
    }

    public final void D0() {
        boolean z;
        boolean z2;
        float f;
        if (this.S != null) {
            c D = c.D(this.currentAccount);
            this.S.setText(fg6.V(null, null, 2131742778, c.x(c.t(D.A(), false))));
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
                iy0 iy0Var = this.U;
                if (i >= 0) {
                    iy0Var.setText(fg6.V(null, null, 2131742664, c.w(j, false)));
                } else {
                    iy0Var.setText(fg6.V(null, null, 2131742664, this.V));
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
            this.Z.setInterpolator(n63.h);
            this.Z.addUpdateListener(new dxb(this, (byte) 25));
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
                    public final e2d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        e2d e2dVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = e2dVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = e2dVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                n63 n63Var = n63.h;
                duration.setInterpolator(n63Var).start();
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
                    public final e2d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        e2d e2dVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = e2dVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = e2dVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(n63Var).start();
            }
        }
    }

    public final void F0() {
        this.F.d(c.D(this.currentAccount), this.l0);
    }

    public final void G0() {
        boolean z;
        float f = this.c0;
        float f2 = 1.0f - f;
        float max = Math.max(this.d0, Math.max(0.0f, Math.min(1.0f, f)));
        this.d0 = max;
        float f3 = 1.0f - max;
        d2d d2dVar = this.F;
        float f4 = this.c0;
        if (this.b0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        d2dVar.e(f4, max, z);
        this.F.setTranslationY((((this.x.getHeight() / 2.0f) - this.F.getTop()) - (this.F.getHeight() / 2.0f)) * f2);
        this.O.setAlpha(this.d0);
        this.O.setTranslationY(ul.M(16.0f) * f3);
        this.y.setAlpha(this.d0);
        this.y.setTranslationY(ul.M(16.0f) * f3);
        this.a0.setAlpha(this.d0);
        for (int i = 0; i < this.a0.getChildCount(); i++) {
            this.a0.getChildAt(i).setTranslationY(ul.M(24.0f) * f3);
        }
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131742589, null);
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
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
        int i = svb.d6;
        qwb.h(i, getResourceProvider(), view);
        qwb.h(i, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        t7 a = this.actionBar.x().a(1, 2131231250);
        a.setContentDescription(fg6.M0(2131754834, null));
        a.e(2, 2131232052, fg6.M0(2131742730, null));
        a.e(3, 2131231785, fg6.M0(2131742798, null));
        this.actionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 27));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        n1d n1dVar = new n1d(this.resourceProvider, context, new s1d(this, (byte) 5), new s1d(this, (byte) 6));
        this.w = n1dVar;
        frameLayout.addView(n1dVar, n0f.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        n1d n1dVar2 = this.w;
        if (n1dVar2 != null) {
            n1dVar2.a(this.h, this.f);
        }
        h7 h7Var = new h7(this, context);
        this.x = h7Var;
        h7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, n0f.e(-1, -2, 17));
        d2d d2dVar = new d2d(0, getResourceProvider(), context);
        this.F = d2dVar;
        if (d2dVar.getDiamondView().f == null) {
            this.d0 = 1.0f;
            this.c0 = 1.0f;
        }
        this.x.addView(this.F, n0f.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.F.getEditText();
        this.I = editText;
        editText.setFilters(new InputFilter[]{new l52(this, (byte) 3)});
        this.I.setImeOptions(33554438);
        this.I.setOnEditorActionListener(new t6(this, (byte) 29));
        this.I.addTextChangedListener(new fm6(this, (byte) 26));
        long j = this.s;
        if (j > 0) {
            d2d d2dVar2 = this.F;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            d2dVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.I;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.M = new SpannableString("⇅");
        ro2 ro2Var = new ro2(2131232847, 0);
        ro2Var.x = 0.72f;
        SpannableString spannableString = this.M;
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
        this.N = new SpannableString("G");
        ro2 ro2Var2 = new ro2(2131232851, 0);
        ro2Var2.d = false;
        SpannableString spannableString2 = this.N;
        spannableString2.setSpan(ro2Var2, 0, spannableString2.length(), 33);
        ao aoVar = new ao(context, false, true, true, true, true);
        this.O = aoVar;
        aoVar.c.m(0.35f, 320L, 3.5f, n63.h);
        this.O.setScaleProperty(0.25f);
        this.O.setText(k0(c.D(this.currentAccount), 0L));
        ao aoVar2 = this.O;
        int i2 = svb.z6;
        mwb p = qwb.p(i, i2);
        qwb.m(aoVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.O.setTextSize(ul.M(14.0f));
        this.O.setTypeface(ul.p1("fonts/gram.ttf"));
        this.O.setGravity(17);
        this.O.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        this.O.setAllowCancel(true);
        int r1 = svb.r1(0.08f, getThemedColor(i2));
        ao aoVar3 = this.O;
        ShapeDrawable b0 = svb.b0(ul.M(14.0f), r1);
        this.G = b0;
        aoVar3.setSizeableBackground(b0);
        this.x.addView(this.O, n0f.t(-2, 28, 49, 0, 8, 0, 0));
        b7f.a(this.O);
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final e2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                e2d e2dVar = this.b;
                switch (b) {
                    case 0:
                        e2dVar.t0();
                        return;
                    case 1:
                        e2dVar.w0();
                        return;
                    case 2:
                        BigDecimal j0 = e2dVar.j0();
                        if (e2dVar.l0 || j0.signum() > 0) {
                            long l0 = e2dVar.l0();
                            e2dVar.l0 = !e2dVar.l0;
                            e2dVar.F0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (e2dVar.l0) {
                                m0 = e2dVar.h0(l0, j0);
                            } else {
                                m0 = e2d.m0(l0);
                            }
                            e2dVar.F.setAmountText(m0);
                            e2dVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        e2dVar.p0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, n0f.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.E, n0f.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.P;
        int i3 = svb.Di;
        qwb.X(textView2, i3, getResourceProvider());
        qwb.R(this.P, svb.Z(svb.r1(0.1f, getThemedColor(i3)), svb.r1(0.25f, getThemedColor(i3)), 14, 14), qwb.K(0.1f, i3), qwb.K(0.25f, i3), getResourceProvider());
        this.P.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        this.P.setGravity(17);
        this.P.setTypeface(ul.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131742730, null));
        spannableStringBuilder.append((CharSequence) " >");
        ro2 ro2Var3 = new ro2(2131232721, 0);
        float O = ul.O(0.66f);
        ro2Var3.r = 0.0f;
        ro2Var3.s = O;
        spannableStringBuilder.setSpan(ro2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.P.setText(spannableStringBuilder);
        this.y.addView(this.P, n0f.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        b7f.a(this.P);
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final e2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                e2d e2dVar = this.b;
                switch (b) {
                    case 0:
                        e2dVar.t0();
                        return;
                    case 1:
                        e2dVar.w0();
                        return;
                    case 2:
                        BigDecimal j0 = e2dVar.j0();
                        if (e2dVar.l0 || j0.signum() > 0) {
                            long l0 = e2dVar.l0();
                            e2dVar.l0 = !e2dVar.l0;
                            e2dVar.F0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (e2dVar.l0) {
                                m0 = e2dVar.h0(l0, j0);
                            } else {
                                m0 = e2d.m0(l0);
                            }
                            e2dVar.F.setAmountText(m0);
                            e2dVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        e2dVar.p0();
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
        j87 j87Var = new j87(0, true, false, null);
        j87Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = j87Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, ul.O(0.5f)));
        int i4 = svb.Zl;
        paint.setColor(getThemedColor(i4));
        j87Var.w = Integer.valueOf(getThemedColor(i4));
        this.Q.setPadding(ul.M(15.0f), ul.M(7.0f), ul.M(19.0f), ul.M(8.0f));
        this.Q.setBackground(j87Var);
        this.H = j87Var;
        this.Q.setTextSize(1, 14.0f);
        qwb.X(this.Q, i2, getResourceProvider());
        this.Q.setTypeface(ul.o());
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
        this.E.addView(this.Q, n0f.t(-2, -2, 49, 32, 12, 32, 0));
        this.Q.setOnClickListener(new View.OnClickListener(this) {
            public final e2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                e2d e2dVar = this.b;
                switch (b) {
                    case 0:
                        e2dVar.t0();
                        return;
                    case 1:
                        e2dVar.w0();
                        return;
                    case 2:
                        BigDecimal j0 = e2dVar.j0();
                        if (e2dVar.l0 || j0.signum() > 0) {
                            long l0 = e2dVar.l0();
                            e2dVar.l0 = !e2dVar.l0;
                            e2dVar.F0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (e2dVar.l0) {
                                m0 = e2dVar.h0(l0, j0);
                            } else {
                                m0 = e2d.m0(l0);
                            }
                            e2dVar.F.setAmountText(m0);
                            e2dVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        e2dVar.p0();
                        return;
                }
            }
        });
        b7f.b(this.Q, 0.02f, 1.2f);
        E0();
        db6 db6Var = new db6(context, this.resourceProvider);
        this.R = db6Var;
        qwb.X(db6Var, svb.q7, getResourceProvider());
        qwb.G(this.R, i3, getResourceProvider());
        this.R.setTextSize(1, 14.0f);
        this.R.setGravity(17);
        this.R.setTypeface(ul.o());
        this.R.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        B0(false);
        this.E.addView(this.R, n0f.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.a0.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(12.0f));
        this.a0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.S = textView4;
        qwb.X(textView4, i2, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setGravity(17);
        this.a0.addView(this.S, n0f.t(-1, -2, 55, 16, 0, 16, 0));
        this.T = new SpannableString(">");
        ro2 ro2Var4 = new ro2(2131232721, 0);
        ro2Var4.r = 0.0f;
        ro2Var4.s = ul.M(1.0f);
        SpannableString spannableString3 = this.T;
        spannableString3.setSpan(ro2Var4, 0, spannableString3.length(), 33);
        iy0 iy0Var = new iy0((byte) 11, context, this);
        this.U = iy0Var;
        qwb.X(iy0Var, i2, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
        this.U.setVisibility(8);
        this.a0.addView(this.U, n0f.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(fg6.M0(2131748523, null));
        this.V = spannableString4;
        spannableString4.setSpan(new of6(ul.M(80.0f), this.U), 0, this.V.length(), 33);
        g61 g61Var = new g61(getResourceProvider(), context, true);
        g61Var.setRoundRadius(24);
        this.e0 = g61Var;
        g61Var.setText(fg6.M0(2131742593, null));
        this.e0.setEnabled(false);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final e2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String m0;
                byte b = r2;
                e2d e2dVar = this.b;
                switch (b) {
                    case 0:
                        e2dVar.t0();
                        return;
                    case 1:
                        e2dVar.w0();
                        return;
                    case 2:
                        BigDecimal j0 = e2dVar.j0();
                        if (e2dVar.l0 || j0.signum() > 0) {
                            long l0 = e2dVar.l0();
                            e2dVar.l0 = !e2dVar.l0;
                            e2dVar.F0();
                            if (l0 <= 0) {
                                m0 = "";
                            } else if (e2dVar.l0) {
                                m0 = e2dVar.h0(l0, j0);
                            } else {
                                m0 = e2d.m0(l0);
                            }
                            e2dVar.F.setAmountText(m0);
                            e2dVar.I.setSelection(m0.length());
                            return;
                        }
                        return;
                    default:
                        e2dVar.p0();
                        return;
                }
            }
        });
        this.a0.addView(this.e0, n0f.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.a0, n0f.e(-1, -2, 87));
        C0();
        G0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.e4) {
            D0();
            C0();
        }
    }

    public final void f0() {
        try {
            ShapeDrawable shapeDrawable = this.G;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(svb.r1(0.08f, getThemedColor(svb.z6)));
                this.G.invalidateSelf();
                ao aoVar = this.O;
                if (aoVar != null) {
                    aoVar.invalidate();
                }
            }
            if (this.H != null) {
                int themedColor = getThemedColor(svb.Zl);
                this.H.c.setColor(themedColor);
                this.H.w = Integer.valueOf(themedColor);
                this.H.invalidateSelf();
                TextView textView = this.Q;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void g0() {
        d2d d2dVar = this.F;
        if (d2dVar != null) {
            d2dVar.getDiamondView().l(null);
        }
        jxa jxaVar = this.b0;
        if (jxaVar != null) {
            jxaVar.d();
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
        c D = c.D(this.currentAccount);
        D.h.f();
        double h = D.h.h();
        double d = qh7.s1(this.currentAccount).n4.k.i;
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
        v63 v63Var = c.D(this.currentAccount).h;
        TL_wallet.currencyRates f = v63Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, v63Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        d2d d2dVar;
        View view2;
        if (!z && this.u0 != null && (wallettransaction = this.r0) != null && wallettransaction.localMessageId != 0 && (d2dVar = this.F) != null) {
            c0d diamondView = d2dVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                rzc rzcVar = new rzc(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.u0, this.r0, runnable, null);
                this.v0 = rzcVar;
                return rzcVar.m;
            }
        }
        if (!z && this.s0 != null && this.r0 != null && this.F != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            q2d q2dVar = new q2d(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.s0, this.r0, runnable, null);
            this.t0 = q2dVar;
            return q2dVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.J = false;
        g0();
        rzc rzcVar = this.v0;
        if (rzcVar != null) {
            AnimatorSet animatorSet = rzcVar.m;
            if (!rzcVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    rzcVar.a(false);
                }
            }
            this.v0 = null;
        }
        q2d q2dVar = this.t0;
        if (q2dVar != null) {
            AnimatorSet animatorSet2 = q2dVar.m;
            if (!q2dVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    q2dVar.b();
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
        getNotificationCenter().n(this, yt7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.j0 = i4;
        if (this.a0 != null) {
            int max = Math.max(0, this.k0 - i4);
            this.a0.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(12.0f) + this.j0);
            if (this.w0 != max) {
                this.a0.animate().cancel();
                this.a0.animate().translationY(-max).setDuration(320L).setInterpolator(n63.h).start();
                this.w0 = max;
            }
        }
    }

    @Override
    public final zad onInsetsInternal(View view, zad zadVar) {
        this.k0 = zadVar.a.f(8).d;
        return super.onInsetsInternal(view, zadVar);
    }

    @Override
    public final void onPause() {
        g0();
        this.J = false;
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
            this.fragmentView.requestFocus();
            ul.v1(this.I);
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
            int themedColor = getThemedColor(svb.d6);
            LinearLayout linearLayout = this.a0;
            if (linearLayout != null && themedColor != this.x0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.x0 = themedColor;
                ((GradientDrawable) this.a0.getBackground()).setColors(new int[]{svb.r1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            if4.g(e, true);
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
        d2d d2dVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (d2dVar = this.F) != null && this.c0 < 1.0f) {
            d2dVar.getDiamondView().l(new s1d(this, (byte) 1));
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
        wyc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void q0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = qh7.s1(this.currentAccount).X1(Long.valueOf(walletuseraddress.user_id));
        }
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.h3.O(true);
        }
        C0();
        n1d n1dVar = this.w;
        if (n1dVar != null) {
            n1dVar.a(this.h, this.f);
        }
    }

    public final void r0(String str) {
        if (c.N(str)) {
            this.q0 = false;
            this.e0.setLoading(false);
        } else if (str != null) {
            this.q0 = false;
            this.e0.setLoading(false);
            h41.b0(this).f0(str, false);
        } else if (this.g0) {
            fp5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && f10.g(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof gw1) && eVar.getCurrentAccount() == this.currentAccount) {
                        gw1 gw1Var = (gw1) eVar;
                        if (gw1Var.a() == j && gw1Var.g4 == 0) {
                            this.u0 = gw1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.u0 == null) {
                    getNotificationCenter().k(yt7.u, Long.valueOf(j), Boolean.FALSE);
                    gw1 ga = gw1.ga(j);
                    ga.setCurrentAccount(this.currentAccount);
                    if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, ga)) {
                        finishFragment();
                        return;
                    }
                    this.u0 = ga;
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
            c D = c.D(this.currentAccount);
            if (D.O() && !c.b(D.y(), this.h) && this.f != null && TextUtils.isEmpty(this.n)) {
                return;
            }
            String str = this.h;
            String str2 = this.h0;
            if (this.i0) {
                bArr = n0();
            } else {
                bArr = null;
            }
            D.l(str, 0L, str2, bArr, new u1d(this, (byte) 1));
        }
    }

    public final void t0() {
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        int i;
        int i2;
        int M;
        boolean z3;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            if (this.k0 - this.j0 > ul.M(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = fg6.M0(2131742798, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            s52 s52Var = new s52(this, parentActivity);
            s52Var.setTextSize(1, 18.0f);
            qwb.X(s52Var, svb.j5, getResourceProvider());
            qwb.D(s52Var, svb.t5, getResourceProvider());
            s52Var.setHint(fg6.M0(2131742762, null));
            s52Var.setText(this.h0);
            s52Var.setSelection(s52Var.length());
            s52Var.setInputType(147457);
            s52Var.setMaxLines(5);
            s52Var.setImeOptions(6);
            qwb.F(s52Var, svb.k6, svb.l6, svb.p7, getResourceProvider());
            s52Var.setBackground(null);
            s52Var.setPadding(0, ul.M(10.0f), ul.M(48.0f), ul.M(10.0f));
            ni2 ni2Var = new ni2(1, getResourceProvider(), parentActivity);
            int i3 = svb.i6;
            kg0 f0 = svb.f0(svb.w0(i3, this.resourceProvider), 7, ul.M(12.0f));
            mwb M2 = qwb.M(i3);
            nvb nvbVar = this.resourceProvider;
            ni2Var.setBackground(f0);
            qwb.j(ni2Var, f0, null, M2, nvbVar);
            String M02 = fg6.M0(2131742669, null);
            if (this.i0 && n0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            ni2Var.e(M02, "", z2, false, false);
            ni2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (fg6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (fg6.a0) {
                i2 = ul.M(4.0f);
            } else {
                i2 = 0;
            }
            int M3 = ul.M(12.0f);
            if (fg6.a0) {
                M = 0;
            } else {
                M = ul.M(4.0f);
            }
            ni2Var.setPadding(i2, M3, M, ul.M(12.0f));
            if (n0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ni2Var.setEnabled(z3);
            ni2Var.setOnClickListener(new ee(ni2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(s52Var, n0f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(ni2Var, n0f.t(-1, -2, 83, 8, 0, 8, 0));
            wdVar.H = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            wdVar.a = ul.M(292.0f);
            alertDialog$Builder.g(fg6.M0(2131752563, null), new lec((byte) 10));
            alertDialog$Builder.j(fg6.M0(2131754479, null), new db8(this, s52Var, ni2Var, (byte) 24));
            wdVar.setOnShowListener(new wg(s52Var, (byte) 5));
            wdVar.setOnDismissListener(new yg8(this, (byte) 18));
            if (z) {
                wdVar.t(250L);
            } else {
                wdVar.show();
            }
            wdVar.k0 = false;
            View f = wdVar.f(-1);
            if ((f instanceof TextView) && !TextUtils.isEmpty(this.h0)) {
                s52Var.addTextChangedListener(new t52(s52Var, (TextView) f, (byte) 0));
            }
        }
    }

    public final void v0() {
        fp5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && f10.g(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof m2d) {
                    ((ActionBarLayout) parentLayout).c0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (iq1.o(2, fragmentStack) instanceof wyc) && ((e) iq1.o(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.s0 = (wyc) iq1.o(2, fragmentStack);
            } else {
                wyc wycVar = new wyc();
                wycVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, wycVar)) {
                    this.s0 = wycVar;
                }
            }
            finishFragment();
        }
    }

    public final void w0() {
        String m0;
        g61 g61Var = this.e0;
        if (g61Var.e0 && !g61Var.R) {
            c D = c.D(this.currentAccount);
            long l0 = l0();
            long A = D.A();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && l0 > 0) {
                long f = qh7.s1(this.currentAccount).n4.z0.f();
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
                    ul.C3(i, editTextBoldCursor, null);
                } else if (l0 > A) {
                    by0.APP_ERROR.a();
                    db6 db6Var = this.R;
                    int i2 = -this.p0;
                    this.p0 = i2;
                    ul.C3(i2, db6Var, null);
                } else {
                    long j = this.f0;
                    if (j >= 0 && l0 + j > A) {
                        l0 -= j;
                    }
                    boolean z = false;
                    this.J = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.I;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.K);
                        this.fragmentView.requestFocus();
                        ul.v1(this.I);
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
                        D.q0(user, str, j2, str2, bArr, null, null, new v1d(this, (byte) 0), new v1d(this, (byte) 1));
                        return;
                    }
                    String str3 = this.h0;
                    if (this.i0) {
                        bArr = n0();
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
                        wallettransaction.amount = l0;
                        ul.v1(this.I);
                        wyc.L0(getParentActivity(), getCurrentAccount(), wallettransaction, new w1d(this, D, l0, (byte) 0), new u1d(this, (byte) 3), n0(), null, getResourceProvider());
                        ul.f3(new s1d(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = l0;
                    D.l(this.h, j3, str3, bArr, new nf7(this, str3, z, D, j3));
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
        iy0 iy0Var = this.U;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        iy0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.U.getLayoutParams()).topMargin = Math.round(ul.M(4.0f) * f);
        this.U.requestLayout();
    }

    public e2d(String str) {
        this(uic.t0, str);
    }

    public e2d(TLRPC.User user) {
        this.s = 0L;
        this.K = new s1d(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                e2d e2dVar = e2d.this;
                Runnable runnable = e2dVar.K;
                if (z && e2dVar.J && (editTextBoldCursor = e2dVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    e2dVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.D(this.currentAccount).n0(user, new u1d(this, (byte) 2));
    }

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
    }
}
