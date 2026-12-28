package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ru0 extends e implements uv7 {
    public final vk1 H;
    public final vk1 I;
    public final vk1 J;
    public final vk1 K;
    public final vk1 L;
    public final vk1 M;
    public final SpannableStringBuilder N;
    public r7b O;
    public FrameLayout P;
    public FrameLayout Q;
    public tff R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public vo X;
    public vo Y;
    public ou0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public u92 d;
    public wc d0;
    public t4f e;
    public vb e0;
    public msa f;
    public v61 f0;
    public final so2[] g0;
    public cu8 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public vo j0;
    public vo k0;
    public v61 l0;
    public double m0;
    public int n;
    public n41 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public fo0 s;
    public m9b s0;
    public m9b t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public egd w;
    public final eu0 w0;
    public pqc x;
    public final int x0;
    public m9b y;

    public ru0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.H = vk1.a("XTR", ki6.M0(2131752904, null));
        this.I = vk1.a("XTR", ki6.M0(2131752902, null));
        this.J = vk1.a("XTR", ki6.M0(2131752901, null));
        this.K = vk1.a("TON", ki6.M0(2131752979, null));
        this.L = vk1.a("TON", ki6.M0(2131752978, null));
        this.M = vk1.a("TON", ki6.M0(2131752977, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new so2[1];
        this.w0 = new eu0(this, (byte) 0);
        this.x0 = -1;
        this.a = i;
        this.b = j;
        if (j == getUserConfig().e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (i == 0) {
            bv0.g(this.currentAccount).r(j);
            if (!z) {
                bv0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            bv0 g = bv0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = ki6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().r4.G2.f());
        } else {
            M0 = ki6.M0(2131752900, null);
        }
        this.N = nm.I2(nm.S2(M0, -1, 0, new eu0(this, (byte) 2), null), true);
    }

    public static String F0(int i) {
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = i3 - (i4 * 3600);
        int i6 = i5 / 60;
        int i7 = i5 - (i6 * 60);
        if (i2 == 0) {
            if (i4 == 0) {
                return String.format(Locale.ENGLISH, "%02d:%02d", Integer.valueOf(i6), Integer.valueOf(i7));
            }
            return String.format(Locale.ENGLISH, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i6), Integer.valueOf(i7));
        }
        Locale locale = Locale.ENGLISH;
        return ki6.a0(null, null, 2131746887, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public static int j0(ru0 ru0Var) {
        return ru0Var.currentAccount;
    }

    public static int k0(ru0 ru0Var) {
        return ru0Var.currentAccount;
    }

    public static wie l0(ru0 ru0Var) {
        return ru0Var.resourceProvider;
    }

    public static int m0(ru0 ru0Var) {
        return ru0Var.currentAccount;
    }

    public static int t0(ru0 ru0Var) {
        return ru0Var.currentAccount;
    }

    public final void A0() {
        showDialog(yk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void B0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        if (tL_error != null) {
            if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ke7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                }
                u41.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = ki6.M0(2131751220, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = aje.d5;
            cke.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (ki6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(nm.X2(ki6.M0(2131742210, null)));
            linearLayout.addView(textView, nqh.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231633);
            if (ki6.a0) {
                i2 = nm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = nm.M(9.0f);
            if (ki6.a0) {
                M = 0;
            } else {
                M = nm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            cke.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (ki6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(nm.X2(ki6.M0(2131751223, null)));
            if (ki6.a0) {
                linearLayout2.addView(textView2, nqh.o(-1, -2));
                linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, nqh.o(-2, -2));
                linearLayout2.addView(textView2, nqh.o(-1, -2));
            }
            LinearLayout m = rh4.m(activity, 0);
            linearLayout.addView(m, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231633);
            if (ki6.a0) {
                i4 = nm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = nm.M(9.0f);
            if (ki6.a0) {
                M2 = 0;
            } else {
                M2 = nm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            cke.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            cke.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (ki6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(nm.X2(ki6.M0(2131751222, null)));
            if (ki6.a0) {
                m.addView(textView3, nqh.o(-1, -2));
                i6 = 5;
                m.addView(imageView2, nqh.r(-2, -2, 5));
            } else {
                i6 = 5;
                m.addView(imageView2, nqh.o(-2, -2));
                m.addView(textView3, nqh.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(ki6.M0(2131751214, null), new fu0(this));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                cke.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (ki6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                g59.p(textView4, i7 | 48, null, 2131751221);
                linearLayout.addView(textView4, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(ki6.M0(2131747396, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(zeVar);
                return;
            } else {
                showDialog(zeVar);
                return;
            }
        }
        twoStepVerificationActivity.B0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            e21.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof fgd) {
            this.b0 = true;
            e21.w(getParentActivity(), ((fgd) tLObject).url, false);
        }
    }

    public final void C0() {
        long j;
        n41.e();
        egd h = bv0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().r4.G2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().r4.G2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        wc wcVar = this.d0;
        wcVar.setSelection(wcVar.getText().length());
        this.a0 = false;
        eu0 eu0Var = this.w0;
        nm.r(eu0Var);
        eu0Var.run();
    }

    public final void D0(d3f d3fVar) {
        boolean J = d3fVar.J(l7b.class);
        Object obj = d3fVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            wie resourceProvider = getResourceProvider();
            s7b.t1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            yk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) d3fVar.H, this.b, this.resourceProvider);
        } else if (d3fVar.d == 2) {
            presentFragment(new ai1(this.b));
        }
    }

    public final void E0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.X != null && this.Y != null) {
            long j = (long) (this.m0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s7b.j1(false, TextUtils.concat("XTR ", s7b.P0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
            }
            this.X.setText(spannableStringBuilder);
            this.Y.setText("≈" + ck0.h().e(j, "USD"));
            ou0 ou0Var = this.Z;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ou0Var.setVisibility(i2);
            if (this.b0) {
                this.a0 = true;
                wc wcVar = this.d0;
                long j2 = starsAmount.amount;
                this.c0 = j2;
                wcVar.setText(Long.toString(j2));
                wc wcVar2 = this.d0;
                wcVar2.setSelection(wcVar2.getText().length());
                this.a0 = false;
                vb vbVar = this.e0;
                if (this.c0 > 0) {
                    z = true;
                }
                vbVar.setEnabled(z);
            }
            this.T = i;
            eu0 eu0Var = this.w0;
            nm.r(eu0Var);
            eu0Var.run();
        }
    }

    public final void G0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        fo0 fo0Var = this.s;
        float f2 = 0.0f;
        if (fo0Var == null) {
            f = 0.0f;
        } else {
            f = fo0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * nm.M(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void H0() {
        vb vbVar = this.e0;
        if (vbVar.h0 && !vbVar.U) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.T > currentTime) {
                this.n0 = u41.b0(this).Q(2131624304, 36, nm.X2(ki6.a0(null, null, 2131752895, F0(this.T - currentTime)))).j();
            } else if (this.c0 < getMessagesController().r4.G2.f()) {
                u41.b0(this).M(getParentActivity().getResources().getDrawable(2131232791).mutate(), nm.S2(ki6.G((int) getMessagesController().r4.G2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new eu0(this, (byte) 1), null)).j();
            } else {
                long j = this.c0;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                hu0 hu0Var = new hu0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = hu0Var;
                this.e0.setLoading(true);
                twoStepVerificationActivity.F0(new gu0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        r7b r7bVar;
        int i;
        int i2;
        View view;
        boolean z;
        View view2;
        if (!this.a && this.c) {
            this.f = null;
            this.h = null;
            frameLayout = new FrameLayout(context);
        } else {
            msa msaVar = new msa(context);
            this.f = msaVar;
            msaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new u6g(this));
            msa msaVar2 = this.f;
            msaVar2.getClass();
            this.h = new cu8((byte) 10, context, msaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(aje.U6));
        this.d = new u92(context, null, false, getResourceProvider());
        qzc b2 = getMessagesController().b2(Long.valueOf(this.b));
        this.d.k(b2, true);
        this.simpleActionBar.setTitle(n6f.r(b2));
        boolean z2 = this.a;
        mta mtaVar = this.simpleActionBar;
        if (!z2) {
            mtaVar.setSubtitle(ki6.M0(2131752892, null));
        } else {
            mtaVar.setSubtitle(ki6.M0(2131752891, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            r7bVar = new r7b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            r7bVar = null;
        }
        this.O = r7bVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.P = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.P.setClipToPadding(false);
            mf9 mf9Var = new mf9(context, this.resourceProvider, this.f);
            this.R = mf9Var;
            mf9Var.setAdapter(new pu0(this, context, mf9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.Q = frameLayout4;
            frameLayout4.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            this.Q.addView(mf9Var.l(-2, true), nqh.e(-1, 48, 48));
            this.P.addView(mf9Var, nqh.c(-1.0f, -1));
        } else if (r7bVar != null) {
            this.R = r7bVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1((byte) 1, context, false);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i3 = aje.X5;
        cke.h(i3, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, nm.M(17.0f));
        vo voVar = new vo(context, false, true, true);
        this.X = voVar;
        voVar.setTypeface(nm.o());
        vo voVar2 = this.X;
        int i4 = aje.A6;
        cke.U(voVar2, i4, getResourceProvider());
        this.X.setTextSize(nm.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, nqh.t(-1, 38, 49, 22, 15, 22, 0));
        vo voVar3 = new vo(context, true, true, true);
        this.Y = voVar3;
        voVar3.setGravity(17);
        vo voVar4 = this.Y;
        int i5 = aje.s6;
        cke.U(voVar4, i5, getResourceProvider());
        this.Y.setTextSize(nm.M(14.0f));
        this.U.addView(this.Y, nqh.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ou0 ou0Var = new ou0((byte) 0, context, this);
        this.Z = ou0Var;
        ou0Var.setText(ki6.M0(2131752896, null));
        this.Z.setLeftPadding(nm.M(36.0f));
        wc wcVar = new wc(context, (byte) 1);
        this.d0 = wcVar;
        wcVar.setFocusable(false);
        cke.X(this.d0, i4, getResourceProvider());
        this.d0.setCursorSize(nm.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = nm.M(16.0f);
        this.d0.setPadding(nm.M(6.0f), M, M, M);
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        cke.C(this.d0, aje.fg, getResourceProvider());
        cke.y(this.d0, aje.gg, getResourceProvider());
        wc wcVar2 = this.d0;
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wcVar2.setGravity(i);
        this.d0.setOnFocusChangeListener(new lu0(this, (byte) 0));
        this.d0.addTextChangedListener(new u(this, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, nqh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, nqh.p(-1, -2, 1.0f, 119));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, nqh.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new s6(this, (byte) 3));
        this.U.addView(this.Z, nqh.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        vb vbVar = new vb(context, true, getResourceProvider(), (byte) 3);
        vbVar.setRoundRadius(24);
        this.e0 = vbVar;
        vbVar.setEnabled(gj7.w1(this.currentAccount).r4.j3.f);
        this.e0.i(ki6.M0(2131752912, null), false, true);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final ru0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ru0 ru0Var = this.b;
                switch (b) {
                    case 0:
                        ru0Var.H0();
                        return;
                    default:
                        ru0Var.y0(view3);
                        return;
                }
            }
        });
        v61 v61Var = new v61(getResourceProvider(), context, true);
        v61Var.setRoundRadius(24);
        this.f0 = v61Var;
        v61Var.setEnabled(true);
        this.f0.i(ki6.M0(2131748008, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, nqh.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.V.addView(new Space(context), nqh.p(8, 48, 0.0f, 119));
            this.V.addView(this.f0, nqh.p(-1, 48, 1.0f, 119));
        }
        this.U.addView(this.V, nqh.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, false);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        cke.h(i3, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, nm.M(17.0f));
        vo voVar5 = new vo(context, false, true, true);
        this.j0 = voVar5;
        voVar5.setTypeface(nm.o());
        cke.U(this.j0, i4, this.resourceProvider);
        this.j0.setTextSize(nm.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, nqh.t(-1, 38, 49, 22, 15, 22, 0));
        vo voVar6 = new vo(context, true, true, true);
        this.k0 = voVar6;
        voVar6.setGravity(17);
        cke.U(this.k0, i5, this.resourceProvider);
        this.k0.setTextSize(nm.M(14.0f));
        this.h0.addView(this.k0, nqh.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        v61 v61Var2 = new v61(this.resourceProvider, context, true);
        v61Var2.setRoundRadius(24);
        this.l0 = v61Var2;
        v61Var2.setEnabled(gj7.w1(this.currentAccount).r4.j3.f);
        v61 v61Var3 = this.l0;
        if (this.c) {
            i2 = 2131748009;
        } else {
            i2 = 2131747985;
        }
        v61Var3.i(ki6.M0(i2, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) {
            public final ru0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ru0 ru0Var = this.b;
                switch (b) {
                    case 0:
                        ru0Var.H0();
                        return;
                    default:
                        ru0Var.y0(view3);
                        return;
                }
            }
        });
        this.h0.addView(this.l0, nqh.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t4f t4fVar = new t4f(this, new iu0(this, (byte) 1), new fu0(this), new pn0(this, (byte) 7));
        this.e = t4fVar;
        t4fVar.z1();
        t4f t4fVar2 = this.e;
        t4fVar2.j3.r = false;
        t4fVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        msa msaVar3 = this.f;
        t4f t4fVar3 = this.e;
        if (msaVar3 != null) {
            getParentActivity();
            ih2 ih2Var = new ih2((Object) msaVar3, (byte) 5);
            t4fVar3.i3 = ih2Var;
            t4fVar3.setLayoutManager(ih2Var);
            this.f.v(this.e, new fu0(this));
            if (this.a) {
                view2 = this.P;
            } else {
                view2 = this.O;
            }
            this.f.y(view2, this.R, new fu0(this));
            FrameLayout frameLayout5 = this.Q;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(t4fVar3, nqh.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout2;
        getBaseSimpleGlass().j(frameLayout2, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        if (this.f != null) {
            view = this.Q;
        } else {
            view = this.simpleActionBar;
        }
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), nqh.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        fo0 fo0Var = new fo0(0, new fu0(this), h63.h, 380L, false);
        this.s = fo0Var;
        msa msaVar4 = this.f;
        if (msaVar4 != null && msaVar4.i0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            r7b r7bVar2 = this.O;
            c65 c65Var = this.glassEngine;
            if (r7bVar2 != null) {
                r7bVar2.setGlassEngine(c65Var);
            } else {
                c65Var.c(this.R);
            }
            getBaseSimpleGlass().p = new ci0(this, new bf(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.Q;
            in0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(ksg.m(this.resourceProvider));
            c.r(nm.M(9.66f));
            c.s(nm.M(18.0f));
            frameLayout6.setBackground(c);
        }
        nm.F2(this.d.e);
        frameLayout2.addView(this.d.e, nqh.e(42, 42, 53));
        u0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.I3 && ((Long) objArr[0]).longValue() == this.b) {
            v0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (nm.B(aje.v0(null, aje.X5, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        tff tffVar = this.R;
        if (tffVar != null && tffVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.I3);
        v0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.S = true;
        yv7.f(this.currentAccount).n(this, yv7.I3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        u0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            u92 u92Var = this.d;
            if (u92Var != null) {
                u92Var.i(aje.v0(null, aje.xj, false), aje.v0(null, aje.yj, false));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void u0() {
        if (this.e != null) {
            int i = 0;
            nm.A3(this.d.e, 0, ((a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
            t4f t4fVar = this.e;
            dx5 dx5Var = this.mSystemInsets;
            di0.i(t4fVar, dx5Var.b, dx5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                msa msaVar = this.f;
                msaVar.C();
                msaVar.requestLayout();
                msaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = nm.M(44.0f);
                }
                int i2 = currentActionBarHeight + i;
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                    this.r.setLayoutParams(layoutParams);
                }
                G0();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        pqc pqcVar;
        boolean z;
        dm1 dm1Var;
        ArrayList arrayList;
        pqc pqcVar2;
        boolean z2 = false;
        egd h = bv0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if (h == null) {
                pqcVar2 = null;
            } else {
                pqcVar2 = h.status;
            }
            if (pqcVar2 == this.x) {
                return;
            }
        }
        this.w = h;
        if (h == null) {
            pqcVar = null;
        } else {
            pqcVar = h.status;
        }
        this.x = pqcVar;
        if (h != null) {
            this.m0 = h.usd_rate;
            m9b o0 = z9b.o0(h.revenue_graph, ki6.M0(2131752906, null), 2, false);
            this.y = o0;
            if (o0 != null && (dm1Var = o0.d) != null && (arrayList = dm1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                m9b m9bVar = this.y;
                m9bVar.h = true;
                ((cm1) m9bVar.d.d.get(0)).g = aje.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            pqc pqcVar3 = h.status;
            E0(pqcVar3.available_balance, pqcVar3.next_withdrawal_at);
            t4f t4fVar = this.e;
            if (t4fVar != null) {
                msa msaVar = this.f;
                if (msaVar != null && msaVar.i0) {
                    z = true;
                } else {
                    z = false;
                }
                o4f o4fVar = t4fVar.j3;
                if (msaVar == null) {
                    z2 = true;
                }
                o4fVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void w0(ArrayList arrayList) {
        int i;
        int i2;
        pqc pqcVar;
        long j;
        int i3;
        int i4;
        int i5;
        pqc pqcVar2;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i6;
        this.n = -1;
        bv0 g = bv0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(d3f.h(2, this.x0, this.y));
            arrayList.add(d3f.D(-1, null));
            arrayList.add(d3f.b(ki6.M0(2131752905, null)));
            egd h = g.h(this.b, false);
            if (h != null && (pqcVar2 = h.status) != null) {
                vk1 vk1Var = this.H;
                vk1Var.a = false;
                vk1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = pqcVar2.available_balance;
                vk1Var.i = starsAmount3;
                vk1Var.h = "XTR";
                vk1Var.f = "USD";
                double d = this.m0;
                vk1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                vk1 vk1Var2 = this.I;
                vk1Var2.a = false;
                vk1Var2.g = true;
                vk1Var2.i = pqcVar2.current_balance;
                vk1Var2.h = "XTR";
                vk1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                vk1Var2.f = "USD";
                vk1 vk1Var3 = this.J;
                vk1Var3.a = false;
                vk1Var3.g = true;
                vk1Var3.i = pqcVar2.overall_revenue;
                vk1Var3.h = "XTR";
                vk1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                vk1Var3.f = "USD";
                E0(starsAmount3, pqcVar2.next_withdrawal_at);
                LinearLayout linearLayout = this.V;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(d3f.w(this.H));
            arrayList.add(d3f.w(this.I));
            arrayList.add(d3f.w(this.J));
            if (this.c) {
                i5 = 2131745201;
            } else {
                i5 = 2131752903;
            }
            arrayList.add(d3f.D(-2, ki6.M0(i5, null)));
            arrayList.add(d3f.b(ki6.M0(2131752915, null)));
            arrayList.add(d3f.j(1, this.U));
            arrayList.add(d3f.D(-3, this.N));
            if (!this.c) {
                if (getMessagesController().r4.S2.f) {
                    arrayList.add(zb.i(2, aje.u0(aje.dk, this.resourceProvider), ab2.j0(ki6.M0(2131753100, null)), ki6.M0(2131753101, null)));
                    arrayList.add(d3f.D(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(d3f.n(this.h, -2));
            }
        } else if (z) {
            egd j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = nm.I2(nm.S2(ki6.a0(null, null, 2131752991, 50), -1, 3, new eu0(this, (byte) 3), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(d3f.g(spannableStringBuilder));
            }
            m9b m9bVar = this.s0;
            if (m9bVar == null && j2 != null) {
                m9bVar = z9b.o0(j2.top_hours_graph, ki6.M0(2131752993, null), 0, false);
                this.s0 = m9bVar;
                if (m9bVar != null) {
                    m9bVar.n = true;
                }
            }
            if (m9bVar != null && !m9bVar.l) {
                arrayList.add(d3f.h(5, this.x0, m9bVar));
                arrayList.add(d3f.D(-1, null));
            }
            m9b m9bVar2 = this.t0;
            if (m9bVar2 == null && j2 != null) {
                grc grcVar = j2.revenue_graph;
                if (grcVar != null) {
                    grcVar.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                m9bVar2 = z9b.o0(grcVar, ki6.M0(2131752992, null), 2, false);
                this.t0 = m9bVar2;
            } else {
                i = 2;
            }
            if (m9bVar2 != null && !m9bVar2.l) {
                arrayList.add(d3f.h(i, this.x0, m9bVar2));
                arrayList.add(d3f.D(-2, null));
            }
            if (!this.r0 && j2 != null && (pqcVar = j2.status) != null) {
                double d2 = j2.usd_rate;
                vk1 vk1Var4 = this.K;
                long j3 = pqcVar.available_balance.amount;
                vk1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                vk1Var4.e = (long) (d3 * d2 * 100.0d);
                if (this.u0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.u0 = decimalFormat;
                    i3 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.u0.setMaximumFractionDigits(6);
                    this.u0.setGroupingUsed(false);
                } else {
                    i3 = 2;
                }
                DecimalFormat decimalFormat2 = this.u0;
                if (d3 <= 1.5d) {
                    i3 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i3);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(yk1.L("TON " + this.u0.format(d3), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + ck0.h().e(j, "USD"));
                this.K.f = "USD";
                vk1 vk1Var5 = this.L;
                pqc pqcVar3 = j2.status;
                long j4 = pqcVar3.current_balance.amount;
                vk1Var5.d = j4;
                vk1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                vk1Var5.f = "USD";
                vk1 vk1Var6 = this.M;
                vk1Var6.a = true;
                long j5 = pqcVar3.overall_revenue.amount;
                vk1Var6.d = j5;
                vk1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                vk1Var6.f = "USD";
                this.r0 = true;
                v61 v61Var = this.l0;
                if (pqcVar3.available_balance.amount > 0 && pqcVar3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                v61Var.setVisibility(i4);
            }
            if (this.r0) {
                arrayList.add(d3f.b(ki6.M0(2131752980, null)));
                arrayList.add(d3f.w(this.K));
                arrayList.add(d3f.w(this.L));
                arrayList.add(d3f.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = nm.I2(nm.S2(ki6.M0(2131752976, null), -1, 3, new eu0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(d3f.D(-4, spannableStringBuilder3));
            }
            arrayList.add(d3f.b(ki6.M0(2131752997, null)));
            arrayList.add(d3f.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                if (gj7.w1(this.currentAccount).r4.j3.f) {
                    i2 = 2131752996;
                } else {
                    i2 = 2131752994;
                }
                spannableStringBuilder4 = nm.I2(nm.S2(ki6.M0(i2, null), -1, 3, new eu0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(d3f.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(d3f.n(this.h, -2));
        }
    }

    public final void x0(boolean z, long j, w2c w2cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod<?> tLMethod;
        Activity parentActivity = getParentActivity();
        qzc f = b6f.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.ton = false;
                tLMethod2.peer = gj7.w1(this.currentAccount).n1(j2);
                w2c w2cVar2 = w2cVar;
                if (w2cVar == null) {
                    w2cVar2 = new TLObject();
                }
                tLMethod2.password = w2cVar2;
                tLMethod2.flags |= 2;
                tLMethod2.amount = j;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.ton = true;
                tLMethod3.peer = gj7.w1(this.currentAccount).n1(j2);
                w2c w2cVar3 = w2cVar;
                if (w2cVar == null) {
                    w2cVar3 = new TLObject();
                }
                tLMethod3.password = w2cVar3;
                tLMethod = tLMethod3;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ju0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void y0(View view) {
        if (view.isEnabled() && !this.l0.U) {
            if (this.c && k95.c(this.currentAccount)) {
                k95.g(this, this.K.d, new iu0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.c0 = (byte) 1;
            twoStepVerificationActivity.e0 = nVar;
            this.l0.setLoading(true);
            twoStepVerificationActivity.F0(new gu0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void z0(Context context, View view) {
        if (view.isEnabled()) {
            v61 v61Var = this.f0;
            if (!v61Var.U) {
                v61Var.setLoading(true);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.w1(this.currentAccount).n1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wm(this, context, (byte) 5));
            }
        }
    }
}
