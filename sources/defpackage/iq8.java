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
public final class iq8 extends FrameLayout {
    public final u1 E;
    public final gf0 F;
    public final TextView G;
    public final TextView H;
    public final g61 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public ro2 S;
    public ro2 T;
    public fl U;
    public final ro2[] V;
    public final fq8 W;
    public final e a;
    public final int b;
    public final mhc c;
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

    public iq8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new ro2[1];
        this.W = new fq8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        mhc mhcVar = new mhc(activity, currentAccount, 0, false, new hp8(this, (byte) 3), new z58(this, (byte) 13), null, null);
        this.c = mhcVar;
        mhcVar.j(new ik1(this, eVar, (byte) 7));
        addView(mhcVar, n0f.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, n0f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        gf0 gf0Var = new gf0(activity);
        this.F = gf0Var;
        gf0Var.setVisibility(8);
        u1Var.addView(gf0Var, n0f.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, n0f.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, n0f.t(-2, -2, 1, 0, 9, 0, 0));
        g61 g61Var = new g61(null, activity, true);
        g61Var.setRoundRadius(24);
        this.I = g61Var;
        u1Var.addView(g61Var, n0f.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, n0f.e(-1, -1, 119));
        mhcVar.setHideIfEmpty(false);
        mhcVar.setEmptyView(frameLayout);
        mhcVar.X1 = true;
        mhcVar.Y1 = false;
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
            qh7 s1 = qh7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts.flags |= 2;
            tL_channels_searchPosts.query = this.x;
            tL_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    k97 k97Var = (k97) f10.g(1, arrayList);
                    tL_channels_searchPosts.offset_rate = this.f;
                    tL_channels_searchPosts.offset_id = k97Var.M1();
                    tL_channels_searchPosts.offset_peer = s1.m1(k97Var.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    k97 k97Var2 = (k97) f10.g(1, arrayList2);
                    tL_channels_searchPosts.offset_rate = this.r;
                    tL_channels_searchPosts.offset_id = k97Var2.M1();
                    tL_channels_searchPosts.offset_peer = s1.m1(k97Var2.k.peer_id);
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
            this.L = connectionsManager.sendRequest(tL_channels_searchPosts, new i20(this, s1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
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
        this.P = ConnectionsManager.getInstance(i2).sendRequest(tL_channels_checkSearchPostsFlood, new v55(this, (byte) 19));
    }

    public final void c() {
        this.y.setBackgroundColor(svb.x0(null, svb.d6, false));
        this.G.setTextColor(svb.x0(null, svb.G6, false));
        int i = svb.y6;
        this.J.setTextColor(svb.x0(null, i, false));
        this.H.setTextColor(svb.x0(null, i, false));
        mhc mhcVar = this.c;
        mhcVar.setAdapter(null);
        mhcVar.setAdapter(mhcVar.h3);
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
        fq8 fq8Var = this.W;
        ul.r(fq8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = uic.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        gf0 gf0Var = this.F;
        TextView textView3 = this.J;
        g61 g61Var = this.I;
        if (!p) {
            gf0Var.setVisibility(8);
            textView2.setText(fg6.M0(2131745386, null));
            textView.setText(fg6.M0(2131745387, null));
            g61Var.setVisibility(0);
            g61Var.i(fg6.M0(2131745401, null), true, true);
            g61Var.g(null, true);
            g61Var.setOnClickListener(new View.OnClickListener(this) {
                public final iq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    iq8 iq8Var = this.b;
                    switch (b) {
                        case 0:
                            iq8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            iq8Var.I.setLoading(true);
                            iq8Var.a(true);
                            return;
                        default:
                            iq8Var.I.setLoading(true);
                            iq8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(fg6.M0(2131745388, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (gf0Var.getImageReceiver().T == null) {
                gf0Var.setImageDrawable(new d99(2131624318, ul.M(130.0f), ul.M(130.0f)));
            }
            gf0Var.setVisibility(0);
            textView2.setText(fg6.M0(2131745390, null));
            textView.setText(fg6.a0(null, null, 2131745389, TextUtils.ellipsize(this.x, textView.getPaint(), ul.M(100.0f), TextUtils.TruncateAt.END)));
            g61Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            gf0Var.setVisibility(8);
            textView2.setText(fg6.M0(2131745394, null));
            textView.setText(fg6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            g61Var.setVisibility(0);
            g61Var.i(c7b.U0(fg6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            if (i3 > 0) {
                str = iq1.p(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = to9.k(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = to9.k(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            g61Var.g(fg6.a0(null, null, 2131745400, sb.toString()), true);
            g61Var.e.r(false, true);
            g61Var.setOnClickListener(new View.OnClickListener(this) {
                public final iq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    iq8 iq8Var = this.b;
                    switch (b) {
                        case 0:
                            iq8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            iq8Var.I.setLoading(true);
                            iq8Var.a(true);
                            return;
                        default:
                            iq8Var.I.setLoading(true);
                            iq8Var.a(false);
                            return;
                    }
                }
            });
            ul.f3(fq8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            gf0Var.setVisibility(8);
            textView2.setText(fg6.M0(2131745386, null));
            textView.setText(fg6.M0(2131745387, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.S == null) {
                ro2 ro2Var = new ro2(2131232765, 0);
                this.S = ro2Var;
                ro2Var.I = 0.79f;
                ro2Var.J = 0.79f;
            }
            if (this.U == null) {
                this.U = new fl((byte) 3, svb.v(svb.x0(null, svb.Di, false), svb.r1(0.75f, svb.x0(null, svb.Hi, false))), false);
            }
            spannableStringBuilder.setSpan(this.S, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) fg6.M0(2131745405, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, g61Var.getTextPaint(), ul.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            ro2 ro2Var2 = this.T;
            if (ro2Var2 == null) {
                ro2Var2 = new ro2(2131232249, 0);
                this.T = ro2Var2;
                ro2Var2.I = 1.05f;
                ro2Var2.J = 1.05f;
            }
            spannableStringBuilder.setSpan(ro2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            g61Var.setVisibility(0);
            g61Var.i(spannableStringBuilder, true, true);
            g61Var.d.r(false, false);
            g61Var.g(null, true);
            g61Var.setOnClickListener(new View.OnClickListener(this) {
                public final iq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    iq8 iq8Var = this.b;
                    switch (b) {
                        case 0:
                            iq8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            iq8Var.I.setLoading(true);
                            iq8Var.a(true);
                            return;
                        default:
                            iq8Var.I.setLoading(true);
                            iq8Var.a(false);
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
                textView3.setText(fg6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            gf0Var.setVisibility(8);
            textView2.setText(fg6.M0(2131745386, null));
            textView.setText(fg6.M0(2131745387, null));
            g61Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(fg6.H(',', "SearchPostsFreeSearches", i8));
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
            qh7.e1().edit().putInt("searchpostsnew", qh7.e1().getInt("searchpostsnew", 0) + 1).apply();
            x4b.v(this.b, false).m();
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
        this.E.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(jb.w).start();
    }
}
