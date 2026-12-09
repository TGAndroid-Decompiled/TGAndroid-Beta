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
public final class q3d extends dic implements zu7 {
    public ic6 E;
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
    public DecimalFormat U;
    public boolean V;
    public final boolean e;
    public z2d f;
    public EditTextBoldCursor h;
    public bxb n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int O = 6;
    public final nd T = new nd(this, (byte) 14);

    public q3d(boolean z) {
        this.e = z;
    }

    public static int d0(q3d q3dVar) {
        return q3dVar.currentAccount;
    }

    public static void f0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new jsc(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String h0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal l0(String str) {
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
            i = 2131742465;
        } else {
            i = 2131742564;
        }
        return kh6.M0(i, null);
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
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
        int i2 = nwb.d6;
        lxb.h(i2, getResourceProvider(), view);
        lxb.h(i2, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = bm.M(22.0f);
        int i3 = nwb.a7;
        ShapeDrawable b0 = nwb.b0(M, getThemedColor(i3));
        hxb M2 = lxb.M(i3);
        iwb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(b0);
        lxb.j(frameLayout2, b0, M2, null, resourceProvider);
        frameLayout.addView(this.r, k1f.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        ImageView f = t3d.f(context, 40);
        this.s = f;
        this.r.addView(f, k1f.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, k1f.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(bm.o());
        lxb.X(this.w, nwb.G6, getResourceProvider());
        linearLayout.addView(this.w, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i4 = nwb.z6;
        lxb.X(textView3, i4, getResourceProvider());
        linearLayout.addView(this.x, k1f.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232192);
        lxb.s(imageView, i4, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i5 = nwb.i6;
        pg0 f0 = nwb.f0(getThemedColor(i5), 1, -1);
        hxb M3 = lxb.M(i5);
        iwb resourceProvider2 = getResourceProvider();
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new ahb(this, context, (byte) 24));
        this.r.addView(imageView, k1f.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        bxb bxbVar = new bxb((byte) 25, context, this);
        this.n = bxbVar;
        bxbVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, k1f.e(-1, -2, 17));
        z2d z2dVar = new z2d(0, getResourceProvider(), context);
        this.f = z2dVar;
        this.n.addView(z2dVar, k1f.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.D(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new kx1((byte) 1)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new t2d(this, (byte) 1));
        this.h.addTextChangedListener(new p3d(this, (byte) 0));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(bm.q1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        lxb.Y(this.y, lxb.p(i2, i4), getResourceProvider());
        this.y.setBackground(nwb.b0(bm.M(14.0f), nwb.r1(0.08f, getThemedColor(i4))));
        this.n.addView(this.y, k1f.t(-2, 28, 49, 0, 8, 0, 0));
        ic6 ic6Var = new ic6(context, getResourceProvider());
        this.E = ic6Var;
        lxb.X(ic6Var, nwb.q7, getResourceProvider());
        ic6 ic6Var2 = this.E;
        int i6 = nwb.Di;
        lxb.G(ic6Var2, i6, getResourceProvider());
        this.E.setTextSize(1, 14.0f);
        this.E.setGravity(17);
        this.E.setTypeface(bm.o());
        this.E.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        this.E.setAlpha(0.0f);
        this.n.addView(this.E, k1f.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.F = linearLayout2;
        linearLayout2.setOrientation(1);
        this.F.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        this.F.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, getThemedColor(i2)), getThemedColor(i2), getThemedColor(i2)}));
        TextView textView5 = new TextView(context);
        this.G = textView5;
        textView5.setTextSize(1, 15.0f);
        this.G.setGravity(17);
        this.G.setPadding(bm.M(10.0f), bm.M(4.0f), bm.M(10.0f), bm.M(4.0f));
        lxb.X(this.G, i6, getResourceProvider());
        TextView textView6 = this.G;
        if (this.e) {
            i = 2131742474;
        } else {
            i = 2131742572;
        }
        textView6.setText(kh6.M0(i, null));
        w7f.a(this.G);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final q3d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                q3d q3dVar = this.b;
                switch (b) {
                    case 0:
                        q3dVar.g0();
                        return;
                    default:
                        q3dVar.n0();
                        return;
                }
            }
        });
        TextView m = js8.m(this.F, this.G, k1f.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.H = m;
        m.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        lxb.X(this.H, i4, getResourceProvider());
        TextView m2 = js8.m(this.F, this.H, k1f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.I = m2;
        m2.setTextSize(1, 13.0f);
        this.I.setGravity(17);
        lxb.X(this.I, i4, getResourceProvider());
        this.I.setText(kh6.M0(2131742518, null));
        this.I.setVisibility(8);
        this.F.addView(this.I, k1f.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.J = l61Var;
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final q3d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                q3d q3dVar = this.b;
                switch (b) {
                    case 0:
                        q3dVar.g0();
                        return;
                    default:
                        q3dVar.n0();
                        return;
                }
            }
        });
        this.F.addView(this.J, k1f.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.F, k1f.e(-1, -2, 87));
        q0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != dv7.e4 && i != dv7.g4) {
            return;
        }
        if (this.K && !this.M && this.h != null && k0() > 0 && !TextUtils.equals(this.L, h0(k0()))) {
            g0();
        } else {
            q0();
        }
    }

    public final long e0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = l0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void g0() {
        long k0 = k0();
        if (k0 <= 0) {
            gy0.APP_ERROR.a();
            return;
        }
        String h0 = h0(k0);
        this.L = h0;
        this.f.setAmountText(h0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.K = true;
        q0();
    }

    public final void i0(Context context) {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            bm.w1(this.h);
        }
        t3d.h(context, this.currentAccount, getResourceProvider(), null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.N(str)) {
            this.M = false;
            q0();
        } else if (str != null) {
            this.M = false;
            q0();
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
                    M0 = kh6.M0(2131742556, null);
                    break;
                case 1:
                    M0 = kh6.M0(2131742518, null);
                    break;
                case 2:
                    M0 = kh6.M0(2131742553, null);
                    break;
                case 3:
                    M0 = kh6.M0(2131742462, null);
                    break;
                case 4:
                    M0 = kh6.M0(2131749568, null);
                    break;
                case 5:
                    M0 = kh6.M0(2131742557, null);
                    break;
                case 6:
                    M0 = kh6.M0(2131742550, null);
                    break;
                case 7:
                    M0 = kh6.M0(2131742551, null);
                    break;
                case '\b':
                    M0 = kh6.M0(2131742517, null);
                    break;
                case '\t':
                    M0 = kh6.M0(2131742555, null);
                    break;
                case '\n':
                    M0 = kh6.M0(2131742552, null);
                    break;
                case 11:
                    M0 = kh6.M0(2131742554, null);
                    break;
                case '\f':
                    M0 = kh6.M0(2131742549, null);
                    break;
                default:
                    M0 = null;
                    break;
            }
            if (M0 != null) {
                m41.b0(this).t(M0, null).j();
            } else {
                m41.b0(this).f0(str, false);
            }
            t85.c(this.currentAccount).g(true);
        } else {
            if (this.e) {
                if (z) {
                    V = kh6.M0(2131742463, null);
                } else {
                    V = kh6.V(null, null, 2131742461, c.w(j, false));
                }
            } else {
                if (z) {
                    j = k0();
                }
                V = kh6.V(null, null, 2131742528, c.w(j, false));
            }
            finishFragment();
            m41.Y().Q(2131623990, 36, V).j();
        }
    }

    public final long k0() {
        int i = this.currentAccount;
        if (this.e) {
            TL_wallet.walletStakingInfo b = t85.c(i).b();
            if (b == null) {
                return 0L;
            }
            return b.staked;
        }
        return Math.max(0L, c.D(i).A() - 1060000000);
    }

    public final CharSequence m0(long j) {
        TL_wallet.walletStakingInfo b = t85.c(this.currentAccount).b();
        if (b != null) {
            t85 c = t85.c(this.currentAccount);
            long j2 = this.S;
            if (c.b != null) {
                long j3 = c.c;
                if (j3 > 0 && j3 >= j2) {
                    c D = c.D(this.currentAccount);
                    if (D.I() && !D.J()) {
                        return kh6.M0(2131742517, null);
                    }
                    if (b.halted) {
                        return kh6.M0(2131742554, null);
                    }
                    boolean z = this.e;
                    if (!z) {
                        if (b.deposits_closed) {
                            return kh6.M0(2131742556, null);
                        }
                    } else if (b.staked <= 0) {
                        return kh6.M0(2131742552, null);
                    } else {
                        if (c.D(this.currentAccount).A() < 1055000000) {
                            return r0(kh6.V(null, null, 2131742470, c.w(1050000000L, false)));
                        }
                    }
                    if (j > 0) {
                        if (z) {
                            if (j < 100000000 && !o0(j)) {
                                return kh6.V(null, null, 2131742566, c.w(100000000L, false));
                            }
                            long j4 = b.staked;
                            if (j > j4 && !this.K) {
                                return kh6.V(null, null, 2131742563, c.x(c.t(j4, false)));
                            }
                        } else if (j < 1000000000) {
                            return kh6.V(null, null, 2131742566, c.w(1000000000L, false));
                        } else {
                            if (!this.K && j > k0()) {
                                long A = ((((1060000000 + j) - c.D(this.currentAccount).A()) + 9999999) / 10000000) * 10000000;
                                if (j <= c.D(this.currentAccount).A()) {
                                    return r0(kh6.V(null, null, 2131742565, c.w(A, false)));
                                }
                                return r0(kh6.M0(2131742667, null));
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

    public final void n0() {
        View view;
        long min;
        if (!this.M && this.J != null) {
            long e0 = e0();
            CharSequence m0 = m0(e0);
            if (m0 == null) {
                long j = 0;
                if (e0 > 0 && !t85.c(this.currentAccount).f()) {
                    final boolean o0 = o0(e0);
                    if (this.h != null) {
                        this.fragmentView.requestFocus();
                        bm.w1(this.h);
                    }
                    this.M = true;
                    q0();
                    o3d o3dVar = new o3d(this, o0, e0);
                    t85 c = t85.c(this.currentAccount);
                    if (this.e) {
                        TL_wallet.unstake unstakeVar = new TL_wallet.unstake();
                        unstakeVar.withdraw_all = o0;
                        if (o0) {
                            e0 = 0;
                        }
                        unstakeVar.amount = e0;
                        c.j(unstakeVar, true, new ul4((byte) 25), new ul4((byte) 26), new ul4((byte) 27), o3dVar);
                        return;
                    }
                    if (o0) {
                        min = 0;
                    } else {
                        min = Math.min(e0, k0());
                    }
                    final TL_wallet.stake stakeVar = new TL_wallet.stake();
                    stakeVar.stake_all = o0;
                    if (!o0) {
                        j = 1000000000 + min;
                    }
                    stakeVar.amount = j;
                    final long A = c.D(c.a).A();
                    c.j(stakeVar, true, new r85() {
                        @Override
                        public final String mo24a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                            long j2 = walletstakingprepared.value;
                            if (o0) {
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
                    }, new ul4((byte) 28), new ul4((byte) 29), o3dVar);
                    return;
                }
            }
            gy0.APP_ERROR.a();
            if (TextUtils.isEmpty(m0)) {
                view = this.h;
            } else {
                view = this.E;
            }
            int i = -this.O;
            this.O = i;
            bm.D3(i, view, null);
        }
    }

    public final boolean o0(long j) {
        if (!this.K) {
            if (this.e) {
                long k0 = k0();
                if (j >= k0 || k0 - j < 100000000) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, dv7.e4);
        getNotificationCenter().a(this, dv7.g4);
        this.S = SystemClock.elapsedRealtime();
        t85.c(this.currentAccount).g(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.e4);
        getNotificationCenter().n(this, dv7.g4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.P = i4;
        if (this.F != null) {
            int max = Math.max(0, this.Q - i4);
            this.F.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f) + this.P);
            if (this.R != max) {
                this.F.animate().cancel();
                this.F.animate().translationY(-max).setDuration(320L).setInterpolator(t63.h).start();
                this.R = max;
            }
        }
    }

    @Override
    public final sbd onInsetsInternal(View view, sbd sbdVar) {
        this.Q = sbdVar.a.f(8).d;
        return super.onInsetsInternal(view, sbdVar);
    }

    @Override
    public final void onPause() {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            bm.w1(this.h);
        }
        super.onPause();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && (editTextBoldCursor = this.h) != null) {
            editTextBoldCursor.requestFocus();
            bm.H3(this.h);
        }
    }

    public final void p0(boolean z) {
        int i;
        if (this.V == z) {
            return;
        }
        this.V = z;
        ImageView imageView = this.s;
        if (z) {
            i = 2131232337;
        } else {
            i = 2131231130;
        }
        imageView.setImageResource(i);
    }

    public final void q0() {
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
        t85 c = t85.c(this.currentAccount);
        TL_wallet.walletStakingInfo b = t85.c(this.currentAccount).b();
        long e0 = e0();
        if (b != null) {
            d = b.apr;
        } else {
            d = 0.0d;
        }
        String b2 = t3d.b(d);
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
            if (e0 > j2) {
                j5 = j4;
                j6 = Math.min(e0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int k = c.k();
            if (j7 <= j2) {
                p0(false);
                this.w.setText(kh6.M0(2131742471, null));
                this.x.setText(kh6.M0(2131742472, null));
                j = j2;
                str2 = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z6 = false;
                if (min <= j2) {
                    p0(true);
                    str2 = null;
                    this.w.setText(kh6.M0(2131742466, null));
                    TextView textView = this.x;
                    SpannableStringBuilder x = c.x(t3d.d(j7));
                    if (k <= 0) {
                        a02 = kh6.M0(2131742527, null);
                    } else {
                        a02 = kh6.a0(null, null, 2131742546, kh6.c0(Math.max(60, k)));
                    }
                    textView.setText(kh6.V(null, null, 2131742467, x, a02));
                    r16 = z6;
                } else {
                    str2 = null;
                    p0(true);
                    this.w.setText(kh6.M0(2131742464, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    f0(spannableStringBuilder, 1, kh6.V(null, null, 2131742468, c.x(t3d.d(min))));
                    spannableStringBuilder.append('\n');
                    SpannableStringBuilder x2 = c.x(t3d.d(j7));
                    if (k <= 0) {
                        a0 = kh6.M0(2131742527, null);
                    } else {
                        a0 = kh6.a0(null, null, 2131742546, kh6.c0(Math.max(60, k)));
                    }
                    f0(spannableStringBuilder, 2, kh6.V(null, null, 2131742469, x2, a0));
                    this.x.setText(spannableStringBuilder);
                    r16 = z6;
                }
            }
            TextView textView2 = this.H;
            Object[] objArr = new Object[1];
            objArr[r16] = c.x(t3d.d(j5));
            textView2.setText(kh6.V(str2, str2, 2131742563, objArr));
            z = r16;
        } else {
            j = 0;
            p0(false);
            if (e0 > 0 && b != null) {
                this.w.setText(kh6.V(null, null, 2131742567, t3d.c(t3d.j(b.apr, e0))));
                this.x.setText(kh6.a0(null, null, 2131742568, b2));
            } else {
                this.w.setText(kh6.a0(null, null, 2131742569, b2));
                this.x.setText(kh6.M0(2131742570, null));
            }
            z = false;
            this.H.setText(kh6.V(null, null, 2131742769, c.x(t3d.d(c.D(this.currentAccount).A()))));
        }
        this.y.setText("≈ " + ((Object) D.q(e0, z)));
        CharSequence m0 = m0(e0);
        boolean isEmpty = TextUtils.isEmpty(m0);
        boolean z7 = !isEmpty;
        if (!isEmpty) {
            this.E.setText(m0);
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
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(t63.h).start();
        }
        DecimalFormat decimalFormat = this.U;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.U = decimalFormat;
        }
        int i3 = (e0 > j ? 1 : (e0 == j ? 0 : -1));
        if (i3 > 0) {
            str = decimalFormat.format(BigDecimal.valueOf(e0, 9));
        } else {
            str = "";
        }
        if (z4) {
            i = 2131742473;
        } else {
            i = 2131742571;
        }
        l61 l61Var = this.J;
        if (TextUtils.isEmpty(str)) {
            if (z4) {
                i2 = 2131742465;
            } else {
                i2 = 2131742564;
            }
            V = kh6.M0(i2, null);
            z2 = false;
        } else {
            z2 = false;
            V = kh6.V(null, null, i, t3d.e(str, true));
        }
        l61Var.i(V, true, true);
        boolean f5 = c.f();
        l61 l61Var2 = this.J;
        if (m0 == null && i3 > 0 && !f5) {
            z3 = true;
        } else {
            z3 = z2;
        }
        l61Var2.setEnabled(z3);
        this.J.setLoading(this.M);
        TextView textView3 = this.G;
        if (k0() <= j) {
            z5 = z2;
        }
        textView3.setEnabled(z5);
        TextView textView4 = this.G;
        if (k0() <= j) {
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

    public final SpannableStringBuilder r0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) kh6.M0(2131742721, null));
        spannableStringBuilder.append((CharSequence) " >");
        wo2 wo2Var = new wo2(2131232723, 0);
        float O = bm.O(0.66f);
        wo2Var.r = 0.0f;
        wo2Var.s = O;
        spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new j41(this, (byte) 13), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
    }
}
