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
public final class hs8 extends FrameLayout {
    public final u1 E;
    public final mf0 F;
    public final TextView G;
    public final TextView H;
    public final o61 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public ip2 S;
    public ip2 T;
    public ml U;
    public final ip2[] V;
    public final es8 W;
    public final e a;
    public final int b;
    public final yjc c;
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

    public hs8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new ip2[1];
        this.W = new es8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        yjc yjcVar = new yjc(activity, currentAccount, 0, false, new gr8(this, (byte) 3), new y78(this, (byte) 13), null, null);
        this.c = yjcVar;
        yjcVar.k(new ok1(this, eVar, (byte) 7));
        addView(yjcVar, j3f.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, j3f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        mf0 mf0Var = new mf0(activity);
        this.F = mf0Var;
        mf0Var.setVisibility(8);
        u1Var.addView(mf0Var, j3f.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, j3f.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, j3f.t(-2, -2, 1, 0, 9, 0, 0));
        o61 o61Var = new o61(null, activity, true);
        o61Var.setRoundRadius(24);
        this.I = o61Var;
        u1Var.addView(o61Var, j3f.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, j3f.e(-1, -1, 119));
        yjcVar.setHideIfEmpty(false);
        yjcVar.setEmptyView(frameLayout);
        yjcVar.X1 = true;
        yjcVar.Y1 = false;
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
            mj7 s1 = mj7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts.flags |= 2;
            tL_channels_searchPosts.query = this.x;
            tL_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    bb7 bb7Var = (bb7) o40.h(1, arrayList);
                    tL_channels_searchPosts.offset_rate = this.f;
                    tL_channels_searchPosts.offset_id = bb7Var.M1();
                    tL_channels_searchPosts.offset_peer = s1.m1(bb7Var.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    bb7 bb7Var2 = (bb7) o40.h(1, arrayList2);
                    tL_channels_searchPosts.offset_rate = this.r;
                    tL_channels_searchPosts.offset_id = bb7Var2.M1();
                    tL_channels_searchPosts.offset_peer = s1.m1(bb7Var2.k.peer_id);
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
            this.L = connectionsManager.sendRequest(tL_channels_searchPosts, new m20(this, s1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
            d();
            this.c.h3.O(true);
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
        this.P = ConnectionsManager.getInstance(i2).sendRequest(tL_channels_checkSearchPostsFlood, new s75(this, (byte) 19));
    }

    public final void c() {
        this.y.setBackgroundColor(eyb.v0(null, eyb.X5, false));
        this.G.setTextColor(eyb.v0(null, eyb.A6, false));
        int i = eyb.s6;
        this.J.setTextColor(eyb.v0(null, i, false));
        this.H.setTextColor(eyb.v0(null, i, false));
        yjc yjcVar = this.c;
        yjcVar.setAdapter(null);
        yjcVar.setAdapter(yjcVar.h3);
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
        es8 es8Var = this.W;
        bm.r(es8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = glc.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        mf0 mf0Var = this.F;
        TextView textView3 = this.J;
        o61 o61Var = this.I;
        if (!p) {
            mf0Var.setVisibility(8);
            textView2.setText(ii6.M0(2131745353, null));
            textView.setText(ii6.M0(2131745354, null));
            o61Var.setVisibility(0);
            o61Var.i(ii6.M0(2131745368, null), true, true);
            o61Var.g(null, true);
            o61Var.setOnClickListener(new View.OnClickListener(this) {
                public final hs8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    hs8 hs8Var = this.b;
                    switch (b) {
                        case 0:
                            hs8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            hs8Var.I.setLoading(true);
                            hs8Var.a(true);
                            return;
                        default:
                            hs8Var.I.setLoading(true);
                            hs8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(ii6.M0(2131745355, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (mf0Var.getImageReceiver().T == null) {
                mf0Var.setImageDrawable(new eb9(2131624318, bm.M(130.0f), bm.M(130.0f)));
            }
            mf0Var.setVisibility(0);
            textView2.setText(ii6.M0(2131745357, null));
            textView.setText(ii6.a0(null, null, 2131745356, TextUtils.ellipsize(this.x, textView.getPaint(), bm.M(100.0f), TextUtils.TruncateAt.END)));
            o61Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            mf0Var.setVisibility(8);
            textView2.setText(ii6.M0(2131745361, null));
            textView.setText(ii6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            o61Var.setVisibility(0);
            o61Var.i(k9b.V0(ii6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            if (i3 > 0) {
                str = ds1.q(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = qs9.j(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = qs9.j(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            o61Var.g(ii6.a0(null, null, 2131745367, sb.toString()), true);
            o61Var.e.r(false, true);
            o61Var.setOnClickListener(new View.OnClickListener(this) {
                public final hs8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    hs8 hs8Var = this.b;
                    switch (b) {
                        case 0:
                            hs8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            hs8Var.I.setLoading(true);
                            hs8Var.a(true);
                            return;
                        default:
                            hs8Var.I.setLoading(true);
                            hs8Var.a(false);
                            return;
                    }
                }
            });
            bm.g3(es8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            mf0Var.setVisibility(8);
            textView2.setText(ii6.M0(2131745353, null));
            textView.setText(ii6.M0(2131745354, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.S == null) {
                ip2 ip2Var = new ip2(2131232768, 0);
                this.S = ip2Var;
                ip2Var.I = 0.79f;
                ip2Var.J = 0.79f;
            }
            if (this.U == null) {
                this.U = new ml((byte) 3, eyb.s(eyb.v0(null, eyb.xi, false), eyb.p1(0.75f, eyb.v0(null, eyb.Bi, false))), false);
            }
            spannableStringBuilder.setSpan(this.S, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ii6.M0(2131745372, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, o61Var.getTextPaint(), bm.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            ip2 ip2Var2 = this.T;
            if (ip2Var2 == null) {
                ip2Var2 = new ip2(2131232251, 0);
                this.T = ip2Var2;
                ip2Var2.I = 1.05f;
                ip2Var2.J = 1.05f;
            }
            spannableStringBuilder.setSpan(ip2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            o61Var.setVisibility(0);
            o61Var.i(spannableStringBuilder, true, true);
            o61Var.d.r(false, false);
            o61Var.g(null, true);
            o61Var.setOnClickListener(new View.OnClickListener(this) {
                public final hs8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    hs8 hs8Var = this.b;
                    switch (b) {
                        case 0:
                            hs8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            hs8Var.I.setLoading(true);
                            hs8Var.a(true);
                            return;
                        default:
                            hs8Var.I.setLoading(true);
                            hs8Var.a(false);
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
                textView3.setText(ii6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            mf0Var.setVisibility(8);
            textView2.setText(ii6.M0(2131745353, null));
            textView.setText(ii6.M0(2131745354, null));
            o61Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(ii6.H(',', "SearchPostsFreeSearches", i8));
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
            mj7.e1().edit().putInt("searchpostsnew", mj7.e1().getInt("searchpostsnew", 0) + 1).apply();
            e7b.v(this.b, false).m();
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
        this.E.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(kb.w).start();
    }
}
