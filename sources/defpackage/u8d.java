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
import org.telegram.tlgen.TLMethod_wallet_stake;
import org.telegram.tlgen.TLMethod_wallet_unstake;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class u8d extends lmc implements tw7 {
    public ud6 E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public TextView I;
    public l61 J;
    public boolean K;
    public String L;
    public boolean M;
    public boolean N;
    public int P;
    public int Q;
    public int R;
    public long S;
    public boolean U;
    public DecimalFormat X;
    public boolean Y;
    public final boolean e;
    public d8d f;
    public EditTextBoldCursor h;
    public d1c n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int O = 6;
    public final nd T = new nd(this, (byte) 14);
    public final j6d V = new j6d(this, (byte) 4);
    public final s7d W = new s7d(this, (byte) 1);

    public u8d(boolean z) {
        this.e = z;
    }

    public static int d0(u8d u8dVar) {
        return u8dVar.currentAccount;
    }

    public static void f0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new lxc(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String i0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal m0(String str) {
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
    public final CharSequence a0() {
        int i;
        if (this.e) {
            i = 2131742348;
        } else {
            i = 2131742450;
        }
        return wi6.M0(i, null);
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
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
        int i2 = p0c.X5;
        r1c.h(i2, getResourceProvider(), view);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = bm.M(22.0f);
        int i3 = p0c.U6;
        ShapeDrawable Z = p0c.Z(M, getThemedColor(i3));
        n1c M2 = r1c.M(i3);
        k0c resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Z);
        r1c.j(frameLayout2, Z, M2, null, resourceProvider);
        frameLayout.addView(this.r, n6f.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        t0();
        ImageView g = x8d.g(context, 40);
        this.s = g;
        this.r.addView(g, n6f.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, n6f.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(bm.o());
        r1c.X(this.w, p0c.A6, getResourceProvider());
        linearLayout.addView(this.w, n6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i4 = p0c.t6;
        r1c.X(textView3, i4, getResourceProvider());
        linearLayout.addView(this.x, n6f.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232196);
        r1c.s(imageView, i4, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i5 = p0c.c6;
        tx9 d0 = p0c.d0(getThemedColor(i5), 1, -1);
        n1c M3 = r1c.M(i5);
        k0c resourceProvider2 = getResourceProvider();
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new sub(this, context, (byte) 22));
        this.r.addView(imageView, n6f.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        d1c d1cVar = new d1c((byte) 23, context, this);
        this.n = d1cVar;
        d1cVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, n6f.e(-1, -2, 17));
        d8d d8dVar = new d8d(0, getResourceProvider(), context);
        this.f = d8dVar;
        this.n.addView(d8dVar, n6f.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.F(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new ax1((byte) 1)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new hpc(this, (byte) 3));
        this.h.addTextChangedListener(new t8d(this, (byte) 0));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(bm.r1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        r1c.Y(this.y, r1c.p(i2, i4), getResourceProvider());
        this.y.setBackground(p0c.Z(bm.M(14.0f), p0c.p1(0.08f, getThemedColor(i4))));
        this.n.addView(this.y, n6f.t(-2, 28, 49, 0, 8, 0, 0));
        ud6 ud6Var = new ud6(context, getResourceProvider());
        this.E = ud6Var;
        r1c.X(ud6Var, p0c.k7, getResourceProvider());
        ud6 ud6Var2 = this.E;
        int i6 = p0c.xi;
        r1c.G(ud6Var2, i6, getResourceProvider());
        this.E.setTextSize(1, 14.0f);
        this.E.setGravity(17);
        this.E.setTypeface(bm.o());
        this.E.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        this.E.setAlpha(0.0f);
        this.n.addView(this.E, n6f.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.F = linearLayout2;
        linearLayout2.setOrientation(1);
        this.F.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        this.F.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, getThemedColor(i2)), getThemedColor(i2), getThemedColor(i2)}));
        TextView textView5 = new TextView(context);
        this.G = textView5;
        textView5.setTextSize(1, 15.0f);
        this.G.setGravity(17);
        this.G.setPadding(bm.M(10.0f), bm.M(4.0f), bm.M(10.0f), bm.M(4.0f));
        r1c.X(this.G, i6, getResourceProvider());
        TextView textView6 = this.G;
        if (this.e) {
            i = 2131742357;
        } else {
            i = 2131742458;
        }
        textView6.setText(wi6.M0(i, null));
        bdf.a(this.G);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final u8d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                u8d u8dVar = this.b;
                switch (b) {
                    case 0:
                        u8dVar.g0();
                        return;
                    default:
                        u8dVar.p0();
                        return;
                }
            }
        });
        TextView j = nu9.j(this.F, this.G, n6f.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.H = j;
        j.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        r1c.X(this.H, i4, getResourceProvider());
        TextView j2 = nu9.j(this.F, this.H, n6f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.I = j2;
        j2.setTextSize(1, 13.0f);
        this.I.setGravity(17);
        r1c.X(this.I, i4, getResourceProvider());
        this.I.setText(wi6.M0(2131742401, null));
        this.I.setVisibility(8);
        this.F.addView(this.I, n6f.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.J = l61Var;
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final u8d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                u8d u8dVar = this.b;
                switch (b) {
                    case 0:
                        u8dVar.g0();
                        return;
                    default:
                        u8dVar.p0();
                        return;
                }
            }
        });
        this.F.addView(this.J, n6f.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.F, n6f.e(-1, -2, 87));
        s0();
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new nh0(this, frameLayout, (byte) 12);
        this.simpleActionBar.setButtonsGlassColorProvider(v7e.l(i2, 808661811, getResourceProvider()));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.h4 && i != xw7.j4) {
            return;
        }
        if (this.K && !this.M && this.h != null && l0() > 0 && !TextUtils.equals(this.L, i0(l0()))) {
            g0();
        } else {
            s0();
        }
    }

    public final long e0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = m0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void g0() {
        long l0 = l0();
        if (l0 <= 0) {
            cy0.APP_ERROR.a();
            return;
        }
        String i0 = i0(l0);
        this.L = i0;
        this.f.setAmountText(i0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.K = true;
        s0();
    }

    @Override
    public final int getSimpleGlassBackgroundColorKey() {
        return p0c.X5;
    }

    public final void h0() {
        this.U = false;
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return;
        }
        editTextBoldCursor.removeCallbacks(this.V);
        this.fragmentView.requestFocus();
        bm.x1(this.h);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context) {
        h0();
        x8d.i(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void k0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.P(str)) {
            this.M = false;
            s0();
        } else if (str != null) {
            this.M = false;
            s0();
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
                    M0 = wi6.M0(2131742442, null);
                    break;
                case 1:
                    M0 = wi6.M0(2131742401, null);
                    break;
                case 2:
                    M0 = wi6.M0(2131742439, null);
                    break;
                case 3:
                    M0 = wi6.M0(2131742345, null);
                    break;
                case 4:
                    M0 = wi6.M0(2131749517, null);
                    break;
                case 5:
                    M0 = wi6.M0(2131742443, null);
                    break;
                case 6:
                    M0 = wi6.M0(2131742436, null);
                    break;
                case 7:
                    M0 = wi6.M0(2131742437, null);
                    break;
                case '\b':
                    M0 = wi6.M0(2131742400, null);
                    break;
                case '\t':
                    M0 = wi6.M0(2131742441, null);
                    break;
                case '\n':
                    M0 = wi6.M0(2131742438, null);
                    break;
                case 11:
                    M0 = wi6.M0(2131742440, null);
                    break;
                case '\f':
                    M0 = wi6.M0(2131742435, null);
                    break;
                default:
                    M0 = null;
                    break;
            }
            if (M0 != null) {
                j41.b0(this).t(M0, null).j();
            } else {
                j41.b0(this).f0(str, false);
            }
            u95.e(this.currentAccount).j(true);
        } else {
            if (this.e) {
                if (z) {
                    V = wi6.M0(2131742346, null);
                } else {
                    V = wi6.V(null, null, 2131742344, c.y(j, false));
                }
            } else {
                if (z) {
                    j = l0();
                }
                V = wi6.V(null, null, 2131742411, c.y(j, false));
            }
            finishFragment();
            j41.Y().Q(2131623990, 36, V).j();
        }
    }

    public final long l0() {
        int i = this.currentAccount;
        if (this.e) {
            TL_wallet.walletStakingInfo d = u95.e(i).d();
            if (d == null) {
                return 0L;
            }
            return d.staked;
        }
        return Math.max(0L, c.F(i).C() - 1060000000);
    }

    public final CharSequence n0(long j) {
        TL_wallet.walletStakingInfo d = u95.e(this.currentAccount).d();
        if (d != null) {
            u95 e = u95.e(this.currentAccount);
            long j2 = this.S;
            if (e.b != null) {
                long j3 = e.c;
                if (j3 > 0 && j3 >= j2) {
                    c F = c.F(this.currentAccount);
                    if (F.K() && !F.L()) {
                        return wi6.M0(2131742400, null);
                    }
                    if (d.halted) {
                        return wi6.M0(2131742440, null);
                    }
                    boolean z = this.e;
                    if (!z) {
                        if (d.deposits_closed) {
                            return wi6.M0(2131742442, null);
                        }
                    } else if (d.staked <= 0) {
                        return wi6.M0(2131742438, null);
                    } else {
                        if (c.F(this.currentAccount).C() < 1055000000) {
                            return u0(wi6.V(null, null, 2131742353, c.y(1050000000L, false)));
                        }
                    }
                    if (j > 0) {
                        if (z) {
                            if (j < 100000000 && !q0(j)) {
                                return wi6.V(null, null, 2131742452, c.y(100000000L, false));
                            }
                            long j4 = d.staked;
                            if (j > j4 && !this.K) {
                                return wi6.V(null, null, 2131742449, c.z(c.v(j4, false)));
                            }
                        } else if (j < 1000000000) {
                            return wi6.V(null, null, 2131742452, c.y(1000000000L, false));
                        } else {
                            if (!this.K && j > l0()) {
                                long C = ((((1060000000 + j) - c.F(this.currentAccount).C()) + 9999999) / 10000000) * 10000000;
                                if (j <= c.F(this.currentAccount).C()) {
                                    return u0(wi6.V(null, null, 2131742451, c.y(C, false)));
                                }
                                return u0(wi6.M0(2131742554, null));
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

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, xw7.h4);
        getNotificationCenter().a(this, xw7.j4);
        this.S = SystemClock.elapsedRealtime();
        u95.e(this.currentAccount).j(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.h4);
        getNotificationCenter().n(this, xw7.j4);
        if (this.M) {
            u95.e(this.currentAccount).a();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.P = i4;
        t0();
        if (this.F != null) {
            int max = Math.max(0, this.Q - this.P);
            this.F.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f) + this.P);
            if (this.R != max) {
                this.F.animate().cancel();
                this.F.animate().translationY(-max).setDuration(320L).setInterpolator(a73.h).start();
                this.R = max;
            }
        }
    }

    @Override
    public final bhd onInsetsInternal(View view, bhd bhdVar) {
        this.Q = bhdVar.a.f(8).d;
        return super.onInsetsInternal(view, bhdVar);
    }

    @Override
    public final void onPause() {
        if (this.M && u95.e(this.currentAccount).a()) {
            this.M = false;
            s0();
        }
        h0();
        super.onPause();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && (editTextBoldCursor = this.h) != null) {
            editTextBoldCursor.requestFocus();
            this.U = true;
            EditTextBoldCursor editTextBoldCursor2 = this.h;
            if (editTextBoldCursor2 != null) {
                j6d j6dVar = this.V;
                editTextBoldCursor2.removeCallbacks(j6dVar);
                this.h.post(j6dVar);
            }
        }
    }

    public final void p0() {
        View view;
        long min;
        if (!this.M && this.J != null) {
            long e0 = e0();
            CharSequence n0 = n0(e0);
            if (n0 == null) {
                long j = 0;
                if (e0 > 0 && !u95.e(this.currentAccount).i()) {
                    final boolean q0 = q0(e0);
                    h0();
                    this.M = true;
                    s0();
                    r8d r8dVar = new r8d(this, q0, e0);
                    u95 e = u95.e(this.currentAccount);
                    if (this.e) {
                        TLMethod_wallet_unstake tLMethod_wallet_unstake = new TLMethod_wallet_unstake();
                        tLMethod_wallet_unstake.withdraw_all = q0;
                        if (q0) {
                            e0 = 0;
                        }
                        tLMethod_wallet_unstake.amount = e0;
                        e.m(tLMethod_wallet_unstake, true, new nm4((byte) 25), new nm4((byte) 26), new nm4((byte) 27), r8dVar);
                        return;
                    }
                    if (q0) {
                        min = 0;
                    } else {
                        min = Math.min(e0, l0());
                    }
                    final TLMethod_wallet_stake tLMethod_wallet_stake = new TLMethod_wallet_stake();
                    tLMethod_wallet_stake.stake_all = q0;
                    if (!q0) {
                        j = 1000000000 + min;
                    }
                    tLMethod_wallet_stake.amount = j;
                    final long C = c.F(e.a).C();
                    e.m(tLMethod_wallet_stake, true, new s95() {
                        @Override
                        public final String mo15a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                            long j2 = walletstakingprepared.value;
                            if (q0) {
                                if (j2 > C || j2 <= 1000000000) {
                                    return "WALLET_STAKING_PREPARED_MISMATCH";
                                }
                                return null;
                            } else if (j2 != tLMethod_wallet_stake.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            } else {
                                return null;
                            }
                        }
                    }, new nm4((byte) 28), new nm4((byte) 29), r8dVar);
                    return;
                }
            }
            cy0.APP_ERROR.a();
            if (TextUtils.isEmpty(n0)) {
                view = this.h;
            } else {
                view = this.E;
            }
            int i = -this.O;
            this.O = i;
            bm.E3(i, view, null);
        }
    }

    public final boolean q0(long j) {
        if (!this.K) {
            if (this.e) {
                long l0 = l0();
                if (j >= l0 || l0 - j < 100000000) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void r0(boolean z) {
        int i;
        if (this.Y == z) {
            return;
        }
        this.Y = z;
        ImageView imageView = this.s;
        if (z) {
            i = 2131232341;
        } else {
            i = 2131231130;
        }
        imageView.setImageResource(i);
    }

    public final void s0() {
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
        if (this.J == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        u95 e = u95.e(this.currentAccount);
        TL_wallet.walletStakingInfo d2 = u95.e(this.currentAccount).d();
        long e0 = e0();
        if (d2 != null) {
            d = d2.apr;
        } else {
            d = 0.0d;
        }
        String b = x8d.b(d);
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
            if (e0 > j2) {
                j5 = j4;
                j6 = Math.min(e0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int n = e.n();
            if (j7 <= j2) {
                r0(false);
                this.w.setText(wi6.M0(2131742354, null));
                this.x.setText(wi6.M0(2131742355, null));
                j = j2;
                str2 = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z6 = false;
                if (min <= j2) {
                    r0(true);
                    str2 = null;
                    this.w.setText(wi6.M0(2131742349, null));
                    TextView textView = this.x;
                    SpannableStringBuilder z7 = c.z(x8d.d(j7));
                    if (n <= 0) {
                        a02 = wi6.M0(2131742410, null);
                    } else {
                        a02 = wi6.a0(null, null, 2131742432, wi6.c0(Math.max(60, n)));
                    }
                    textView.setText(wi6.V(null, null, 2131742350, z7, a02));
                    r16 = z6;
                } else {
                    str2 = null;
                    r0(true);
                    this.w.setText(wi6.M0(2131742347, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    f0(spannableStringBuilder, 1, wi6.V(null, null, 2131742351, c.z(x8d.d(min))));
                    spannableStringBuilder.append('\n');
                    SpannableStringBuilder z8 = c.z(x8d.d(j7));
                    if (n <= 0) {
                        a0 = wi6.M0(2131742410, null);
                    } else {
                        a0 = wi6.a0(null, null, 2131742432, wi6.c0(Math.max(60, n)));
                    }
                    f0(spannableStringBuilder, 2, wi6.V(null, null, 2131742352, z8, a0));
                    this.x.setText(spannableStringBuilder);
                    r16 = z6;
                }
            }
            TextView textView2 = this.H;
            Object[] objArr = new Object[1];
            objArr[r16] = c.z(x8d.d(j5));
            textView2.setText(wi6.V(str2, str2, 2131742449, objArr));
            z = r16;
        } else {
            j = 0;
            r0(false);
            FrameLayout frameLayout = this.r;
            if (d2 != null) {
                i = 0;
            } else {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (e0 > 0 && d2 != null) {
                this.w.setText(wi6.V(null, null, 2131742453, x8d.c(x8d.l(d2.apr, e0))));
                this.x.setText(wi6.a0(null, null, 2131742454, b));
            } else {
                this.w.setText(wi6.a0(null, null, 2131742455, b));
                this.x.setText(wi6.M0(2131742456, null));
            }
            z = false;
            this.H.setText(wi6.V(null, null, 2131742657, c.z(x8d.d(c.F(this.currentAccount).C()))));
        }
        this.y.setText("≈ " + ((Object) F.s(e0, z)));
        CharSequence n0 = n0(e0);
        boolean isEmpty = TextUtils.isEmpty(n0);
        boolean z9 = !isEmpty;
        if (!isEmpty) {
            this.E.setText(n0);
        }
        float f3 = 1.0f;
        if (z9 != this.N) {
            this.N = z9;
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
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(a73.h).start();
        }
        DecimalFormat decimalFormat = this.X;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.X = decimalFormat;
        }
        int i4 = (e0 > j ? 1 : (e0 == j ? 0 : -1));
        if (i4 > 0) {
            str = decimalFormat.format(BigDecimal.valueOf(e0, 9));
        } else {
            str = "";
        }
        if (z4) {
            i2 = 2131742356;
        } else {
            i2 = 2131742457;
        }
        l61 l61Var = this.J;
        if (TextUtils.isEmpty(str)) {
            if (z4) {
                i3 = 2131742348;
            } else {
                i3 = 2131742450;
            }
            V = wi6.M0(i3, null);
            z2 = false;
        } else {
            z2 = false;
            V = wi6.V(null, null, i2, x8d.f(str, true));
        }
        l61Var.i(V, true, true);
        boolean i5 = e.i();
        l61 l61Var2 = this.J;
        if (n0 == null && i4 > 0 && !i5) {
            z3 = true;
        } else {
            z3 = z2;
        }
        l61Var2.setEnabled(z3);
        this.J.setLoading(this.M);
        TextView textView3 = this.G;
        if (l0() <= j) {
            z5 = z2;
        }
        textView3.setEnabled(z5);
        TextView textView4 = this.G;
        if (l0() <= j) {
            f3 = 0.5f;
        }
        textView4.setAlpha(f3);
        ?? r1 = this.I;
        if (i5 && !this.M && d2 != null) {
            r8 = z2;
        } else {
            r8 = 8;
        }
        r1.setVisibility(r8);
    }

    public final void t0() {
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int M = bm.M(8.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.r.setLayoutParams(layoutParams);
            }
        }
    }

    public final SpannableStringBuilder u0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) wi6.M0(2131742608, null));
        spannableStringBuilder.append((CharSequence) " >");
        gp2 gp2Var = new gp2(2131232727, 0);
        float O = bm.O(0.66f);
        gp2Var.r = 0.0f;
        gp2Var.s = O;
        spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new g41(this, (byte) 13), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
    }
}
