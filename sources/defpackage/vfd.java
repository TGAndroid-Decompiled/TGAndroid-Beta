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
public final class vfd extends msc implements r18 {
    public mi6 H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public TextView L;
    public f71 M;
    public boolean N;
    public String O;
    public boolean P;
    public boolean Q;
    public int S;
    public int T;
    public int U;
    public long V;
    public DecimalFormat X;
    public boolean Y;
    public final boolean e;
    public efd f;
    public EditTextBoldCursor h;
    public y6c n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int R = 6;
    public final od W = new od(this, (byte) 14);

    public vfd(boolean z) {
        this.e = z;
    }

    public static int k0(vfd vfdVar) {
        return vfdVar.currentAccount;
    }

    public static void m0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new n4d(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String o0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal s0(String str) {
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
    public final View createView(Context context) {
        int i;
        View createView = super.createView(context);
        this.fragmentView = createView;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i2 = j6c.X5;
        m7c.h(i2, getResourceProvider(), view);
        m7c.h(i2, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = cm.M(22.0f);
        int i3 = j6c.U6;
        ShapeDrawable Y = j6c.Y(M, getThemedColor(i3));
        i7c M2 = m7c.M(i3);
        f6c resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Y);
        m7c.j(frameLayout2, Y, M2, null, resourceProvider);
        frameLayout.addView(this.r, zdf.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        ImageView g = yfd.g(context, 40);
        this.s = g;
        this.r.addView(g, zdf.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, zdf.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(cm.o());
        m7c.X(this.w, j6c.A6, getResourceProvider());
        linearLayout.addView(this.w, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i4 = j6c.t6;
        m7c.X(textView3, i4, getResourceProvider());
        linearLayout.addView(this.x, zdf.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232196);
        m7c.s(imageView, i4, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i5 = j6c.c6;
        w2a c0 = j6c.c0(getThemedColor(i5), 1, -1);
        i7c M3 = m7c.M(i5);
        f6c resourceProvider2 = getResourceProvider();
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new n0c(this, context, (byte) 22));
        this.r.addView(imageView, zdf.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        y6c y6cVar = new y6c((byte) 24, context, this);
        this.n = y6cVar;
        y6cVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, zdf.e(-1, -2, 17));
        efd efdVar = new efd(0, getResourceProvider(), context);
        this.f = efdVar;
        this.n.addView(efdVar, zdf.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.D(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new cy1((byte) 1)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new dvc(this, (byte) 3));
        this.h.addTextChangedListener(new ufd(this, (byte) 0));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(cm.q1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        m7c.Y(this.y, m7c.p(i2, i4), getResourceProvider());
        this.y.setBackground(j6c.Y(cm.M(14.0f), j6c.p1(0.08f, getThemedColor(i4))));
        this.n.addView(this.y, zdf.t(-2, 28, 49, 0, 8, 0, 0));
        mi6 mi6Var = new mi6(context, getResourceProvider());
        this.H = mi6Var;
        m7c.X(mi6Var, j6c.k7, getResourceProvider());
        mi6 mi6Var2 = this.H;
        int i6 = j6c.xi;
        m7c.G(mi6Var2, i6, getResourceProvider());
        this.H.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        this.H.setTypeface(cm.o());
        this.H.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        this.H.setAlpha(0.0f);
        this.n.addView(this.H, zdf.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(1);
        this.I.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(12.0f));
        this.I.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, getThemedColor(i2)), getThemedColor(i2), getThemedColor(i2)}));
        TextView textView5 = new TextView(context);
        this.J = textView5;
        textView5.setTextSize(1, 15.0f);
        this.J.setGravity(17);
        this.J.setPadding(cm.M(10.0f), cm.M(4.0f), cm.M(10.0f), cm.M(4.0f));
        m7c.X(this.J, i6, getResourceProvider());
        TextView textView6 = this.J;
        if (this.e) {
            i = 2131742402;
        } else {
            i = 2131742503;
        }
        textView6.setText(on6.M0(i, null));
        nkf.a(this.J);
        this.J.setOnClickListener(new View.OnClickListener(this) {
            public final vfd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vfd vfdVar = this.b;
                switch (b) {
                    case 0:
                        vfdVar.n0();
                        return;
                    default:
                        vfdVar.u0();
                        return;
                }
            }
        });
        TextView m = wz8.m(this.I, this.J, zdf.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.K = m;
        m.setTextSize(1, 14.0f);
        this.K.setGravity(17);
        m7c.X(this.K, i4, getResourceProvider());
        TextView m2 = wz8.m(this.I, this.K, zdf.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.L = m2;
        m2.setTextSize(1, 13.0f);
        this.L.setGravity(17);
        m7c.X(this.L, i4, getResourceProvider());
        this.L.setText(on6.M0(2131742446, null));
        this.L.setVisibility(8);
        this.I.addView(this.L, zdf.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        f71 f71Var = new f71(getResourceProvider(), context, true);
        f71Var.setRoundRadius(24);
        this.M = f71Var;
        f71Var.setOnClickListener(new View.OnClickListener(this) {
            public final vfd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vfd vfdVar = this.b;
                switch (b) {
                    case 0:
                        vfdVar.n0();
                        return;
                    default:
                        vfdVar.u0();
                        return;
                }
            }
        });
        this.I.addView(this.M, zdf.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.I, zdf.e(-1, -2, 87));
        x0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.e4 && i != v18.g4) {
            return;
        }
        if (this.N && !this.P && this.h != null && r0() > 0 && !TextUtils.equals(this.O, o0(r0()))) {
            n0();
        } else {
            x0();
        }
    }

    @Override
    public final CharSequence h0() {
        int i;
        if (this.e) {
            i = 2131742393;
        } else {
            i = 2131742495;
        }
        return on6.M0(i, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final long l0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = s0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void n0() {
        long r0 = r0();
        if (r0 <= 0) {
            uy0.APP_ERROR.a();
            return;
        }
        String o0 = o0(r0);
        this.O = o0;
        this.f.setAmountText(o0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.N = true;
        x0();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, v18.e4);
        getNotificationCenter().a(this, v18.g4);
        this.V = SystemClock.elapsedRealtime();
        ce5.c(this.currentAccount).g(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.e4);
        getNotificationCenter().n(this, v18.g4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        if (this.I != null) {
            int max = Math.max(0, this.T - i4);
            this.I.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(12.0f) + this.S);
            if (this.U != max) {
                this.I.animate().cancel();
                this.I.animate().translationY(-max).setDuration(320L).setInterpolator(i83.h).start();
                this.U = max;
            }
        }
    }

    @Override
    public final cod onInsetsInternal(View view, cod codVar) {
        this.T = codVar.a.f(8).d;
        return super.onInsetsInternal(view, codVar);
    }

    @Override
    public final void onPause() {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            cm.w1(this.h);
        }
        super.onPause();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && (editTextBoldCursor = this.h) != null) {
            editTextBoldCursor.requestFocus();
            cm.H3(this.h);
        }
    }

    public final void p0(Context context) {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            cm.w1(this.h);
        }
        yfd.i(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void q0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.N(str)) {
            this.P = false;
            x0();
        } else if (str != null) {
            this.P = false;
            x0();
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
                    M0 = on6.M0(2131742487, null);
                    break;
                case 1:
                    M0 = on6.M0(2131742446, null);
                    break;
                case 2:
                    M0 = on6.M0(2131742484, null);
                    break;
                case 3:
                    M0 = on6.M0(2131742390, null);
                    break;
                case 4:
                    M0 = on6.M0(2131749530, null);
                    break;
                case 5:
                    M0 = on6.M0(2131742488, null);
                    break;
                case 6:
                    M0 = on6.M0(2131742481, null);
                    break;
                case 7:
                    M0 = on6.M0(2131742482, null);
                    break;
                case '\b':
                    M0 = on6.M0(2131742445, null);
                    break;
                case '\t':
                    M0 = on6.M0(2131742486, null);
                    break;
                case '\n':
                    M0 = on6.M0(2131742483, null);
                    break;
                case 11:
                    M0 = on6.M0(2131742485, null);
                    break;
                case '\f':
                    M0 = on6.M0(2131742480, null);
                    break;
                default:
                    M0 = null;
                    break;
            }
            if (M0 != null) {
                d51.b0(this).t(M0, null).j();
            } else {
                d51.b0(this).f0(str, false);
            }
            ce5.c(this.currentAccount).g(true);
        } else {
            if (this.e) {
                if (z) {
                    V = on6.M0(2131742391, null);
                } else {
                    V = on6.V(null, null, 2131742389, c.w(j, false));
                }
            } else {
                if (z) {
                    j = r0();
                }
                V = on6.V(null, null, 2131742456, c.w(j, false));
            }
            finishFragment();
            d51.Y().Q(2131623990, 36, V).j();
        }
    }

    public final long r0() {
        int i = this.currentAccount;
        if (this.e) {
            TL_wallet.walletStakingInfo b = ce5.c(i).b();
            if (b == null) {
                return 0L;
            }
            return b.staked;
        }
        return Math.max(0L, c.D(i).A() - 1060000000);
    }

    public final CharSequence t0(long j) {
        TL_wallet.walletStakingInfo b = ce5.c(this.currentAccount).b();
        if (b != null) {
            ce5 c = ce5.c(this.currentAccount);
            long j2 = this.V;
            if (c.b != null) {
                long j3 = c.c;
                if (j3 > 0 && j3 >= j2) {
                    c D = c.D(this.currentAccount);
                    if (D.I() && !D.J()) {
                        return on6.M0(2131742445, null);
                    }
                    if (b.halted) {
                        return on6.M0(2131742485, null);
                    }
                    boolean z = this.e;
                    if (!z) {
                        if (b.deposits_closed) {
                            return on6.M0(2131742487, null);
                        }
                    } else if (b.staked <= 0) {
                        return on6.M0(2131742483, null);
                    } else {
                        if (c.D(this.currentAccount).A() < 1055000000) {
                            return y0(on6.V(null, null, 2131742398, c.w(1050000000L, false)));
                        }
                    }
                    if (j > 0) {
                        if (z) {
                            if (j < 100000000 && !v0(j)) {
                                return on6.V(null, null, 2131742497, c.w(100000000L, false));
                            }
                            long j4 = b.staked;
                            if (j > j4 && !this.N) {
                                return on6.V(null, null, 2131742494, c.x(c.t(j4, false)));
                            }
                        } else if (j < 1000000000) {
                            return on6.V(null, null, 2131742497, c.w(1000000000L, false));
                        } else {
                            if (!this.N && j > r0()) {
                                long A = ((((1060000000 + j) - c.D(this.currentAccount).A()) + 9999999) / 10000000) * 10000000;
                                if (j <= c.D(this.currentAccount).A()) {
                                    return y0(on6.V(null, null, 2131742496, c.w(A, false)));
                                }
                                return y0(on6.M0(2131742599, null));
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

    public final void u0() {
        View view;
        long min;
        if (!this.P && this.M != null) {
            long l0 = l0();
            CharSequence t0 = t0(l0);
            if (t0 == null) {
                long j = 0;
                if (l0 > 0 && !ce5.c(this.currentAccount).f()) {
                    final boolean v0 = v0(l0);
                    if (this.h != null) {
                        this.fragmentView.requestFocus();
                        cm.w1(this.h);
                    }
                    this.P = true;
                    x0();
                    tfd tfdVar = new tfd(this, v0, l0);
                    ce5 c = ce5.c(this.currentAccount);
                    if (this.e) {
                        TL_wallet.unstake unstakeVar = new TL_wallet.unstake();
                        unstakeVar.withdraw_all = v0;
                        if (v0) {
                            l0 = 0;
                        }
                        unstakeVar.amount = l0;
                        c.j(unstakeVar, true, new cq4((byte) 29), new wd5((byte) 0), new wd5((byte) 1), tfdVar);
                        return;
                    }
                    if (v0) {
                        min = 0;
                    } else {
                        min = Math.min(l0, r0());
                    }
                    final TL_wallet.stake stakeVar = new TL_wallet.stake();
                    stakeVar.stake_all = v0;
                    if (!v0) {
                        j = 1000000000 + min;
                    }
                    stakeVar.amount = j;
                    final long A = c.D(c.a).A();
                    c.j(stakeVar, true, new ae5() {
                        @Override
                        public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                            long j2 = walletstakingprepared.value;
                            if (v0) {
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
                    }, new wd5((byte) 2), new wd5((byte) 3), tfdVar);
                    return;
                }
            }
            uy0.APP_ERROR.a();
            if (TextUtils.isEmpty(t0)) {
                view = this.h;
            } else {
                view = this.H;
            }
            int i = -this.R;
            this.R = i;
            cm.D3(i, view, null);
        }
    }

    public final boolean v0(long j) {
        if (!this.N) {
            if (this.e) {
                long r0 = r0();
                if (j >= r0 || r0 - j < 100000000) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void w0(boolean z) {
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

    public final void x0() {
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
        if (this.M == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        ce5 c = ce5.c(this.currentAccount);
        TL_wallet.walletStakingInfo b = ce5.c(this.currentAccount).b();
        long l0 = l0();
        if (b != null) {
            d = b.apr;
        } else {
            d = 0.0d;
        }
        String b2 = yfd.b(d);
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
            if (l0 > j2) {
                j5 = j4;
                j6 = Math.min(l0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int k = c.k();
            if (j7 <= j2) {
                w0(false);
                this.w.setText(on6.M0(2131742399, null));
                this.x.setText(on6.M0(2131742400, null));
                j = j2;
                str2 = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z6 = false;
                if (min <= j2) {
                    w0(true);
                    str2 = null;
                    this.w.setText(on6.M0(2131742394, null));
                    TextView textView = this.x;
                    SpannableStringBuilder x = c.x(yfd.d(j7));
                    if (k <= 0) {
                        a02 = on6.M0(2131742455, null);
                    } else {
                        a02 = on6.a0(null, null, 2131742477, on6.c0(Math.max(60, k)));
                    }
                    textView.setText(on6.V(null, null, 2131742395, x, a02));
                    r16 = z6;
                } else {
                    str2 = null;
                    w0(true);
                    this.w.setText(on6.M0(2131742392, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    m0(spannableStringBuilder, 1, on6.V(null, null, 2131742396, c.x(yfd.d(min))));
                    spannableStringBuilder.append('\n');
                    SpannableStringBuilder x2 = c.x(yfd.d(j7));
                    if (k <= 0) {
                        a0 = on6.M0(2131742455, null);
                    } else {
                        a0 = on6.a0(null, null, 2131742477, on6.c0(Math.max(60, k)));
                    }
                    m0(spannableStringBuilder, 2, on6.V(null, null, 2131742397, x2, a0));
                    this.x.setText(spannableStringBuilder);
                    r16 = z6;
                }
            }
            TextView textView2 = this.K;
            Object[] objArr = new Object[1];
            objArr[r16] = c.x(yfd.d(j5));
            textView2.setText(on6.V(str2, str2, 2131742494, objArr));
            z = r16;
        } else {
            j = 0;
            w0(false);
            if (l0 > 0 && b != null) {
                this.w.setText(on6.V(null, null, 2131742498, yfd.c(yfd.l(b.apr, l0))));
                this.x.setText(on6.a0(null, null, 2131742499, b2));
            } else {
                this.w.setText(on6.a0(null, null, 2131742500, b2));
                this.x.setText(on6.M0(2131742501, null));
            }
            z = false;
            this.K.setText(on6.V(null, null, 2131742702, c.x(yfd.d(c.D(this.currentAccount).A()))));
        }
        this.y.setText("≈ " + ((Object) D.q(l0, z)));
        CharSequence t0 = t0(l0);
        boolean isEmpty = TextUtils.isEmpty(t0);
        boolean z7 = !isEmpty;
        if (!isEmpty) {
            this.H.setText(t0);
        }
        float f3 = 1.0f;
        if (z7 != this.Q) {
            this.Q = z7;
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
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(i83.h).start();
        }
        DecimalFormat decimalFormat = this.X;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.X = decimalFormat;
        }
        int i3 = (l0 > j ? 1 : (l0 == j ? 0 : -1));
        if (i3 > 0) {
            str = decimalFormat.format(BigDecimal.valueOf(l0, 9));
        } else {
            str = "";
        }
        if (z4) {
            i = 2131742401;
        } else {
            i = 2131742502;
        }
        f71 f71Var = this.M;
        if (TextUtils.isEmpty(str)) {
            if (z4) {
                i2 = 2131742393;
            } else {
                i2 = 2131742495;
            }
            V = on6.M0(i2, null);
            z2 = false;
        } else {
            z2 = false;
            V = on6.V(null, null, i, yfd.f(str, true));
        }
        f71Var.i(V, true, true);
        boolean f5 = c.f();
        f71 f71Var2 = this.M;
        if (t0 == null && i3 > 0 && !f5) {
            z3 = true;
        } else {
            z3 = z2;
        }
        f71Var2.setEnabled(z3);
        this.M.setLoading(this.P);
        TextView textView3 = this.J;
        if (r0() <= j) {
            z5 = z2;
        }
        textView3.setEnabled(z5);
        TextView textView4 = this.J;
        if (r0() <= j) {
            f3 = 0.5f;
        }
        textView4.setAlpha(f3);
        ?? r1 = this.L;
        if (f5 && !this.P && b != null) {
            r8 = z2;
        } else {
            r8 = 8;
        }
        r1.setVisibility(r8);
    }

    public final SpannableStringBuilder y0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) on6.M0(2131742653, null));
        spannableStringBuilder.append((CharSequence) " >");
        mq2 mq2Var = new mq2(2131232727, 0);
        float O = cm.O(0.66f);
        mq2Var.r = 0.0f;
        mq2Var.s = O;
        spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new a51(this, (byte) 13), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
    }
}
