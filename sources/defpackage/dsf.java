package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class dsf extends q4f implements uv7 {
    public kd6 H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public TextView L;
    public v61 M;
    public boolean N;
    public String O;
    public boolean P;
    public boolean Q;
    public int S;
    public int T;
    public int U;
    public long V;
    public boolean X;
    public DecimalFormat a0;
    public boolean b0;
    public final boolean e;
    public mrf f;
    public EditTextBoldCursor h;
    public oje n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int R = 6;
    public final ec W = new ec(this, (byte) 16);
    public final ehf Y = new ehf(this, (byte) 22);
    public final crf Z = new crf(this, (byte) 1);

    public dsf(boolean z) {
        this.e = z;
    }

    public static int l0(dsf dsfVar) {
        return dsfVar.currentAccount;
    }

    public static void n0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new rgf(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String q0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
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

    public final void A0() {
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int M = nm.M(8.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.r.setLayoutParams(layoutParams);
            }
        }
    }

    public final SpannableStringBuilder B0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131742580, null));
        spannableStringBuilder.append((CharSequence) " >");
        so2 so2Var = new so2(2131232728, 0);
        float O = nm.O(0.66f);
        so2Var.r = 0.0f;
        so2Var.s = O;
        spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new r41(this, (byte) 15), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final View createView(Context context) {
        int i;
        View createView = super.createView(context);
        this.fragmentView = createView;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i2 = aje.X5;
        cke.h(i2, getResourceProvider(), view);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = nm.M(22.0f);
        int i3 = aje.U6;
        ShapeDrawable Z = aje.Z(M, getThemedColor(i3));
        yje M2 = cke.M(i3);
        wie resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Z);
        cke.j(frameLayout2, Z, M2, null, resourceProvider);
        frameLayout.addView(this.r, nqh.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        A0();
        ImageView g = gsf.g(context, 40);
        this.s = g;
        this.r.addView(g, nqh.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, nqh.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(nm.o());
        cke.X(this.w, aje.A6, getResourceProvider());
        linearLayout.addView(this.w, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i4 = aje.t6;
        cke.X(textView3, i4, getResourceProvider());
        linearLayout.addView(this.x, nqh.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232197);
        cke.s(imageView, i4, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i5 = aje.c6;
        wu9 d0 = aje.d0(getThemedColor(i5), 1, -1);
        yje M3 = cke.M(i5);
        wie resourceProvider2 = getResourceProvider();
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new lde(this, context, (byte) 22));
        this.r.addView(imageView, nqh.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        oje ojeVar = new oje((byte) 24, context, this);
        this.n = ojeVar;
        ojeVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, nqh.e(-1, -2, 17));
        mrf mrfVar = new mrf(0, getResourceProvider(), context);
        this.f = mrfVar;
        this.n.addView(mrfVar, nqh.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.F(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new cx1((byte) 1)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new o2f(this, (byte) 4));
        this.h.addTextChangedListener(new e2f(this, (byte) 7));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(nm.r1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        cke.Y(this.y, cke.p(i2, i4), getResourceProvider());
        this.y.setBackground(aje.Z(nm.M(14.0f), aje.q1(0.08f, getThemedColor(i4))));
        this.n.addView(this.y, nqh.t(-2, 28, 49, 0, 8, 0, 0));
        kd6 kd6Var = new kd6(context, getResourceProvider());
        this.H = kd6Var;
        cke.X(kd6Var, aje.k7, getResourceProvider());
        kd6 kd6Var2 = this.H;
        int i6 = aje.xi;
        cke.G(kd6Var2, i6, getResourceProvider());
        this.H.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        this.H.setTypeface(nm.o());
        this.H.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        this.H.setAlpha(0.0f);
        this.n.addView(this.H, nqh.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(1);
        this.I.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        this.I.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, getThemedColor(i2)), getThemedColor(i2), getThemedColor(i2)}));
        TextView textView5 = new TextView(context);
        this.J = textView5;
        textView5.setTextSize(1, 15.0f);
        this.J.setGravity(17);
        this.J.setPadding(nm.M(10.0f), nm.M(4.0f), nm.M(10.0f), nm.M(4.0f));
        cke.X(this.J, i6, getResourceProvider());
        TextView textView6 = this.J;
        if (this.e) {
            i = 2131742329;
        } else {
            i = 2131742430;
        }
        textView6.setText(ki6.M0(i, null));
        cxh.a(this.J);
        this.J.setOnClickListener(new View.OnClickListener(this) {
            public final dsf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dsf dsfVar = this.b;
                switch (b) {
                    case 0:
                        dsfVar.o0();
                        return;
                    default:
                        dsfVar.w0();
                        return;
                }
            }
        });
        TextView l = g59.l(this.I, this.J, nqh.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.K = l;
        l.setTextSize(1, 14.0f);
        this.K.setGravity(17);
        cke.X(this.K, i4, getResourceProvider());
        TextView l2 = g59.l(this.I, this.K, nqh.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.L = l2;
        l2.setTextSize(1, 13.0f);
        this.L.setGravity(17);
        cke.X(this.L, i4, getResourceProvider());
        this.L.setText(ki6.M0(2131742373, null));
        this.L.setVisibility(8);
        this.I.addView(this.L, nqh.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        v61 v61Var = new v61(getResourceProvider(), context, true);
        v61Var.setRoundRadius(24);
        this.M = v61Var;
        v61Var.setOnClickListener(new View.OnClickListener(this) {
            public final dsf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dsf dsfVar = this.b;
                switch (b) {
                    case 0:
                        dsfVar.o0();
                        return;
                    default:
                        dsfVar.w0();
                        return;
                }
            }
        });
        this.I.addView(this.M, nqh.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.I, nqh.e(-1, -2, 87));
        z0();
        di0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new ci0(this, frameLayout, (byte) 12);
        this.simpleActionBar.setButtonsGlassColorProvider(ksg.l(i2, 808661811, getResourceProvider()));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.i4 && i != yv7.k4) {
            return;
        }
        if (this.N && !this.P && this.h != null && t0() > 0 && !TextUtils.equals(this.O, q0(t0()))) {
            o0();
        } else {
            z0();
        }
    }

    @Override
    public final int getSimpleGlassBackgroundColorKey() {
        return aje.X5;
    }

    @Override
    public final CharSequence i0() {
        int i;
        if (this.e) {
            i = 2131742320;
        } else {
            i = 2131742422;
        }
        return ki6.M0(i, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final long m0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = u0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void o0() {
        long t0 = t0();
        if (t0 <= 0) {
            oy0.APP_ERROR.a();
            return;
        }
        String q0 = q0(t0);
        this.O = q0;
        this.f.setAmountText(q0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.N = true;
        z0();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, yv7.i4);
        getNotificationCenter().a(this, yv7.k4);
        this.V = SystemClock.elapsedRealtime();
        za5.e(this.currentAccount).k(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.i4);
        getNotificationCenter().n(this, yv7.k4);
        if (this.P) {
            za5.e(this.currentAccount).a();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        A0();
        if (this.I != null) {
            int max = Math.max(0, this.T - this.S);
            this.I.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f) + this.S);
            if (this.U != max) {
                this.I.animate().cancel();
                this.I.animate().translationY(-max).setDuration(320L).setInterpolator(h63.h).start();
                this.U = max;
            }
        }
    }

    @Override
    public final g0g onInsetsInternal(View view, g0g g0gVar) {
        this.T = g0gVar.a.f(8).d;
        return super.onInsetsInternal(view, g0gVar);
    }

    @Override
    public final void onPause() {
        if (this.P && za5.e(this.currentAccount).a()) {
            this.P = false;
            z0();
        }
        p0();
        super.onPause();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && (editTextBoldCursor = this.h) != null) {
            editTextBoldCursor.requestFocus();
            this.X = true;
            EditTextBoldCursor editTextBoldCursor2 = this.h;
            if (editTextBoldCursor2 != null) {
                ehf ehfVar = this.Y;
                editTextBoldCursor2.removeCallbacks(ehfVar);
                this.h.post(ehfVar);
            }
        }
    }

    public final void p0() {
        this.X = false;
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return;
        }
        editTextBoldCursor.removeCallbacks(this.Y);
        this.fragmentView.requestFocus();
        nm.x1(this.h);
    }

    public final void r0(Context context) {
        p0();
        gsf.i(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void s0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.P(str)) {
            this.P = false;
            z0();
        } else if (str != null) {
            this.P = false;
            z0();
            char c = 65535;
            switch (str.hashCode()) {
                case -2129816984:
                    if (str.equals("WALLET_STAKING_DEPOSITS_CLOSED")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1687547353:
                    if (str.equals("WALLET_STAKING_BUSY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1565780446:
                    if (str.equals("WALLET_STAKING_PREPARED_MISMATCH")) {
                        c = 2;
                        break;
                    }
                    break;
                case -493888359:
                    if (str.equals("WALLET_UNSTAKE_AMOUNT_TOO_SMALL")) {
                        c = 3;
                        break;
                    }
                    break;
                case -456249281:
                    if (str.equals("WALLET_CREATING")) {
                        c = 4;
                        break;
                    }
                    break;
                case -175711421:
                    if (str.equals("WALLET_STAKING_BALANCE_LOW")) {
                        c = 5;
                        break;
                    }
                    break;
                case 189003327:
                    if (str.equals("WALLET_STAKING_POOL_UNREACHABLE")) {
                        c = 6;
                        break;
                    }
                    break;
                case 266232896:
                    if (str.equals("WALLET_STAKE_AMOUNT_TOO_SMALL")) {
                        c = 7;
                        break;
                    }
                    break;
                case 533675089:
                    if (str.equals("WALLET_STAKING_TRANSFER_PENDING")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 704326570:
                    if (str.equals("WALLET_STAKING_DISABLED")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 757830847:
                    if (str.equals("WALLET_STAKING_NOTHING")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 890786357:
                    if (str.equals("WALLET_STAKING_POOL_HALTED")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1149363434:
                    if (str.equals("WALLET_UNAVAILABLE")) {
                        c = '\f';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    M0 = ki6.M0(2131742414, null);
                    break;
                case 1:
                    M0 = ki6.M0(2131742373, null);
                    break;
                case 2:
                    M0 = ki6.M0(2131742411, null);
                    break;
                case 3:
                    M0 = ki6.M0(2131742317, null);
                    break;
                case 4:
                    M0 = ki6.M0(2131749487, null);
                    break;
                case 5:
                    M0 = ki6.M0(2131742415, null);
                    break;
                case 6:
                    M0 = ki6.M0(2131742408, null);
                    break;
                case 7:
                    M0 = ki6.M0(2131742409, null);
                    break;
                case '\b':
                    M0 = ki6.M0(2131742372, null);
                    break;
                case '\t':
                    M0 = ki6.M0(2131742413, null);
                    break;
                case '\n':
                    M0 = ki6.M0(2131742410, null);
                    break;
                case 11:
                    M0 = ki6.M0(2131742412, null);
                    break;
                case '\f':
                    M0 = ki6.M0(2131742407, null);
                    break;
                default:
                    M0 = null;
                    break;
            }
            if (M0 != null) {
                u41.b0(this).t(M0, null).j();
            } else {
                u41.b0(this).f0(str, false);
            }
            za5.e(this.currentAccount).k(true);
        } else {
            if (this.e) {
                if (z) {
                    V = ki6.M0(2131742318, null);
                } else {
                    V = ki6.V(null, null, 2131742316, c.y(j, false));
                }
            } else {
                if (z) {
                    j = t0();
                }
                V = ki6.V(null, null, 2131742383, c.y(j, false));
            }
            finishFragment();
            u41.Y().Q(2131623990, 36, V).j();
        }
    }

    public final long t0() {
        int i = this.currentAccount;
        if (this.e) {
            TL_wallet.walletStakingInfo d = za5.e(i).d();
            if (d == null) {
                return 0L;
            }
            return d.staked;
        }
        return Math.max(0L, c.F(i).C() - 1060000000);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final CharSequence v0(long j) {
        TL_wallet.walletStakingInfo d = za5.e(this.currentAccount).d();
        if (d != null) {
            za5 e = za5.e(this.currentAccount);
            long j2 = this.V;
            if (e.b != null) {
                long j3 = e.c;
                if (j3 > 0 && j3 >= j2) {
                    c F = c.F(this.currentAccount);
                    if (F.K() && !F.L()) {
                        return ki6.M0(2131742372, null);
                    }
                    if (d.halted) {
                        return ki6.M0(2131742412, null);
                    }
                    boolean z = this.e;
                    if (!z) {
                        if (d.deposits_closed) {
                            return ki6.M0(2131742414, null);
                        }
                    } else if (d.staked <= 0) {
                        return ki6.M0(2131742410, null);
                    } else {
                        if (c.F(this.currentAccount).C() < 1055000000) {
                            return B0(ki6.V(null, null, 2131742325, c.y(1050000000L, false)));
                        }
                    }
                    if (j > 0) {
                        if (z) {
                            if (j < 100000000 && !x0(j)) {
                                return ki6.V(null, null, 2131742424, c.y(100000000L, false));
                            }
                            long j4 = d.staked;
                            if (j > j4 && !this.N) {
                                return ki6.V(null, null, 2131742421, c.z(c.v(j4, false)));
                            }
                        } else if (j < 1000000000) {
                            return ki6.V(null, null, 2131742424, c.y(1000000000L, false));
                        } else {
                            if (!this.N && j > t0()) {
                                long C = ((((1060000000 + j) - c.F(this.currentAccount).C()) + 9999999) / 10000000) * 10000000;
                                if (j <= c.F(this.currentAccount).C()) {
                                    return B0(ki6.V(null, null, 2131742423, c.y(C, false)));
                                }
                                return B0(ki6.M0(2131742526, null));
                            }
                        }
                        return null;
                    }
                    return "";
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public final void w0() {
        View view;
        long min;
        if (!this.P && this.M != null) {
            long m0 = m0();
            CharSequence v0 = v0(m0);
            if (v0 == null) {
                long j = 0;
                if (m0 > 0 && !za5.e(this.currentAccount).j()) {
                    final boolean x0 = x0(m0);
                    p0();
                    this.P = true;
                    z0();
                    bsf bsfVar = new bsf(this, x0, m0);
                    za5 e = za5.e(this.currentAccount);
                    if (this.e) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.withdraw_all = x0;
                        if (x0) {
                            m0 = 0;
                        }
                        tLMethod.amount = m0;
                        e.n(tLMethod, true, new ua5((byte) 1), new ua5((byte) 2), new ua5((byte) 3), bsfVar);
                        return;
                    }
                    if (x0) {
                        min = 0;
                    } else {
                        min = Math.min(m0, t0());
                    }
                    final ?? tLMethod2 = new TLMethod();
                    tLMethod2.stake_all = x0;
                    if (!x0) {
                        j = 1000000000 + min;
                    }
                    tLMethod2.amount = j;
                    final long C = c.F(e.a).C();
                    e.n(tLMethod2, true, new xa5() {
                        @Override
                        public final String a(hjd hjdVar) {
                            long j2 = hjdVar.value;
                            if (x0) {
                                if (j2 > C || j2 <= 1000000000) {
                                    return "WALLET_STAKING_PREPARED_MISMATCH";
                                }
                                return null;
                            } else if (j2 != tLMethod2.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            } else {
                                return null;
                            }
                        }
                    }, new ua5((byte) 4), new ua5((byte) 0), bsfVar);
                    return;
                }
            }
            oy0.APP_ERROR.a();
            if (TextUtils.isEmpty(v0)) {
                view = this.h;
            } else {
                view = this.H;
            }
            int i = -this.R;
            this.R = i;
            nm.F3(i, view, null);
        }
    }

    public final boolean x0(long j) {
        if (!this.N) {
            if (this.e) {
                long t0 = t0();
                if (j >= t0 || t0 - j < 100000000) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void y0(boolean z) {
        int i;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        ImageView imageView = this.s;
        if (z) {
            i = 2131232342;
        } else {
            i = 2131231131;
        }
        imageView.setImageResource(i);
    }

    public final void z0() {
        double d;
        long j;
        int i;
        boolean z;
        String str;
        int i2;
        boolean z2;
        CharSequence V;
        boolean z3;
        ?? r8;
        int i3;
        float f;
        float f2;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str2;
        String a0;
        String a02;
        ?? r16;
        if (this.M == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        za5 e = za5.e(this.currentAccount);
        TL_wallet.walletStakingInfo d2 = za5.e(this.currentAccount).d();
        long m0 = m0();
        if (d2 != null) {
            d = d2.apr;
        } else {
            d = 0.0d;
        }
        String b = gsf.b(d);
        boolean z4 = this.e;
        boolean z5 = true;
        if (z4) {
            if (d2 != null) {
                j4 = d2.staked;
                j2 = 0;
                j3 = Math.min(d2.available, j4);
            } else {
                j2 = 0;
                j3 = 0;
                j4 = 0;
            }
            if (m0 > j2) {
                j5 = j4;
                j6 = Math.min(m0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int o = e.o();
            if (j7 <= j2) {
                y0(false);
                this.w.setText(ki6.M0(2131742326, null));
                this.x.setText(ki6.M0(2131742327, null));
                j = j2;
                str2 = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z6 = false;
                if (min <= j2) {
                    y0(true);
                    str2 = null;
                    this.w.setText(ki6.M0(2131742321, null));
                    TextView textView = this.x;
                    SpannableStringBuilder z7 = c.z(gsf.d(j7));
                    if (o <= 0) {
                        a02 = ki6.M0(2131742382, null);
                    } else {
                        a02 = ki6.a0(null, null, 2131742404, ki6.c0(Math.max(60, o)));
                    }
                    textView.setText(ki6.V(null, null, 2131742322, z7, a02));
                    r16 = z6;
                } else {
                    str2 = null;
                    y0(true);
                    this.w.setText(ki6.M0(2131742319, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    n0(spannableStringBuilder, 1, ki6.V(null, null, 2131742323, c.z(gsf.d(min))));
                    spannableStringBuilder.append('\n');
                    SpannableStringBuilder z8 = c.z(gsf.d(j7));
                    if (o <= 0) {
                        a0 = ki6.M0(2131742382, null);
                    } else {
                        a0 = ki6.a0(null, null, 2131742404, ki6.c0(Math.max(60, o)));
                    }
                    n0(spannableStringBuilder, 2, ki6.V(null, null, 2131742324, z8, a0));
                    this.x.setText(spannableStringBuilder);
                    r16 = z6;
                }
            }
            TextView textView2 = this.K;
            Object[] objArr = new Object[1];
            objArr[r16] = c.z(gsf.d(j5));
            textView2.setText(ki6.V(str2, str2, 2131742421, objArr));
            z = r16;
        } else {
            j = 0;
            y0(false);
            FrameLayout frameLayout = this.r;
            if (d2 != null) {
                i = 0;
            } else {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (m0 > 0 && d2 != null) {
                this.w.setText(ki6.V(null, null, 2131742425, gsf.c(gsf.l(d2.apr, m0))));
                this.x.setText(ki6.a0(null, null, 2131742426, b));
            } else {
                this.w.setText(ki6.a0(null, null, 2131742427, b));
                this.x.setText(ki6.M0(2131742428, null));
            }
            z = false;
            this.K.setText(ki6.V(null, null, 2131742629, c.z(gsf.d(c.F(this.currentAccount).C()))));
        }
        this.y.setText("≈ " + ((Object) F.s(m0, z)));
        CharSequence v0 = v0(m0);
        boolean isEmpty = TextUtils.isEmpty(v0);
        boolean z9 = !isEmpty;
        if (!isEmpty) {
            this.H.setText(v0);
        }
        float f3 = 1.0f;
        if (z9 != this.Q) {
            this.Q = z9;
            ViewPropertyAnimator animate = this.H.animate();
            if (!isEmpty) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            float f4 = 0.6f;
            if (!isEmpty) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!isEmpty) {
                f4 = 1.0f;
            }
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(h63.h).start();
        }
        DecimalFormat decimalFormat = this.a0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.a0 = decimalFormat;
        }
        int i4 = (m0 > j ? 1 : (m0 == j ? 0 : -1));
        if (i4 > 0) {
            str = decimalFormat.format(BigDecimal.valueOf(m0, 9));
        } else {
            str = "";
        }
        if (z4) {
            i2 = 2131742328;
        } else {
            i2 = 2131742429;
        }
        v61 v61Var = this.M;
        if (TextUtils.isEmpty(str)) {
            if (z4) {
                i3 = 2131742320;
            } else {
                i3 = 2131742422;
            }
            V = ki6.M0(i3, null);
            z2 = false;
        } else {
            z2 = false;
            V = ki6.V(null, null, i2, gsf.f(str, true));
        }
        v61Var.i(V, true, true);
        boolean j8 = e.j();
        v61 v61Var2 = this.M;
        if (v0 == null && i4 > 0 && !j8) {
            z3 = true;
        } else {
            z3 = z2;
        }
        v61Var2.setEnabled(z3);
        this.M.setLoading(this.P);
        TextView textView3 = this.J;
        if (t0() <= j) {
            z5 = z2;
        }
        textView3.setEnabled(z5);
        TextView textView4 = this.J;
        if (t0() <= j) {
            f3 = 0.5f;
        }
        textView4.setAlpha(f3);
        ?? r1 = this.L;
        if (j8 && !this.P && d2 != null) {
            r8 = z2;
        } else {
            r8 = 8;
        }
        r1.setVisibility(r8);
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
    }
}
