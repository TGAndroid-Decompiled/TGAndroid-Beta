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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class azc extends ldc implements hq7 {
    public v86 E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public TextView I;
    public d51 J;
    public boolean K;
    public String L;
    public boolean M;
    public boolean N;
    public int P;
    public int Q;
    public int R;
    public long S;
    public DecimalFormat U;
    public boolean V;
    public final boolean e;
    public jyc f;
    public EditTextBoldCursor h;
    public lsb n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int O = 6;
    public final gs1 T = new gs1(this, (byte) 11);

    public azc(boolean z) {
        this.e = z;
    }

    public static int c0(azc azcVar) {
        return azcVar.currentAccount;
    }

    public static void e0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new snc(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String g0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal k0(String str) {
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

    @Override
    public final CharSequence Z() {
        int i;
        if (this.e) {
            i = 2131742524;
        } else {
            i = 2131742623;
        }
        return xd6.M0(i, null);
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        View createView = super.createView(context);
        this.fragmentView = createView;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i2 = xrb.d6;
        vsb.h(i2, getResourceProvider(), view);
        vsb.h(i2, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = hl.M(22.0f);
        int i3 = xrb.a7;
        ShapeDrawable b0 = xrb.b0(M, getThemedColor(i3));
        rsb M2 = vsb.M(i3);
        trb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(b0);
        vsb.j(frameLayout2, b0, M2, null, resourceProvider);
        frameLayout.addView(this.r, rwe.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        ImageView f = dzc.f(context, 40);
        this.s = f;
        this.r.addView(f, rwe.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, rwe.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(hl.o());
        vsb.X(this.w, xrb.G6, getResourceProvider());
        linearLayout.addView(this.w, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i4 = xrb.z6;
        vsb.X(textView3, i4, getResourceProvider());
        linearLayout.addView(this.x, rwe.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232190);
        vsb.s(imageView, i4, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i5 = xrb.i6;
        hf0 f0 = xrb.f0(getThemedColor(i5), 1, -1);
        rsb M3 = vsb.M(i5);
        trb resourceProvider2 = getResourceProvider();
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new anb(this, context, (byte) 20));
        this.r.addView(imageView, rwe.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        lsb lsbVar = new lsb((byte) 25, context, this);
        this.n = lsbVar;
        lsbVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, rwe.e(-1, -2, 17));
        jyc jycVar = new jyc(0, getResourceProvider(), context);
        this.f = jycVar;
        this.n.addView(jycVar, rwe.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.D(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new cw1((byte) 1)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new dyc(this, (byte) 1));
        this.h.addTextChangedListener(new xj6(this, (byte) 28));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(hl.o1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        vsb.Y(this.y, vsb.p(i2, i4), getResourceProvider());
        this.y.setBackground(xrb.b0(hl.M(14.0f), xrb.p1(0.08f, getThemedColor(i4))));
        this.n.addView(this.y, rwe.t(-2, 28, 49, 0, 8, 0, 0));
        v86 v86Var = new v86(context, getResourceProvider());
        this.E = v86Var;
        vsb.X(v86Var, xrb.q7, getResourceProvider());
        v86 v86Var2 = this.E;
        int i6 = xrb.Fi;
        vsb.G(v86Var2, i6, getResourceProvider());
        this.E.setTextSize(1, 14.0f);
        this.E.setGravity(17);
        this.E.setTypeface(hl.o());
        this.E.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        this.E.setAlpha(0.0f);
        this.n.addView(this.E, rwe.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.F = linearLayout2;
        linearLayout2.setOrientation(1);
        this.F.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f));
        this.F.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2), getThemedColor(i2)}));
        TextView textView5 = new TextView(context);
        this.G = textView5;
        textView5.setTextSize(1, 15.0f);
        this.G.setGravity(17);
        this.G.setPadding(hl.M(10.0f), hl.M(4.0f), hl.M(10.0f), hl.M(4.0f));
        vsb.X(this.G, i6, getResourceProvider());
        TextView textView6 = this.G;
        if (this.e) {
            i = 2131742533;
        } else {
            i = 2131742631;
        }
        textView6.setText(xd6.M0(i, null));
        c3f.a(this.G);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final azc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                azc azcVar = this.b;
                switch (b) {
                    case 0:
                        azcVar.f0();
                        return;
                    default:
                        azcVar.m0();
                        return;
                }
            }
        });
        TextView m = tn8.m(this.F, this.G, rwe.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.H = m;
        m.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        vsb.X(this.H, i4, getResourceProvider());
        TextView m2 = tn8.m(this.F, this.H, rwe.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.I = m2;
        m2.setTextSize(1, 13.0f);
        this.I.setGravity(17);
        vsb.X(this.I, i4, getResourceProvider());
        this.I.setText(xd6.M0(2131742577, null));
        this.I.setVisibility(8);
        this.F.addView(this.I, rwe.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        d51 d51Var = new d51(getResourceProvider(), context, true);
        d51Var.setRoundRadius(24);
        this.J = d51Var;
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final azc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                azc azcVar = this.b;
                switch (b) {
                    case 0:
                        azcVar.f0();
                        return;
                    default:
                        azcVar.m0();
                        return;
                }
            }
        });
        this.F.addView(this.J, rwe.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.F, rwe.e(-1, -2, 87));
        p0();
        return this.fragmentView;
    }

    public final long d0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = k0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != lq7.c4 && i != lq7.e4) {
            return;
        }
        if (this.K && !this.M && this.h != null && j0() > 0 && !TextUtils.equals(this.L, g0(j0()))) {
            f0();
        } else {
            p0();
        }
    }

    public final void f0() {
        long j0 = j0();
        if (j0 <= 0) {
            yw0.APP_ERROR.a();
            return;
        }
        String g0 = g0(j0);
        this.L = g0;
        this.f.setAmountText(g0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.K = true;
        p0();
    }

    public final void h0(Context context) {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            hl.u1(this.h);
        }
        dzc.h(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void i0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.N(str)) {
            this.M = false;
            p0();
        } else if (str != null) {
            this.M = false;
            p0();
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
                    M0 = xd6.M0(2131742615, null);
                    break;
                case 1:
                    M0 = xd6.M0(2131742577, null);
                    break;
                case 2:
                    M0 = xd6.M0(2131742612, null);
                    break;
                case 3:
                    M0 = xd6.M0(2131742521, null);
                    break;
                case 4:
                    M0 = xd6.M0(2131749576, null);
                    break;
                case 5:
                    M0 = xd6.M0(2131742616, null);
                    break;
                case 6:
                    M0 = xd6.M0(2131742609, null);
                    break;
                case 7:
                    M0 = xd6.M0(2131742610, null);
                    break;
                case '\b':
                    M0 = xd6.M0(2131742576, null);
                    break;
                case '\t':
                    M0 = xd6.M0(2131742614, null);
                    break;
                case '\n':
                    M0 = xd6.M0(2131742611, null);
                    break;
                case 11:
                    M0 = xd6.M0(2131742613, null);
                    break;
                case '\f':
                    M0 = xd6.M0(2131742608, null);
                    break;
                default:
                    M0 = null;
                    break;
            }
            if (M0 != null) {
                e31.b0(this).t(M0, null).j();
            } else {
                e31.b0(this).f0(str, false);
            }
            h55.c(this.currentAccount).g(true);
        } else {
            if (this.e) {
                if (z) {
                    V = xd6.M0(2131742522, null);
                } else {
                    V = xd6.V(null, null, 2131742520, c.w(j, false));
                }
            } else {
                if (z) {
                    j = j0();
                }
                V = xd6.V(null, null, 2131742587, c.w(j, false));
            }
            finishFragment();
            e31.Y().Q(2131623990, 36, V).j();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final long j0() {
        int i = this.currentAccount;
        if (this.e) {
            TL_wallet.walletStakingInfo b = h55.c(i).b();
            if (b == null) {
                return 0L;
            }
            return b.staked;
        }
        return Math.max(0L, c.D(i).A() - 1060000000);
    }

    public final CharSequence l0(long j) {
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b != null) {
            h55 c = h55.c(this.currentAccount);
            long j2 = this.S;
            if (c.b != null) {
                long j3 = c.c;
                if (j3 > 0 && j3 >= j2) {
                    c D = c.D(this.currentAccount);
                    if (D.I() && !D.J()) {
                        return xd6.M0(2131742576, null);
                    }
                    if (b.halted) {
                        return xd6.M0(2131742613, null);
                    }
                    boolean z = this.e;
                    if (!z) {
                        if (b.deposits_closed) {
                            return xd6.M0(2131742615, null);
                        }
                    } else if (b.staked <= 0) {
                        return xd6.M0(2131742611, null);
                    } else {
                        if (c.D(this.currentAccount).A() < 1055000000) {
                            return q0(xd6.V(null, null, 2131742529, c.w(1050000000L, false)));
                        }
                    }
                    if (j > 0) {
                        if (z) {
                            if (j < 100000000 && !n0(j)) {
                                return xd6.V(null, null, 2131742625, c.w(100000000L, false));
                            }
                            long j4 = b.staked;
                            if (j > j4 && !this.K) {
                                return xd6.V(null, null, 2131742622, c.x(c.t(j4, false)));
                            }
                        } else if (j < 1000000000) {
                            return xd6.V(null, null, 2131742625, c.w(1000000000L, false));
                        } else {
                            if (!this.K && j > j0()) {
                                long A = ((((1060000000 + j) - c.D(this.currentAccount).A()) + 9999999) / 10000000) * 10000000;
                                if (j <= c.D(this.currentAccount).A()) {
                                    return q0(xd6.V(null, null, 2131742624, c.w(A, false)));
                                }
                                return q0(xd6.M0(2131742726, null));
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

    public final void m0() {
        View view;
        long min;
        if (!this.M && this.J != null) {
            long d0 = d0();
            CharSequence l0 = l0(d0);
            if (l0 == null) {
                long j = 0;
                if (d0 > 0 && !h55.c(this.currentAccount).f()) {
                    final boolean n0 = n0(d0);
                    if (this.h != null) {
                        this.fragmentView.requestFocus();
                        hl.u1(this.h);
                    }
                    this.M = true;
                    p0();
                    zyc zycVar = new zyc(this, n0, d0);
                    h55 c = h55.c(this.currentAccount);
                    if (this.e) {
                        TL_wallet.unstake unstakeVar = new TL_wallet.unstake();
                        unstakeVar.withdraw_all = n0;
                        if (n0) {
                            d0 = 0;
                        }
                        unstakeVar.amount = d0;
                        c.j(unstakeVar, true, new oj4((byte) 25), new oj4((byte) 26), new oj4((byte) 27), zycVar);
                        return;
                    }
                    if (n0) {
                        min = 0;
                    } else {
                        min = Math.min(d0, j0());
                    }
                    final TL_wallet.stake stakeVar = new TL_wallet.stake();
                    stakeVar.stake_all = n0;
                    if (!n0) {
                        j = 1000000000 + min;
                    }
                    stakeVar.amount = j;
                    final long A = c.D(c.a).A();
                    c.j(stakeVar, true, new f55() {
                        @Override
                        public final String mo14a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                            long j2 = walletstakingprepared.value;
                            if (n0) {
                                if (j2 > A || j2 <= 1000000000) {
                                    return "WALLET_STAKING_PREPARED_MISMATCH";
                                }
                                return null;
                            } else if (j2 != stakeVar.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            } else {
                                return null;
                            }
                        }
                    }, new oj4((byte) 28), new oj4((byte) 29), zycVar);
                    return;
                }
            }
            yw0.APP_ERROR.a();
            if (TextUtils.isEmpty(l0)) {
                view = this.h;
            } else {
                view = this.E;
            }
            int i = -this.O;
            this.O = i;
            hl.B3(i, view, null);
        }
    }

    public final boolean n0(long j) {
        if (!this.K) {
            if (this.e) {
                long j0 = j0();
                if (j >= j0 || j0 - j < 100000000) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void o0(boolean z) {
        int i;
        if (this.V == z) {
            return;
        }
        this.V = z;
        ImageView imageView = this.s;
        if (z) {
            i = 2131232335;
        } else {
            i = 2131231130;
        }
        imageView.setImageResource(i);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, lq7.c4);
        getNotificationCenter().a(this, lq7.e4);
        this.S = SystemClock.elapsedRealtime();
        h55.c(this.currentAccount).g(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.c4);
        getNotificationCenter().n(this, lq7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.P = i4;
        if (this.F != null) {
            int max = Math.max(0, this.Q - i4);
            this.F.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f) + this.P);
            if (this.R != max) {
                this.F.animate().cancel();
                this.F.animate().translationY(-max).setDuration(320L).setInterpolator(v43.h).start();
                this.R = max;
            }
        }
    }

    @Override
    public final a7d onInsetsInternal(View view, a7d a7dVar) {
        this.Q = a7dVar.a.f(8).d;
        return super.onInsetsInternal(view, a7dVar);
    }

    @Override
    public final void onPause() {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            hl.u1(this.h);
        }
        super.onPause();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && (editTextBoldCursor = this.h) != null) {
            editTextBoldCursor.requestFocus();
            hl.F3(this.h);
        }
    }

    public final void p0() {
        double d;
        long j;
        boolean z;
        String str;
        int i;
        boolean z2;
        CharSequence V;
        boolean z3;
        ?? r8;
        int i2;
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
        if (this.J == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        h55 c = h55.c(this.currentAccount);
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        long d0 = d0();
        if (b != null) {
            d = b.apr;
        } else {
            d = 0.0d;
        }
        String b2 = dzc.b(d);
        boolean z4 = this.e;
        boolean z5 = true;
        if (z4) {
            if (b != null) {
                j4 = b.staked;
                j2 = 0;
                j3 = Math.min(b.available, j4);
            } else {
                j2 = 0;
                j3 = 0;
                j4 = 0;
            }
            if (d0 > j2) {
                j5 = j4;
                j6 = Math.min(d0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int k = c.k();
            if (j7 <= j2) {
                o0(false);
                this.w.setText(xd6.M0(2131742530, null));
                this.x.setText(xd6.M0(2131742531, null));
                j = j2;
                str2 = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z6 = false;
                if (min <= j2) {
                    o0(true);
                    str2 = null;
                    this.w.setText(xd6.M0(2131742525, null));
                    TextView textView = this.x;
                    SpannableStringBuilder x = c.x(dzc.d(j7));
                    if (k <= 0) {
                        a02 = xd6.M0(2131742586, null);
                    } else {
                        a02 = xd6.a0(null, null, 2131742605, xd6.c0(Math.max(60, k)));
                    }
                    textView.setText(xd6.V(null, null, 2131742526, x, a02));
                    r16 = z6;
                } else {
                    str2 = null;
                    o0(true);
                    this.w.setText(xd6.M0(2131742523, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    e0(spannableStringBuilder, 1, xd6.V(null, null, 2131742527, c.x(dzc.d(min))));
                    spannableStringBuilder.append('\n');
                    SpannableStringBuilder x2 = c.x(dzc.d(j7));
                    if (k <= 0) {
                        a0 = xd6.M0(2131742586, null);
                    } else {
                        a0 = xd6.a0(null, null, 2131742605, xd6.c0(Math.max(60, k)));
                    }
                    e0(spannableStringBuilder, 2, xd6.V(null, null, 2131742528, x2, a0));
                    this.x.setText(spannableStringBuilder);
                    r16 = z6;
                }
            }
            TextView textView2 = this.H;
            Object[] objArr = new Object[1];
            objArr[r16] = c.x(dzc.d(j5));
            textView2.setText(xd6.V(str2, str2, 2131742622, objArr));
            z = r16;
        } else {
            j = 0;
            o0(false);
            if (d0 > 0 && b != null) {
                this.w.setText(xd6.V(null, null, 2131742626, dzc.c(dzc.j(b.apr, d0))));
                this.x.setText(xd6.a0(null, null, 2131742627, b2));
            } else {
                this.w.setText(xd6.a0(null, null, 2131742628, b2));
                this.x.setText(xd6.M0(2131742629, null));
            }
            z = false;
            this.H.setText(xd6.V(null, null, 2131742828, c.x(dzc.d(c.D(this.currentAccount).A()))));
        }
        this.y.setText("≈ " + ((Object) D.q(d0, z)));
        CharSequence l0 = l0(d0);
        boolean isEmpty = TextUtils.isEmpty(l0);
        boolean z7 = !isEmpty;
        if (!isEmpty) {
            this.E.setText(l0);
        }
        float f3 = 1.0f;
        if (z7 != this.N) {
            this.N = z7;
            ViewPropertyAnimator animate = this.E.animate();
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
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(v43.h).start();
        }
        DecimalFormat decimalFormat = this.U;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.U = decimalFormat;
        }
        int i3 = (d0 > j ? 1 : (d0 == j ? 0 : -1));
        if (i3 > 0) {
            str = decimalFormat.format(BigDecimal.valueOf(d0, 9));
        } else {
            str = "";
        }
        if (z4) {
            i = 2131742532;
        } else {
            i = 2131742630;
        }
        d51 d51Var = this.J;
        if (TextUtils.isEmpty(str)) {
            if (z4) {
                i2 = 2131742524;
            } else {
                i2 = 2131742623;
            }
            V = xd6.M0(i2, null);
            z2 = false;
        } else {
            z2 = false;
            V = xd6.V(null, null, i, dzc.e(str, true));
        }
        d51Var.i(V, true, true);
        boolean f5 = c.f();
        d51 d51Var2 = this.J;
        if (l0 == null && i3 > 0 && !f5) {
            z3 = true;
        } else {
            z3 = z2;
        }
        d51Var2.setEnabled(z3);
        this.J.setLoading(this.M);
        TextView textView3 = this.G;
        if (j0() <= j) {
            z5 = z2;
        }
        textView3.setEnabled(z5);
        TextView textView4 = this.G;
        if (j0() <= j) {
            f3 = 0.5f;
        }
        textView4.setAlpha(f3);
        ?? r1 = this.I;
        if (f5 && !this.M && b != null) {
            r8 = z2;
        } else {
            r8 = 8;
        }
        r1.setVisibility(r8);
    }

    public final SpannableStringBuilder q0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) xd6.M0(2131742780, null));
        spannableStringBuilder.append((CharSequence) " >");
        gn2 gn2Var = new gn2(2131232716, 0);
        float O = hl.O(0.66f);
        gn2Var.r = 0.0f;
        gn2Var.s = O;
        spannableStringBuilder.setSpan(gn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new b31(this, (byte) 12), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
    }

    @Override
    public final void a0(acc accVar, View view) {
    }
}
