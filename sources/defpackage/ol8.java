package defpackage;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ol8 extends FrameLayout {
    public final u1 E;
    public final de0 F;
    public final TextView G;
    public final TextView H;
    public final d51 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public fn2 S;
    public fn2 T;
    public rk U;
    public final fn2[] V;
    public final ll8 W;
    public final e a;
    public final int b;
    public final hcc c;
    public TLRPC.SearchPostsFlood d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public ol8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new fn2[1];
        this.W = new ll8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        hcc hccVar = new hcc(activity, currentAccount, 0, false, new jl8(this, (byte) 1), new t08(this, (byte) 14), null, null);
        this.c = hccVar;
        hccVar.j(new dj1(this, eVar, (byte) 7));
        addView(hccVar, que.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, que.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        de0 de0Var = new de0(activity);
        this.F = de0Var;
        de0Var.setVisibility(8);
        u1Var.addView(de0Var, que.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, que.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, que.t(-2, -2, 1, 0, 9, 0, 0));
        d51 d51Var = new d51(null, activity, true);
        d51Var.setRoundRadius(24);
        this.I = d51Var;
        u1Var.addView(d51Var, que.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, que.e(-1, -1, 119));
        hccVar.setHideIfEmpty(false);
        hccVar.setEmptyView(frameLayout);
        hccVar.X1 = true;
        hccVar.Y1 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        TLRPC.SearchPostsFlood searchPostsFlood;
        if (!this.w) {
            boolean isEmpty = TextUtils.isEmpty(this.x);
            if (isEmpty) {
                if (this.h) {
                    return;
                }
            } else if (this.s || this.d == null) {
                return;
            }
            this.w = true;
            int i = this.b;
            ce7 s1 = ce7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts.flags |= 2;
            tL_channels_searchPosts.query = this.x;
            tL_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    y57 y57Var = (y57) b00.g(1, arrayList);
                    tL_channels_searchPosts.offset_rate = this.f;
                    tL_channels_searchPosts.offset_id = y57Var.L1();
                    tL_channels_searchPosts.offset_peer = s1.m1(y57Var.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    y57 y57Var2 = (y57) b00.g(1, arrayList2);
                    tL_channels_searchPosts.offset_rate = this.r;
                    tL_channels_searchPosts.offset_id = y57Var2.L1();
                    tL_channels_searchPosts.offset_peer = s1.m1(y57Var2.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            }
            if (z && (searchPostsFlood = this.d) != null) {
                tL_channels_searchPosts.flags |= 4;
                j = searchPostsFlood.stars_amount;
                tL_channels_searchPosts.allow_paid_stars = j;
            } else {
                j = 0;
            }
            this.L = connectionsManager.sendRequest(tL_channels_searchPosts, new e10(this, s1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
            d();
            this.c.g3.O(true);
        }
    }

    public final void b(String str) {
        boolean z;
        int i = this.P;
        int i2 = this.b;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.P, true);
            this.P = -1;
        }
        if (!this.N) {
            if (this.R && (!this.n.isEmpty() || !this.s)) {
                z = true;
            } else {
                z = false;
            }
            this.O = z;
        }
        this.N = true;
        TLRPC.TL_channels_checkSearchPostsFlood tL_channels_checkSearchPostsFlood = new TLRPC.TL_channels_checkSearchPostsFlood();
        if (!TextUtils.isEmpty(str)) {
            tL_channels_checkSearchPostsFlood.flags |= 1;
            tL_channels_checkSearchPostsFlood.query = str;
        }
        this.P = ConnectionsManager.getInstance(i2).sendRequest(tL_channels_checkSearchPostsFlood, new t25(this, (byte) 18));
    }

    public final void c() {
        this.y.setBackgroundColor(pqb.w0(null, pqb.d6, false));
        this.G.setTextColor(pqb.w0(null, pqb.G6, false));
        int i = pqb.y6;
        this.J.setTextColor(pqb.w0(null, i, false));
        this.H.setTextColor(pqb.w0(null, i, false));
        hcc hccVar = this.c;
        hccVar.setAdapter(null);
        hccVar.setAdapter(hccVar.g3);
        if (this.U != null) {
            this.U = null;
            d();
        }
    }

    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        String str;
        Object valueOf;
        Object valueOf2;
        ll8 ll8Var = this.W;
        gl.r(ll8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = pdc.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        de0 de0Var = this.F;
        TextView textView3 = this.J;
        d51 d51Var = this.I;
        if (!p) {
            de0Var.setVisibility(8);
            textView2.setText(sc6.M0(2131745433, null));
            textView.setText(sc6.M0(2131745434, null));
            d51Var.setVisibility(0);
            d51Var.i(sc6.M0(2131745448, null), true, true);
            d51Var.g(null, true);
            d51Var.setOnClickListener(new View.OnClickListener(this) {
                public final ol8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ol8 ol8Var = this.b;
                    switch (b) {
                        case 0:
                            ol8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            ol8Var.I.setLoading(true);
                            ol8Var.a(true);
                            return;
                        default:
                            ol8Var.I.setLoading(true);
                            ol8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(sc6.M0(2131745435, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (de0Var.getImageReceiver().T == null) {
                de0Var.setImageDrawable(new j49(2131624317, gl.M(130.0f), gl.M(130.0f)));
            }
            de0Var.setVisibility(0);
            textView2.setText(sc6.M0(2131745437, null));
            textView.setText(sc6.a0(null, null, 2131745436, TextUtils.ellipsize(this.x, textView.getPaint(), gl.M(100.0f), TextUtils.TruncateAt.END)));
            d51Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            de0Var.setVisibility(8);
            textView2.setText(sc6.M0(2131745441, null));
            textView.setText(sc6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            d51Var.setVisibility(0);
            d51Var.i(b2b.T0(sc6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            if (i3 > 0) {
                str = dp1.n(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = ck9.k(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = ck9.k(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            d51Var.g(sc6.a0(null, null, 2131745447, sb.toString()), true);
            d51Var.e.r(false, true);
            d51Var.setOnClickListener(new View.OnClickListener(this) {
                public final ol8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ol8 ol8Var = this.b;
                    switch (b) {
                        case 0:
                            ol8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            ol8Var.I.setLoading(true);
                            ol8Var.a(true);
                            return;
                        default:
                            ol8Var.I.setLoading(true);
                            ol8Var.a(false);
                            return;
                    }
                }
            });
            gl.e3(ll8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            de0Var.setVisibility(8);
            textView2.setText(sc6.M0(2131745433, null));
            textView.setText(sc6.M0(2131745434, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.S == null) {
                fn2 fn2Var = new fn2(2131232760, 0);
                this.S = fn2Var;
                fn2Var.I = 0.79f;
                fn2Var.J = 0.79f;
            }
            if (this.U == null) {
                this.U = new rk((byte) 3, pqb.v(pqb.w0(null, pqb.Fi, false), pqb.p1(0.75f, pqb.w0(null, pqb.Ji, false))), false);
            }
            spannableStringBuilder.setSpan(this.S, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) sc6.M0(2131745452, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, d51Var.getTextPaint(), gl.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            fn2 fn2Var2 = this.T;
            if (fn2Var2 == null) {
                fn2Var2 = new fn2(2131232249, 0);
                this.T = fn2Var2;
                fn2Var2.I = 1.05f;
                fn2Var2.J = 1.05f;
            }
            spannableStringBuilder.setSpan(fn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            d51Var.setVisibility(0);
            d51Var.i(spannableStringBuilder, true, true);
            d51Var.d.r(false, false);
            d51Var.g(null, true);
            d51Var.setOnClickListener(new View.OnClickListener(this) {
                public final ol8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ol8 ol8Var = this.b;
                    switch (b) {
                        case 0:
                            ol8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            ol8Var.I.setLoading(true);
                            ol8Var.a(true);
                            return;
                        default:
                            ol8Var.I.setLoading(true);
                            ol8Var.a(false);
                            return;
                    }
                }
            });
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood2 = this.d;
                int i7 = searchPostsFlood2.remains;
                if (i7 < 1) {
                    i7 = searchPostsFlood2.total_daily;
                }
                textView3.setText(sc6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            de0Var.setVisibility(8);
            textView2.setText(sc6.M0(2131745433, null));
            textView.setText(sc6.M0(2131745434, null));
            d51Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(sc6.H(',', "SearchPostsFreeSearches", i8));
                return;
            }
            textView3.setVisibility(8);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d == null) {
            b(null);
        }
        if (!this.Q) {
            this.Q = true;
            ce7.e1().edit().putInt("searchpostsnew", ce7.e1().getInt("searchpostsnew", 0) + 1).apply();
            wza.v(this.b, false).m();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.E.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(gb.w).start();
    }
}
