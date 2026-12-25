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
import org.telegram.tlgen.TLMethod_channels_checkSearchPostsFlood;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class oz8 extends FrameLayout {
    public final t1 H;
    public final yg0 I;
    public final TextView J;
    public final TextView K;
    public final d81 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public nr2 V;
    public nr2 W;
    public final e a;
    public nm a0;
    public final int b;
    public final nr2[] b0;
    public final ptc c;
    public final lz8 c0;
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

    public oz8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new nr2[1];
        this.c0 = new lz8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        ptc ptcVar = new ptc(activity, currentAccount, 0, false, new my8(this, (byte) 3), new dc8(this, (byte) 17), null, null);
        this.c = ptcVar;
        ptcVar.l(new gm1(this, eVar, (byte) 7));
        addView(ptcVar, eff.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 7, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, eff.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        yg0 yg0Var = new yg0(activity);
        this.I = yg0Var;
        yg0Var.setVisibility(8);
        t1Var.addView(yg0Var, eff.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, eff.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, eff.t(-2, -2, 1, 0, 9, 0, 0));
        d81 d81Var = new d81(null, activity, true);
        d81Var.setRoundRadius(24);
        this.L = d81Var;
        t1Var.addView(d81Var, eff.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, eff.e(-1, -1, 119));
        ptcVar.setHideIfEmpty(false);
        ptcVar.setEmptyView(frameLayout);
        ptcVar.a2 = true;
        ptcVar.b2 = false;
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
            cq7 w1 = cq7.w1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
            String str = this.x;
            if (str == null) {
                str = "";
            }
            tLMethod_channels_searchPosts.query = str;
            tLMethod_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    qh7 qh7Var = (qh7) y50.g(1, arrayList);
                    tLMethod_channels_searchPosts.offset_rate = this.f;
                    tLMethod_channels_searchPosts.offset_id = qh7Var.P1();
                    tLMethod_channels_searchPosts.offset_peer = w1.q1(qh7Var.k.peer_id);
                } else {
                    tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    qh7 qh7Var2 = (qh7) y50.g(1, arrayList2);
                    tLMethod_channels_searchPosts.offset_rate = this.r;
                    tLMethod_channels_searchPosts.offset_id = qh7Var2.P1();
                    tLMethod_channels_searchPosts.offset_peer = w1.q1(qh7Var2.k.peer_id);
                } else {
                    tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            }
            if (z && (searchPostsFlood = this.d) != null) {
                tLMethod_channels_searchPosts.flags |= 4;
                j = searchPostsFlood.stars_amount;
                tLMethod_channels_searchPosts.allow_paid_stars = j;
            } else {
                j = 0;
            }
            this.O = connectionsManager.sendRequest(tLMethod_channels_searchPosts, new x30(this, w1, isEmpty, tLMethod_channels_searchPosts, z, j, connectionsManager), 1024);
            d();
            this.c.j3.O(true);
        }
    }

    public final void b(String str) {
        boolean z;
        int i = this.S;
        int i2 = this.b;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.S, true);
            this.S = -1;
        }
        if (!this.Q) {
            if (this.U && (!this.n.isEmpty() || !this.s)) {
                z = true;
            } else {
                z = false;
            }
            this.R = z;
        }
        this.Q = true;
        TLMethod_channels_checkSearchPostsFlood tLMethod_channels_checkSearchPostsFlood = new TLMethod_channels_checkSearchPostsFlood();
        if (!TextUtils.isEmpty(str)) {
            tLMethod_channels_checkSearchPostsFlood.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_channels_checkSearchPostsFlood, new qk5(this, (byte) 17));
    }

    public final void c() {
        this.y.setBackgroundColor(d7c.v0(null, d7c.X5, false));
        this.J.setTextColor(d7c.v0(null, d7c.A6, false));
        int i = d7c.s6;
        this.M.setTextColor(d7c.v0(null, i, false));
        this.K.setTextColor(d7c.v0(null, i, false));
        ptc ptcVar = this.c;
        ptcVar.setAdapter(null);
        ptcVar.setAdapter(ptcVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        String str;
        Object valueOf;
        Object valueOf2;
        lz8 lz8Var = this.c0;
        cn.r(lz8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = yuc.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        yg0 yg0Var = this.I;
        TextView textView3 = this.M;
        d81 d81Var = this.L;
        if (!p) {
            yg0Var.setVisibility(8);
            textView2.setText(uo6.M0(2131745275, null));
            textView.setText(uo6.M0(2131745276, null));
            d81Var.setVisibility(0);
            d81Var.i(uo6.M0(2131745290, null), true, true);
            d81Var.g(null, true);
            d81Var.setOnClickListener(new View.OnClickListener(this) {
                public final oz8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    oz8 oz8Var = this.b;
                    switch (b) {
                        case 0:
                            oz8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            oz8Var.L.setLoading(true);
                            oz8Var.a(true);
                            return;
                        default:
                            oz8Var.L.setLoading(true);
                            oz8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(uo6.M0(2131745277, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (yg0Var.getImageReceiver().W == null) {
                yg0Var.setImageDrawable(new vi9(2131624332, cn.M(130.0f), cn.M(130.0f)));
            }
            yg0Var.setVisibility(0);
            textView2.setText(uo6.M0(2131745279, null));
            textView.setText(uo6.a0(null, null, 2131745278, TextUtils.ellipsize(this.x, textView.getPaint(), cn.M(100.0f), TextUtils.TruncateAt.END)));
            d81Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            yg0Var.setVisibility(8);
            textView2.setText(uo6.M0(2131745283, null));
            textView.setText(uo6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            d81Var.setVisibility(0);
            d81Var.i(eib.c1(uo6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            if (i3 > 0) {
                str = bs1.o(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = bxb.i(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = bxb.i(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            d81Var.g(uo6.a0(null, null, 2131745289, sb.toString()), true);
            d81Var.e.r(false, true);
            d81Var.setOnClickListener(new View.OnClickListener(this) {
                public final oz8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    oz8 oz8Var = this.b;
                    switch (b) {
                        case 0:
                            oz8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            oz8Var.L.setLoading(true);
                            oz8Var.a(true);
                            return;
                        default:
                            oz8Var.L.setLoading(true);
                            oz8Var.a(false);
                            return;
                    }
                }
            });
            cn.h3(lz8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            yg0Var.setVisibility(8);
            textView2.setText(uo6.M0(2131745275, null));
            textView.setText(uo6.M0(2131745276, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.V == null) {
                nr2 nr2Var = new nr2(2131232773, 0);
                this.V = nr2Var;
                nr2Var.L = 0.79f;
                nr2Var.M = 0.79f;
            }
            if (this.a0 == null) {
                this.a0 = new nm((byte) 3, d7c.s(d7c.v0(null, d7c.xi, false), d7c.q1(0.75f, d7c.v0(null, d7c.Bi, false))), false);
            }
            spannableStringBuilder.setSpan(this.V, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) uo6.M0(2131745294, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, d81Var.getTextPaint(), cn.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            nr2 nr2Var2 = this.W;
            if (nr2Var2 == null) {
                nr2Var2 = new nr2(2131232256, 0);
                this.W = nr2Var2;
                nr2Var2.L = 1.05f;
                nr2Var2.M = 1.05f;
            }
            spannableStringBuilder.setSpan(nr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            d81Var.setVisibility(0);
            d81Var.i(spannableStringBuilder, true, true);
            d81Var.d.r(false, false);
            d81Var.g(null, true);
            d81Var.setOnClickListener(new View.OnClickListener(this) {
                public final oz8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    oz8 oz8Var = this.b;
                    switch (b) {
                        case 0:
                            oz8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            oz8Var.L.setLoading(true);
                            oz8Var.a(true);
                            return;
                        default:
                            oz8Var.L.setLoading(true);
                            oz8Var.a(false);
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
                textView3.setText(uo6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            yg0Var.setVisibility(8);
            textView2.setText(uo6.M0(2131745275, null));
            textView.setText(uo6.M0(2131745276, null));
            d81Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(uo6.H(',', "SearchPostsFreeSearches", i8));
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
        if (!this.T) {
            this.T = true;
            cq7.g1().edit().putInt("searchpostsnew", cq7.g1().getInt("searchpostsnew", 0) + 1).apply();
            zfb.v(this.b, false).m();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.N) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.H.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(kb.w).start();
    }
}
