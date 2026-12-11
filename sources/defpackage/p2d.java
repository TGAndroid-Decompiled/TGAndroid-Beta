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
public final class p2d extends thc implements nu7 {
    public LinearLayout E;
    public o2d F;
    public ShapeDrawable G;
    public b97 H;
    public EditTextBoldCursor I;
    public boolean J;
    public final Runnable K;
    public final ViewTreeObserver.OnWindowFocusChangeListener L;
    public SpannableString M;
    public SpannableString N;
    public io O;
    public TextView P;
    public TextView Q;
    public hc6 R;
    public TextView S;
    public SpannableString T;
    public ny0 U;
    public SpannableString V;
    public boolean W;
    public boolean X;
    public float Y;
    public ValueAnimator Z;
    public LinearLayout a0;
    public zxa b0;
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
    public hzc s0;
    public c3d t0;
    public hw1 u0;
    public b0d v0;
    public x1d w;
    public int w0;
    public h7 x;
    public int x0;
    public FrameLayout y;

    public p2d(int i, String str) {
        this.s = 0L;
        this.K = new c2d(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                p2d p2dVar = p2d.this;
                Runnable runnable = p2dVar.K;
                if (z && p2dVar.J && (editTextBoldCursor = p2dVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    p2dVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        t0();
        this.r = true;
        c.D(this.currentAccount).m0(new e2d(this, (byte) 0), str);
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

    public static int e0(p2d p2dVar) {
        return p2dVar.currentAccount;
    }

    public static int f0(p2d p2dVar) {
        return p2dVar.currentAccount;
    }

    public static int j0(BigDecimal bigDecimal) {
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

    public static String n0(long j) {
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
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setTitle(jh6.M0(2131742566, null));
        }
    }

    public final void C0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) jh6.M0(2131742653, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) jh6.M0(2131742707, null));
            spannableStringBuilder.append((CharSequence) " >");
            wo2 wo2Var = new wo2(2131232723, 0);
            float O = am.O(0.66f);
            wo2Var.r = 0.0f;
            wo2Var.s = O;
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new j41(this, (byte) 12), length, spannableStringBuilder.length(), 33);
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
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(r63.h).start();
    }

    public final void D0() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        CharSequence V;
        String n0;
        F0();
        if (this.I != null && this.e0 != null) {
            c D = c.D(this.currentAccount);
            long A = D.A();
            long m0 = m0();
            long f = li7.s1(this.currentAccount).n4.y0.f();
            int i = (m0 > 0L ? 1 : (m0 == 0L ? 0 : -1));
            if (i > 0 && m0 < f) {
                if (this.l0) {
                    n0 = i0(f, k0());
                } else {
                    n0 = n0(f);
                }
                this.F.setAmountText(n0);
                this.I.setSelection(n0.length());
                EditTextBoldCursor editTextBoldCursor = this.I;
                int i2 = -this.p0;
                this.p0 = i2;
                am.D3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && m0 <= A) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.I.getText()) && m0 > A) {
                z2 = true;
            } else {
                z2 = false;
            }
            C0(z2);
            long m02 = m0();
            DecimalFormat decimalFormat = this.n0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
                this.n0 = decimalFormat;
            }
            if (m02 > 0) {
                str = decimalFormat.format(BigDecimal.valueOf(m02, 9));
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
                V = jh6.M0(2131742570, null);
            } else {
                V = jh6.V(null, null, 2131742571, c.x(str));
            }
            l61Var2.i(V, true, true);
            this.e0.setEnabled(z);
            E0();
            G0();
            boolean z4 = this.l0;
            io ioVar = this.O;
            if (z4) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) this.N).append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                if (this.o0 == null) {
                    DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                    this.o0 = decimalFormat2;
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                }
                spannableStringBuilder.append((CharSequence) this.o0.format(BigDecimal.valueOf(m0).movePointLeft(9)));
                A0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
                spannableStringBuilder.append((CharSequence) " ");
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) jh6.M0(2131749263, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                ioVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M));
                return;
            }
            ioVar.setText(l0(D, m0));
        }
    }

    public final void E0() {
        boolean z;
        boolean z2;
        float f;
        if (this.S != null) {
            c D = c.D(this.currentAccount);
            this.S.setText(jh6.V(null, null, 2131742755, c.x(c.t(D.A(), false))));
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
                ny0 ny0Var = this.U;
                if (i >= 0) {
                    ny0Var.setText(jh6.V(null, null, 2131742641, c.w(j, false)));
                } else {
                    ny0Var.setText(jh6.V(null, null, 2131742641, this.V));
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
            this.Z.setInterpolator(r63.h);
            this.Z.addUpdateListener(new pmb(this, (byte) 28));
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
            if (m0() <= 0 && this.Q.getVisibility() != 0) {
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
                    public final p2d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        p2d p2dVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = p2dVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = p2dVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                r63 r63Var = r63.h;
                duration.setInterpolator(r63Var).start();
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
                    public final p2d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        p2d p2dVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = p2dVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = p2dVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(r63Var).start();
            }
        }
    }

    public final void G0() {
        this.F.d(c.D(this.currentAccount), this.l0);
    }

    public final void H0() {
        boolean z;
        float f = this.c0;
        float f2 = 1.0f - f;
        float max = Math.max(this.d0, Math.max(0.0f, Math.min(1.0f, f)));
        this.d0 = max;
        float f3 = 1.0f - max;
        o2d o2dVar = this.F;
        float f4 = this.c0;
        if (this.b0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        o2dVar.e(f4, max, z);
        this.F.setTranslationY((((this.x.getHeight() / 2.0f) - this.F.getTop()) - (this.F.getHeight() / 2.0f)) * f2);
        this.O.setAlpha(this.d0);
        this.O.setTranslationY(am.M(16.0f) * f3);
        this.y.setAlpha(this.d0);
        this.y.setTranslationY(am.M(16.0f) * f3);
        this.a0.setAlpha(this.d0);
        for (int i = 0; i < this.a0.getChildCount(); i++) {
            this.a0.getChildAt(i).setTranslationY(am.M(24.0f) * f3);
        }
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131742566, null);
    }

    @Override
    public final View createView(Context context) {
        BigDecimal stripTrailingZeros;
        View createView = super.createView(context);
        this.fragmentView = createView;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = jwb.d6;
        hxb.h(i, getResourceProvider(), view);
        hxb.h(i, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        t7 a = this.actionBar.x().a(1, 2131231250);
        a.setContentDescription(jh6.M0(2131754834, null));
        a.e(2, 2131232054, jh6.M0(2131742707, null));
        a.e(3, 2131231786, jh6.M0(2131742775, null));
        this.actionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 27));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        x1d x1dVar = new x1d(this.resourceProvider, context, new c2d(this, (byte) 5), new c2d(this, (byte) 6));
        this.w = x1dVar;
        frameLayout.addView(x1dVar, b1f.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        x1d x1dVar2 = this.w;
        if (x1dVar2 != null) {
            x1dVar2.a(this.h, this.f);
        }
        h7 h7Var = new h7(this, context);
        this.x = h7Var;
        h7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, b1f.e(-1, -2, 17));
        o2d o2dVar = new o2d(0, getResourceProvider(), context);
        this.F = o2dVar;
        if (o2dVar.getDiamondView().f == null) {
            this.d0 = 1.0f;
            this.c0 = 1.0f;
        }
        this.x.addView(this.F, b1f.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.F.getEditText();
        this.I = editText;
        editText.setFilters(new InputFilter[]{new l52(this, (byte) 3)});
        this.I.setImeOptions(33554438);
        this.I.setOnEditorActionListener(new ckc(this, (byte) 2));
        this.I.addTextChangedListener(new rl6(this, (byte) 28));
        long j = this.s;
        if (j > 0) {
            o2d o2dVar2 = this.F;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            o2dVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.I;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.M = new SpannableString("⇅");
        wo2 wo2Var = new wo2(2131232850, 0);
        wo2Var.x = 0.72f;
        SpannableString spannableString = this.M;
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        this.N = new SpannableString("G");
        wo2 wo2Var2 = new wo2(2131232854, 0);
        wo2Var2.d = false;
        SpannableString spannableString2 = this.N;
        spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 33);
        io ioVar = new io(context, false, true, true, true, true);
        this.O = ioVar;
        ioVar.c.m(0.35f, 320L, 3.5f, r63.h);
        this.O.setScaleProperty(0.25f);
        this.O.setText(l0(c.D(this.currentAccount), 0L));
        io ioVar2 = this.O;
        int i2 = jwb.z6;
        dxb p = hxb.p(i, i2);
        hxb.m(ioVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.O.setTextSize(am.M(14.0f));
        this.O.setTypeface(am.q1("fonts/gram.ttf"));
        this.O.setGravity(17);
        this.O.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        this.O.setAllowCancel(true);
        int r1 = jwb.r1(0.08f, getThemedColor(i2));
        io ioVar3 = this.O;
        ShapeDrawable b0 = jwb.b0(am.M(14.0f), r1);
        this.G = b0;
        ioVar3.setSizeableBackground(b0);
        this.x.addView(this.O, b1f.t(-2, 28, 49, 0, 8, 0, 0));
        n7f.a(this.O);
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final p2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String n0;
                byte b = r2;
                p2d p2dVar = this.b;
                switch (b) {
                    case 0:
                        p2dVar.u0();
                        return;
                    case 1:
                        p2dVar.x0();
                        return;
                    case 2:
                        BigDecimal k0 = p2dVar.k0();
                        if (p2dVar.l0 || k0.signum() > 0) {
                            long m0 = p2dVar.m0();
                            p2dVar.l0 = !p2dVar.l0;
                            p2dVar.G0();
                            if (m0 <= 0) {
                                n0 = "";
                            } else if (p2dVar.l0) {
                                n0 = p2dVar.i0(m0, k0);
                            } else {
                                n0 = p2d.n0(m0);
                            }
                            p2dVar.F.setAmountText(n0);
                            p2dVar.I.setSelection(n0.length());
                            return;
                        }
                        return;
                    default:
                        p2dVar.q0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, b1f.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.E, b1f.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.P;
        int i3 = jwb.Di;
        hxb.X(textView2, i3, getResourceProvider());
        hxb.R(this.P, jwb.Z(jwb.r1(0.1f, getThemedColor(i3)), jwb.r1(0.25f, getThemedColor(i3)), 14, 14), hxb.K(0.1f, i3), hxb.K(0.25f, i3), getResourceProvider());
        this.P.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        this.P.setGravity(17);
        this.P.setTypeface(am.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131742707, null));
        spannableStringBuilder.append((CharSequence) " >");
        wo2 wo2Var3 = new wo2(2131232723, 0);
        float O = am.O(0.66f);
        wo2Var3.r = 0.0f;
        wo2Var3.s = O;
        spannableStringBuilder.setSpan(wo2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.P.setText(spannableStringBuilder);
        this.y.addView(this.P, b1f.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        n7f.a(this.P);
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final p2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String n0;
                byte b = r2;
                p2d p2dVar = this.b;
                switch (b) {
                    case 0:
                        p2dVar.u0();
                        return;
                    case 1:
                        p2dVar.x0();
                        return;
                    case 2:
                        BigDecimal k0 = p2dVar.k0();
                        if (p2dVar.l0 || k0.signum() > 0) {
                            long m0 = p2dVar.m0();
                            p2dVar.l0 = !p2dVar.l0;
                            p2dVar.G0();
                            if (m0 <= 0) {
                                n0 = "";
                            } else if (p2dVar.l0) {
                                n0 = p2dVar.i0(m0, k0);
                            } else {
                                n0 = p2d.n0(m0);
                            }
                            p2dVar.F.setAmountText(n0);
                            p2dVar.I.setSelection(n0.length());
                            return;
                        }
                        return;
                    default:
                        p2dVar.q0();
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
        b97 b97Var = new b97(0, true, false, null);
        b97Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = b97Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, am.O(0.5f)));
        int i4 = jwb.Zl;
        paint.setColor(getThemedColor(i4));
        b97Var.w = Integer.valueOf(getThemedColor(i4));
        this.Q.setPadding(am.M(15.0f), am.M(7.0f), am.M(19.0f), am.M(8.0f));
        this.Q.setBackground(b97Var);
        this.H = b97Var;
        this.Q.setTextSize(1, 14.0f);
        hxb.X(this.Q, i2, getResourceProvider());
        this.Q.setTypeface(am.o());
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
        this.E.addView(this.Q, b1f.t(-2, -2, 49, 32, 12, 32, 0));
        this.Q.setOnClickListener(new View.OnClickListener(this) {
            public final p2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String n0;
                byte b = r2;
                p2d p2dVar = this.b;
                switch (b) {
                    case 0:
                        p2dVar.u0();
                        return;
                    case 1:
                        p2dVar.x0();
                        return;
                    case 2:
                        BigDecimal k0 = p2dVar.k0();
                        if (p2dVar.l0 || k0.signum() > 0) {
                            long m0 = p2dVar.m0();
                            p2dVar.l0 = !p2dVar.l0;
                            p2dVar.G0();
                            if (m0 <= 0) {
                                n0 = "";
                            } else if (p2dVar.l0) {
                                n0 = p2dVar.i0(m0, k0);
                            } else {
                                n0 = p2d.n0(m0);
                            }
                            p2dVar.F.setAmountText(n0);
                            p2dVar.I.setSelection(n0.length());
                            return;
                        }
                        return;
                    default:
                        p2dVar.q0();
                        return;
                }
            }
        });
        n7f.b(this.Q, 0.02f, 1.2f);
        F0();
        hc6 hc6Var = new hc6(context, this.resourceProvider);
        this.R = hc6Var;
        hxb.X(hc6Var, jwb.q7, getResourceProvider());
        hxb.G(this.R, i3, getResourceProvider());
        this.R.setTextSize(1, 14.0f);
        this.R.setGravity(17);
        this.R.setTypeface(am.o());
        this.R.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        C0(false);
        this.E.addView(this.R, b1f.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.a0.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(12.0f));
        this.a0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.S = textView4;
        hxb.X(textView4, i2, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setGravity(17);
        this.a0.addView(this.S, b1f.t(-1, -2, 55, 16, 0, 16, 0));
        this.T = new SpannableString(">");
        wo2 wo2Var4 = new wo2(2131232723, 0);
        wo2Var4.r = 0.0f;
        wo2Var4.s = am.M(1.0f);
        SpannableString spannableString3 = this.T;
        spannableString3.setSpan(wo2Var4, 0, spannableString3.length(), 33);
        ny0 ny0Var = new ny0((byte) 11, context, this);
        this.U = ny0Var;
        hxb.X(ny0Var, i2, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setPadding(0, am.M(4.0f), 0, am.M(4.0f));
        this.U.setVisibility(8);
        this.a0.addView(this.U, b1f.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(jh6.M0(2131748506, null));
        this.V = spannableString4;
        spannableString4.setSpan(new sg6(am.M(80.0f), this.U), 0, this.V.length(), 33);
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.e0 = l61Var;
        l61Var.setText(jh6.M0(2131742570, null));
        this.e0.setEnabled(false);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final p2d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String n0;
                byte b = r2;
                p2d p2dVar = this.b;
                switch (b) {
                    case 0:
                        p2dVar.u0();
                        return;
                    case 1:
                        p2dVar.x0();
                        return;
                    case 2:
                        BigDecimal k0 = p2dVar.k0();
                        if (p2dVar.l0 || k0.signum() > 0) {
                            long m0 = p2dVar.m0();
                            p2dVar.l0 = !p2dVar.l0;
                            p2dVar.G0();
                            if (m0 <= 0) {
                                n0 = "";
                            } else if (p2dVar.l0) {
                                n0 = p2dVar.i0(m0, k0);
                            } else {
                                n0 = p2d.n0(m0);
                            }
                            p2dVar.F.setAmountText(n0);
                            p2dVar.I.setSelection(n0.length());
                            return;
                        }
                        return;
                    default:
                        p2dVar.q0();
                        return;
                }
            }
        });
        this.a0.addView(this.e0, b1f.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.a0, b1f.e(-1, -2, 87));
        D0();
        H0();
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.e4) {
            E0();
            D0();
        }
    }

    public final void g0() {
        try {
            ShapeDrawable shapeDrawable = this.G;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(jwb.r1(0.08f, getThemedColor(jwb.z6)));
                this.G.invalidateSelf();
                io ioVar = this.O;
                if (ioVar != null) {
                    ioVar.invalidate();
                }
            }
            if (this.H != null) {
                int themedColor = getThemedColor(jwb.Zl);
                this.H.c.setColor(themedColor);
                this.H.w = Integer.valueOf(themedColor);
                this.H.invalidateSelf();
                TextView textView = this.Q;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void h0() {
        o2d o2dVar = this.F;
        if (o2dVar != null) {
            o2dVar.getDiamondView().l(null);
        }
        zxa zxaVar = this.b0;
        if (zxaVar != null) {
            zxaVar.d();
        }
        this.c0 = 1.0f;
        if (this.F != null) {
            H0();
        }
    }

    public final String i0(long j, BigDecimal bigDecimal) {
        int i;
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        TL_wallet.currencyRate p0 = p0();
        if (p0 != null) {
            i = p0.exp;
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
        int j0 = j0(bigDecimal);
        if (scale.scale() > j0) {
            scale = scale.setScale(j0, RoundingMode.DOWN);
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

    public final BigDecimal k0() {
        c D = c.D(this.currentAccount);
        D.h.f();
        double h = D.h.h();
        double d = li7.s1(this.currentAccount).n4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    public final SpannableStringBuilder l0(c cVar, long j) {
        char c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.q(j, false));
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

    public final long m0() {
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            BigDecimal v0 = v0(editTextBoldCursor.getText().toString());
            if (this.l0) {
                BigDecimal k0 = k0();
                if (k0.signum() <= 0) {
                    return 0L;
                }
                v0 = v0.divide(k0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
            }
            BigInteger bigInteger = v0.movePointRight(9).toBigInteger();
            if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
                return Long.MAX_VALUE;
            }
            return bigInteger.longValue();
        }
        return 0L;
    }

    public final byte[] o0() {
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
        o2d o2dVar;
        View view2;
        if (!z && this.u0 != null && (wallettransaction = this.r0) != null && wallettransaction.localMessageId != 0 && (o2dVar = this.F) != null) {
            m0d diamondView = o2dVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                b0d b0dVar = new b0d(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.u0, this.r0, runnable, null);
                this.v0 = b0dVar;
                return b0dVar.m;
            }
        }
        if (!z && this.s0 != null && this.r0 != null && this.F != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            c3d c3dVar = new c3d(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.s0, this.r0, runnable, null);
            this.t0 = c3dVar;
            return c3dVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.J = false;
        h0();
        b0d b0dVar = this.v0;
        if (b0dVar != null) {
            AnimatorSet animatorSet = b0dVar.m;
            if (!b0dVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    b0dVar.a(false);
                }
            }
            this.v0 = null;
        }
        c3d c3dVar = this.t0;
        if (c3dVar != null) {
            AnimatorSet animatorSet2 = c3dVar.m;
            if (!c3dVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    c3dVar.b();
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
        getNotificationCenter().n(this, ru7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.j0 = i4;
        if (this.a0 != null) {
            int max = Math.max(0, this.k0 - i4);
            this.a0.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(12.0f) + this.j0);
            if (this.w0 != max) {
                this.a0.animate().cancel();
                this.a0.animate().translationY(-max).setDuration(320L).setInterpolator(r63.h).start();
                this.w0 = max;
            }
        }
    }

    @Override
    public final kbd onInsetsInternal(View view, kbd kbdVar) {
        this.k0 = kbdVar.a.f(8).d;
        return super.onInsetsInternal(view, kbdVar);
    }

    @Override
    public final void onPause() {
        h0();
        this.J = false;
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
            this.fragmentView.requestFocus();
            am.w1(this.I);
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
            g0();
            int themedColor = getThemedColor(jwb.d6);
            LinearLayout linearLayout = this.a0;
            if (linearLayout != null && themedColor != this.x0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.x0 = themedColor;
                ((GradientDrawable) this.a0.getBackground()).setColors(new int[]{jwb.r1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
        o2d o2dVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (o2dVar = this.F) != null && this.c0 < 1.0f) {
            o2dVar.getDiamondView().l(new c2d(this, (byte) 1));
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
        z63 z63Var = c.D(this.currentAccount).h;
        TL_wallet.currencyRates f = z63Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, z63Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public final void q0() {
        hzc.P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void r0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = li7.s1(this.currentAccount).X1(Long.valueOf(walletuseraddress.user_id));
        }
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.h3.O(true);
        }
        D0();
        x1d x1dVar = this.w;
        if (x1dVar != null) {
            x1dVar.a(this.h, this.f);
        }
    }

    public final void s0(String str) {
        if (c.N(str)) {
            this.q0 = false;
            this.e0.setLoading(false);
        } else if (str != null) {
            this.q0 = false;
            this.e0.setLoading(false);
            m41.b0(this).f0(str, false);
        } else if (this.g0) {
            iq5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && j10.g(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof hw1) && eVar.getCurrentAccount() == this.currentAccount) {
                        hw1 hw1Var = (hw1) eVar;
                        if (hw1Var.a() == j && hw1Var.g4 == 0) {
                            this.u0 = hw1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).b0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.u0 == null) {
                    getNotificationCenter().k(ru7.u, Long.valueOf(j), Boolean.FALSE);
                    hw1 ha = hw1.ha(j);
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
            w0();
        }
    }

    public final void t0() {
        byte[] bArr;
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.f0 = -1L;
            E0();
            c D = c.D(this.currentAccount);
            if (D.O() && !c.b(D.y(), this.h) && this.f != null && TextUtils.isEmpty(this.n)) {
                return;
            }
            String str = this.h;
            String str2 = this.h0;
            if (this.i0) {
                bArr = o0();
            } else {
                bArr = null;
            }
            D.l(str, 0L, str2, bArr, new e2d(this, (byte) 1));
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
            if (this.k0 - this.j0 > am.M(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = jh6.M0(2131742775, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            s52 s52Var = new s52(this, parentActivity);
            s52Var.setTextSize(1, 18.0f);
            hxb.X(s52Var, jwb.j5, getResourceProvider());
            hxb.D(s52Var, jwb.t5, getResourceProvider());
            s52Var.setHint(jh6.M0(2131742739, null));
            s52Var.setText(this.h0);
            s52Var.setSelection(s52Var.length());
            s52Var.setInputType(147457);
            s52Var.setMaxLines(5);
            s52Var.setImeOptions(6);
            hxb.F(s52Var, jwb.k6, jwb.l6, jwb.p7, getResourceProvider());
            s52Var.setBackground(null);
            s52Var.setPadding(0, am.M(10.0f), am.M(48.0f), am.M(10.0f));
            ri2 ri2Var = new ri2(1, getResourceProvider(), parentActivity);
            int i3 = jwb.i6;
            pg0 f0 = jwb.f0(jwb.w0(i3, this.resourceProvider), 7, am.M(12.0f));
            dxb M2 = hxb.M(i3);
            ewb ewbVar = this.resourceProvider;
            ri2Var.setBackground(f0);
            hxb.j(ri2Var, f0, null, M2, ewbVar);
            String M02 = jh6.M0(2131742646, null);
            if (this.i0 && o0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            ri2Var.e(M02, "", z2, false, false);
            ri2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (jh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            ri2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (jh6.a0) {
                i2 = am.M(4.0f);
            } else {
                i2 = 0;
            }
            int M3 = am.M(12.0f);
            if (jh6.a0) {
                M = 0;
            } else {
                M = am.M(4.0f);
            }
            ri2Var.setPadding(i2, M3, M, am.M(12.0f));
            if (o0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ri2Var.setEnabled(z3);
            ri2Var.setOnClickListener(new ke(ri2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(s52Var, b1f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(ri2Var, b1f.t(-1, -2, 83, 8, 0, 8, 0));
            ceVar.H = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            ceVar.a = am.M(292.0f);
            alertDialog$Builder.g(jh6.M0(2131752564, null), new odc((byte) 11));
            alertDialog$Builder.j(jh6.M0(2131754479, null), new zb8(this, s52Var, ri2Var, (byte) 24));
            ceVar.setOnShowListener(new bh(s52Var, (byte) 5));
            ceVar.setOnDismissListener(new uh8(this, (byte) 18));
            if (z) {
                ceVar.r(250L);
            } else {
                ceVar.show();
            }
            ceVar.k0 = false;
            View d = ceVar.d(-1);
            if ((d instanceof TextView) && !TextUtils.isEmpty(this.h0)) {
                s52Var.addTextChangedListener(new t52(s52Var, (TextView) d, (byte) 0));
            }
        }
    }

    public final void w0() {
        iq5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && j10.g(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof x2d) {
                    ((ActionBarLayout) parentLayout).b0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (kq1.o(2, fragmentStack) instanceof hzc) && ((e) kq1.o(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.s0 = (hzc) kq1.o(2, fragmentStack);
            } else {
                hzc hzcVar = new hzc();
                hzcVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, hzcVar)) {
                    this.s0 = hzcVar;
                }
            }
            finishFragment();
        }
    }

    public final void x0() {
        String n0;
        l61 l61Var = this.e0;
        if (l61Var.e0 && !l61Var.R) {
            c D = c.D(this.currentAccount);
            long m0 = m0();
            long A = D.A();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && m0 > 0) {
                long f = li7.s1(this.currentAccount).n4.y0.f();
                byte[] bArr = null;
                if (m0 < f) {
                    if (this.l0) {
                        n0 = i0(f, k0());
                    } else {
                        n0 = n0(f);
                    }
                    this.F.setAmountText(n0);
                    this.I.setSelection(n0.length());
                    EditTextBoldCursor editTextBoldCursor = this.I;
                    int i = -this.p0;
                    this.p0 = i;
                    am.D3(i, editTextBoldCursor, null);
                } else if (m0 > A) {
                    gy0.APP_ERROR.a();
                    hc6 hc6Var = this.R;
                    int i2 = -this.p0;
                    this.p0 = i2;
                    am.D3(i2, hc6Var, null);
                } else {
                    long j = this.f0;
                    if (j >= 0 && m0 + j > A) {
                        m0 -= j;
                    }
                    boolean z = false;
                    this.J = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.I;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.K);
                        this.fragmentView.requestFocus();
                        am.w1(this.I);
                    }
                    this.e0.setLoading(true);
                    this.r0 = null;
                    if (this.f != null && TextUtils.isEmpty(this.n)) {
                        this.q0 = true;
                        TLRPC.User user = this.f;
                        long j2 = m0;
                        String str = this.h;
                        String str2 = this.h0;
                        if (this.i0) {
                            bArr = o0();
                        }
                        D.q0(user, str, j2, str2, bArr, null, null, new f2d(this, (byte) 0), new f2d(this, (byte) 1));
                        return;
                    }
                    String str3 = this.h0;
                    if (this.i0) {
                        bArr = o0();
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
                        wallettransaction.amount = m0;
                        am.w1(this.I);
                        hzc.M0(getParentActivity(), getCurrentAccount(), wallettransaction, new g2d(this, D, m0, (byte) 0), new e2d(this, (byte) 3), o0(), null, getResourceProvider());
                        am.g3(new c2d(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = m0;
                    D.l(this.h, j3, str3, bArr, new gg7(this, str3, z, D, j3));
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
        ny0 ny0Var = this.U;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        ny0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.U.getLayoutParams()).topMargin = Math.round(am.M(4.0f) * f);
        this.U.requestLayout();
    }

    public p2d(String str) {
        this(djc.t0, str);
    }

    public p2d(TLRPC.User user) {
        this.s = 0L;
        this.K = new c2d(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                p2d p2dVar = p2d.this;
                Runnable runnable = p2dVar.K;
                if (z && p2dVar.J && (editTextBoldCursor = p2dVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    p2dVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.D(this.currentAccount).n0(user, new e2d(this, (byte) 2));
    }

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
    }
}
