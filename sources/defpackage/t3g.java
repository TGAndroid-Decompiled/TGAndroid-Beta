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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class t3g extends mgf implements ss7 {
    public aa6 H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public TextView L;
    public k61 M;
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
    public d3g f;
    public EditTextBoldCursor h;
    public nve n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int R = 6;
    public final gc W = new gc(this, (byte) 17);
    public final tof Y = new tof(this, (byte) 27);
    public final t2g Z = new t2g(this, (byte) 1);

    public t3g(boolean z) {
        this.e = z;
    }

    public static int k0(t3g t3gVar) {
        return t3gVar.currentAccount;
    }

    public static void m0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new tsf(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String p0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal t0(String str) {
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

    public final SpannableStringBuilder A0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) rf6.M0(2131742543, null));
        spannableStringBuilder.append((CharSequence) " >");
        fn2 fn2Var = new fn2(2131232728, 0);
        float O = pm.O(0.66f);
        fn2Var.r = 0.0f;
        fn2Var.s = O;
        spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new g41(this, (byte) 16), length, spannableStringBuilder.length(), 33);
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
        int i2 = ave.X5;
        bwe.h(i2, getResourceProvider(), view);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = pm.M(22.0f);
        int i3 = ave.U6;
        ShapeDrawable Z = ave.Z(M, getThemedColor(i3));
        xve M2 = bwe.M(i3);
        wue resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Z);
        bwe.j(frameLayout2, Z, M2, null, resourceProvider);
        frameLayout.addView(this.r, g2i.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        z0();
        ImageView g = vei.g(context, 40);
        this.s = g;
        this.r.addView(g, g2i.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, g2i.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(pm.o());
        bwe.X(this.w, ave.A6, getResourceProvider());
        linearLayout.addView(this.w, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i4 = ave.t6;
        bwe.X(textView3, i4, getResourceProvider());
        linearLayout.addView(this.x, g2i.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232197);
        bwe.s(imageView, i4, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i5 = ave.c6;
        rq9 d0 = ave.d0(getThemedColor(i5), 1, -1);
        xve M3 = bwe.M(i5);
        wue resourceProvider2 = getResourceProvider();
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new kpe(this, context, (byte) 22));
        this.r.addView(imageView, g2i.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        nve nveVar = new nve((byte) 24, context, this);
        this.n = nveVar;
        nveVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, g2i.e(-1, -2, 17));
        d3g d3gVar = new d3g(0, getResourceProvider(), context);
        this.f = d3gVar;
        this.n.addView(d3gVar, g2i.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.F(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new aw1((byte) 1)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new lef(this, (byte) 4));
        this.h.addTextChangedListener(new yhb(this, (byte) 12));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(pm.r1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        bwe.Y(this.y, bwe.p(i2, i4), getResourceProvider());
        this.y.setBackground(ave.Z(pm.M(14.0f), ave.q1(0.08f, getThemedColor(i4))));
        this.n.addView(this.y, g2i.t(-2, 28, 49, 0, 8, 0, 0));
        aa6 aa6Var = new aa6(context, getResourceProvider());
        this.H = aa6Var;
        bwe.X(aa6Var, ave.k7, getResourceProvider());
        aa6 aa6Var2 = this.H;
        int i6 = ave.xi;
        bwe.G(aa6Var2, i6, getResourceProvider());
        this.H.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        this.H.setTypeface(pm.o());
        this.H.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        this.H.setAlpha(0.0f);
        this.n.addView(this.H, g2i.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(1);
        this.I.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        this.I.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, getThemedColor(i2)), getThemedColor(i2), getThemedColor(i2)}));
        TextView textView5 = new TextView(context);
        this.J = textView5;
        textView5.setTextSize(1, 15.0f);
        this.J.setGravity(17);
        this.J.setPadding(pm.M(10.0f), pm.M(4.0f), pm.M(10.0f), pm.M(4.0f));
        bwe.X(this.J, i6, getResourceProvider());
        TextView textView6 = this.J;
        if (this.e) {
            i = 2131742292;
        } else {
            i = 2131742393;
        }
        textView6.setText(rf6.M0(i, null));
        u8i.a(this.J);
        this.J.setOnClickListener(new View.OnClickListener(this) {
            public final t3g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t3g t3gVar = this.b;
                switch (b) {
                    case 0:
                        t3gVar.n0();
                        return;
                    default:
                        t3gVar.v0();
                        return;
                }
            }
        });
        TextView l = dd8.l(this.I, this.J, g2i.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.K = l;
        l.setTextSize(1, 14.0f);
        this.K.setGravity(17);
        bwe.X(this.K, i4, getResourceProvider());
        TextView l2 = dd8.l(this.I, this.K, g2i.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.L = l2;
        l2.setTextSize(1, 13.0f);
        this.L.setGravity(17);
        bwe.X(this.L, i4, getResourceProvider());
        this.L.setText(rf6.M0(2131742336, null));
        this.L.setVisibility(8);
        this.I.addView(this.L, g2i.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        k61 k61Var = new k61(getResourceProvider(), context, true);
        k61Var.setRoundRadius(24);
        this.M = k61Var;
        k61Var.setOnClickListener(new View.OnClickListener(this) {
            public final t3g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t3g t3gVar = this.b;
                switch (b) {
                    case 0:
                        t3gVar.n0();
                        return;
                    default:
                        t3gVar.v0();
                        return;
                }
            }
        });
        this.I.addView(this.M, g2i.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.I, g2i.e(-1, -2, 87));
        y0();
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new wh0(this, frameLayout, (byte) 12);
        this.simpleActionBar.setButtonsGlassColorProvider(u3h.l(i2, 808661811, getResourceProvider()));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.i4 && i != ws7.k4) {
            return;
        }
        if (this.N && !this.P && this.h != null && s0() > 0 && !TextUtils.equals(this.O, p0(s0()))) {
            n0();
        } else {
            y0();
        }
    }

    @Override
    public final CharSequence f0() {
        int i;
        if (this.e) {
            i = 2131742283;
        } else {
            i = 2131742385;
        }
        return rf6.M0(i, null);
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

    public final long l0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = t0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void n0() {
        long s0 = s0();
        if (s0 <= 0) {
            dy0.APP_ERROR.a();
            return;
        }
        String p0 = p0(s0);
        this.O = p0;
        this.f.setAmountText(p0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.N = true;
        y0();
    }

    public final void o0() {
        this.X = false;
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return;
        }
        editTextBoldCursor.removeCallbacks(this.Y);
        this.fragmentView.requestFocus();
        pm.x1(this.h);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, ws7.i4);
        getNotificationCenter().a(this, ws7.k4);
        this.V = SystemClock.elapsedRealtime();
        h85.e(this.currentAccount).k(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.i4);
        getNotificationCenter().n(this, ws7.k4);
        if (this.P) {
            h85.e(this.currentAccount).a();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        z0();
        if (this.I != null) {
            int max = Math.max(0, this.T - this.S);
            this.I.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f) + this.S);
            if (this.U != max) {
                this.I.animate().cancel();
                this.I.animate().translationY(-max).setDuration(320L).setInterpolator(t43.h).start();
                this.U = max;
            }
        }
    }

    @Override
    public final qbg onInsetsInternal(View view, qbg qbgVar) {
        this.T = qbgVar.a.f(8).d;
        return super.onInsetsInternal(view, qbgVar);
    }

    @Override
    public final void onPause() {
        if (this.P && h85.e(this.currentAccount).a()) {
            this.P = false;
            y0();
        }
        o0();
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
                tof tofVar = this.Y;
                editTextBoldCursor2.removeCallbacks(tofVar);
                this.h.post(tofVar);
            }
        }
    }

    public final void q0(Context context) {
        o0();
        vei.i(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void r0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.P(str)) {
            this.P = false;
            y0();
        } else if (str != null) {
            this.P = false;
            y0();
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
                    M0 = rf6.M0(2131742377, null);
                    break;
                case 1:
                    M0 = rf6.M0(2131742336, null);
                    break;
                case 2:
                    M0 = rf6.M0(2131742374, null);
                    break;
                case 3:
                    M0 = rf6.M0(2131742280, null);
                    break;
                case 4:
                    M0 = rf6.M0(2131749487, null);
                    break;
                case 5:
                    M0 = rf6.M0(2131742378, null);
                    break;
                case 6:
                    M0 = rf6.M0(2131742371, null);
                    break;
                case 7:
                    M0 = rf6.M0(2131742372, null);
                    break;
                case '\b':
                    M0 = rf6.M0(2131742335, null);
                    break;
                case '\t':
                    M0 = rf6.M0(2131742376, null);
                    break;
                case '\n':
                    M0 = rf6.M0(2131742373, null);
                    break;
                case 11:
                    M0 = rf6.M0(2131742375, null);
                    break;
                case '\f':
                    M0 = rf6.M0(2131742370, null);
                    break;
                default:
                    M0 = null;
                    break;
            }
            if (M0 != null) {
                j41.b0(this).t(M0, null).j();
            } else {
                j41.b0(this).g0(str, false);
            }
            h85.e(this.currentAccount).k(true);
        } else {
            if (this.e) {
                if (z) {
                    V = rf6.M0(2131742281, null);
                } else {
                    V = rf6.V(null, null, 2131742279, c.y(j, false));
                }
            } else {
                if (z) {
                    j = s0();
                }
                V = rf6.V(null, null, 2131742346, c.y(j, false));
            }
            finishFragment();
            j41.Y().Q(2131623990, 36, V).j();
        }
    }

    public final long s0() {
        int i = this.currentAccount;
        if (this.e) {
            avd d = h85.e(i).d();
            if (d == null) {
                return 0L;
            }
            return d.staked;
        }
        return Math.max(0L, c.F(i).C() - 1060000000);
    }

    public final CharSequence u0(long j) {
        avd d = h85.e(this.currentAccount).d();
        if (d != null) {
            h85 e = h85.e(this.currentAccount);
            long j2 = this.V;
            if (e.b != null) {
                long j3 = e.c;
                if (j3 > 0 && j3 >= j2) {
                    c F = c.F(this.currentAccount);
                    if (F.K() && !F.L()) {
                        return rf6.M0(2131742335, null);
                    }
                    if (d.halted) {
                        return rf6.M0(2131742375, null);
                    }
                    boolean z = this.e;
                    if (!z) {
                        if (d.deposits_closed) {
                            return rf6.M0(2131742377, null);
                        }
                    } else if (d.staked <= 0) {
                        return rf6.M0(2131742373, null);
                    } else {
                        if (c.F(this.currentAccount).C() < 1055000000) {
                            return A0(rf6.V(null, null, 2131742288, c.y(1050000000L, false)));
                        }
                    }
                    if (j > 0) {
                        if (z) {
                            if (j < 100000000 && !w0(j)) {
                                return rf6.V(null, null, 2131742387, c.y(100000000L, false));
                            }
                            long j4 = d.staked;
                            if (j > j4 && !this.N) {
                                return rf6.V(null, null, 2131742384, c.z(c.v(j4, false)));
                            }
                        } else if (j < 1000000000) {
                            return rf6.V(null, null, 2131742387, c.y(1000000000L, false));
                        } else {
                            if (!this.N && j > s0()) {
                                long C = ((((1060000000 + j) - c.F(this.currentAccount).C()) + 9999999) / 10000000) * 10000000;
                                if (j <= c.F(this.currentAccount).C()) {
                                    return A0(rf6.V(null, null, 2131742386, c.y(C, false)));
                                }
                                return A0(rf6.M0(2131742489, null));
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
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        View view;
        long min;
        if (!this.P && this.M != null) {
            long l0 = l0();
            CharSequence u0 = u0(l0);
            if (u0 == null) {
                long j = 0;
                if (l0 > 0 && !h85.e(this.currentAccount).j()) {
                    final boolean w0 = w0(l0);
                    o0();
                    this.P = true;
                    y0();
                    r3g r3gVar = new r3g(this, w0, l0);
                    h85 e = h85.e(this.currentAccount);
                    if (this.e) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.withdraw_all = w0;
                        if (w0) {
                            l0 = 0;
                        }
                        tLMethod.amount = l0;
                        e.n(tLMethod, true, new c85((byte) 0), new c85((byte) 1), new c85((byte) 2), r3gVar);
                        return;
                    }
                    if (w0) {
                        min = 0;
                    } else {
                        min = Math.min(l0, s0());
                    }
                    final ?? tLMethod2 = new TLMethod();
                    tLMethod2.stake_all = w0;
                    if (!w0) {
                        j = 1000000000 + min;
                    }
                    tLMethod2.amount = j;
                    final long C = c.F(e.a).C();
                    e.n(tLMethod2, true, new f85() {
                        @Override
                        public final String mo5a(dvd dvdVar) {
                            long j2 = dvdVar.value;
                            if (w0) {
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
                    }, new c85((byte) 3), new tk4((byte) 29), r3gVar);
                    return;
                }
            }
            dy0.APP_ERROR.a();
            if (TextUtils.isEmpty(u0)) {
                view = this.h;
            } else {
                view = this.H;
            }
            int i = -this.R;
            this.R = i;
            pm.F3(i, view, null);
        }
    }

    public final boolean w0(long j) {
        if (!this.N) {
            if (this.e) {
                long s0 = s0();
                if (j >= s0 || s0 - j < 100000000) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void x0(boolean z) {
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

    public final void y0() {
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
        h85 e = h85.e(this.currentAccount);
        avd d2 = h85.e(this.currentAccount).d();
        long l0 = l0();
        if (d2 != null) {
            d = d2.apr;
        } else {
            d = 0.0d;
        }
        String b = vei.b(d);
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
            if (l0 > j2) {
                j5 = j4;
                j6 = Math.min(l0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int o = e.o();
            if (j7 <= j2) {
                x0(false);
                this.w.setText(rf6.M0(2131742289, null));
                this.x.setText(rf6.M0(2131742290, null));
                j = j2;
                str2 = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z6 = false;
                if (min <= j2) {
                    x0(true);
                    str2 = null;
                    this.w.setText(rf6.M0(2131742284, null));
                    TextView textView = this.x;
                    SpannableStringBuilder z7 = c.z(vei.d(j7));
                    if (o <= 0) {
                        a02 = rf6.M0(2131742345, null);
                    } else {
                        a02 = rf6.a0(null, null, 2131742367, rf6.c0(Math.max(60, o)));
                    }
                    textView.setText(rf6.V(null, null, 2131742285, z7, a02));
                    r16 = z6;
                } else {
                    str2 = null;
                    x0(true);
                    this.w.setText(rf6.M0(2131742282, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    m0(spannableStringBuilder, 1, rf6.V(null, null, 2131742286, c.z(vei.d(min))));
                    spannableStringBuilder.append('\n');
                    SpannableStringBuilder z8 = c.z(vei.d(j7));
                    if (o <= 0) {
                        a0 = rf6.M0(2131742345, null);
                    } else {
                        a0 = rf6.a0(null, null, 2131742367, rf6.c0(Math.max(60, o)));
                    }
                    m0(spannableStringBuilder, 2, rf6.V(null, null, 2131742287, z8, a0));
                    this.x.setText(spannableStringBuilder);
                    r16 = z6;
                }
            }
            TextView textView2 = this.K;
            Object[] objArr = new Object[1];
            objArr[r16] = c.z(vei.d(j5));
            textView2.setText(rf6.V(str2, str2, 2131742384, objArr));
            z = r16;
        } else {
            j = 0;
            x0(false);
            FrameLayout frameLayout = this.r;
            if (d2 != null) {
                i = 0;
            } else {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (l0 > 0 && d2 != null) {
                this.w.setText(rf6.V(null, null, 2131742388, vei.c(vei.l(d2.apr, l0))));
                this.x.setText(rf6.a0(null, null, 2131742389, b));
            } else {
                this.w.setText(rf6.a0(null, null, 2131742390, b));
                this.x.setText(rf6.M0(2131742391, null));
            }
            z = false;
            this.K.setText(rf6.V(null, null, 2131742592, c.z(vei.d(c.F(this.currentAccount).C()))));
        }
        this.y.setText("≈ " + ((Object) F.s(l0, z)));
        CharSequence u0 = u0(l0);
        boolean isEmpty = TextUtils.isEmpty(u0);
        boolean z9 = !isEmpty;
        if (!isEmpty) {
            this.H.setText(u0);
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
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(t43.h).start();
        }
        DecimalFormat decimalFormat = this.a0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.a0 = decimalFormat;
        }
        int i4 = (l0 > j ? 1 : (l0 == j ? 0 : -1));
        if (i4 > 0) {
            str = decimalFormat.format(BigDecimal.valueOf(l0, 9));
        } else {
            str = "";
        }
        if (z4) {
            i2 = 2131742291;
        } else {
            i2 = 2131742392;
        }
        k61 k61Var = this.M;
        if (TextUtils.isEmpty(str)) {
            if (z4) {
                i3 = 2131742283;
            } else {
                i3 = 2131742385;
            }
            V = rf6.M0(i3, null);
            z2 = false;
        } else {
            z2 = false;
            V = rf6.V(null, null, i2, vei.f(str, true));
        }
        k61Var.i(V, true, true);
        boolean j8 = e.j();
        k61 k61Var2 = this.M;
        if (u0 == null && i4 > 0 && !j8) {
            z3 = true;
        } else {
            z3 = z2;
        }
        k61Var2.setEnabled(z3);
        this.M.setLoading(this.P);
        TextView textView3 = this.J;
        if (s0() <= j) {
            z5 = z2;
        }
        textView3.setEnabled(z5);
        TextView textView4 = this.J;
        if (s0() <= j) {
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

    public final void z0() {
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int M = pm.M(8.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.r.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
    }

    @Override
    public final void i0(aff affVar, View view) {
    }
}
